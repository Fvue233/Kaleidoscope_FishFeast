package com.chinaex123.kaleidoscope_fish_feast.entity;

import com.chinaex123.kaleidoscope_fish_feast.config.KSFFServerConfig;
import com.chinaex123.kaleidoscope_fish_feast.enchantment.KSFFHarpoonEnchantmentHelper;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonKind;
import com.chinaex123.kaleidoscope_fish_feast.mixin.ThrownTridentAccessor;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFHarpoonFishing;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import com.li64.tide.data.fishing.CatchResult;
import com.li64.tide.util.TideUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrownTrident;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class KSFFHarpoonEntity extends ThrownTrident {

    private static final EntityDataAccessor<Byte> DATA_KIND =
            SynchedEntityData.defineId(KSFFHarpoonEntity.class, EntityDataSerializers.BYTE);

    private boolean KSFF$dealtDamage;
    private boolean KSFF$catchAttempted;
    private final List<ItemStack> KSFF$homingCatches = new ArrayList<>();

    public KSFFHarpoonEntity(EntityType<? extends ThrownTrident> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_KIND, (byte) 0);
    }

    public KSFFHarpoonEntity(Level level, LivingEntity shooter, ItemStack stack) {
        this(KSFFEntityTypes.HARPOON.get(), level);
        this.setOwner(shooter);
        this.setPos(shooter.getX(), shooter.getEyeY() - 0.1F, shooter.getZ());
        this.setPickupItemStack(stack.copyWithCount(1));
        this.KSFF$syncKind(stack);
        this.pickup = AbstractArrow.Pickup.ALLOWED;
    }

    public KSFFHarpoonEntity(Level level, double x, double y, double z, ItemStack stack) {
        this(KSFFEntityTypes.HARPOON.get(), level);
        this.setPos(x, y, z);
        this.setPickupItemStack(stack.copyWithCount(1));
        this.KSFF$syncKind(stack);
        this.pickup = AbstractArrow.Pickup.ALLOWED;
    }

    public ItemStack getPickupItemStackOrigin() {
        return ((ThrownTridentAccessor) this).KSFF$getTridentItem();
    }

    public ItemStack getWeaponItem() {
        return this.getPickupItemStackOrigin();
    }

    private void setPickupItemStack(ItemStack stack) {
        ((ThrownTridentAccessor) this).KSFF$setTridentItem(stack);
        this.entityData.set(ThrownTridentAccessor.KSFF$getLoyaltyData(), (byte) EnchantmentHelper.getLoyalty(stack));
        this.entityData.set(ThrownTridentAccessor.KSFF$getFoilData(), stack.hasFoil());
    }

    private void KSFF$syncKind(ItemStack stack) {
        HarpoonKind kind = stack.getItem() instanceof HarpoonItem item ? item.kind() : HarpoonKind.HARPOON;
        this.entityData.set(DATA_KIND, (byte) kind.ordinal());
    }

    public HarpoonKind kind() {
        int ordinal = this.entityData.get(DATA_KIND);
        HarpoonKind[] values = HarpoonKind.values();
        return ordinal >= 0 && ordinal < values.length ? values[ordinal] : HarpoonKind.HARPOON;
    }

    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(KSFFItems.HARPOON.get());
    }

    @Override
    public boolean isFoil() {
        return this.entityData.get(ThrownTridentAccessor.KSFF$getFoilData());
    }

    @Nullable
    @Override
    protected EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return this.KSFF$dealtDamage ? null : super.findHitEntity(startVec, endVec);
    }

    @Override
    public void tick() {
        if (this.inGroundTime > 4) {
            this.KSFF$dealtDamage = true;
        }
        super.tick();
        if (!this.level().isClientSide && !this.KSFF$catchAttempted && !this.isRemoved()) {
            this.KSFF$tryCatchFish();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity target = result.getEntity();
        Entity owner = this.getOwner();
        DamageSource source = this.damageSources().trident(this, owner == null ? this : owner);
        HarpoonKind kind = this.kind();
        float damage = kind.thrownDamage();
        if (target instanceof LivingEntity living) {
            damage += EnchantmentHelper.getDamageBonus(this.getWeaponItem(), living.getMobType());
        }
        this.KSFF$dealtDamage = true;
        ((ThrownTridentAccessor) this).KSFF$setDealtDamage(true);
        if (target.hurt(source, damage)) {
            if (target.getType() == EntityType.ENDERMAN) {
                return;
            }
            if (kind.ignites() && !this.level().isClientSide) {
                target.setSecondsOnFire((int) HarpoonKind.IGNITE_SECONDS);
            }

            if (target instanceof LivingEntity living) {
                if (owner instanceof LivingEntity livingOwner) {
                    EnchantmentHelper.doPostHurtEffects(living, owner);
                    EnchantmentHelper.doPostDamageEffects(livingOwner, living);
                }
                this.doPostHurtEffects(living);
            }
        }
        this.setDeltaMovement(this.getDeltaMovement().multiply(-0.01, -0.1, -0.01));
        SoundEvent hitSound = SoundEvents.TRIDENT_HIT;
        float volume = 1.0F;
        if (this.level() instanceof ServerLevel serverLevel && serverLevel.isThundering()
                && this.isChanneling() && serverLevel.canSeeSky(target.blockPosition())) {
            LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(serverLevel);
            if (lightning != null) {
                lightning.moveTo(Vec3.atBottomCenterOf(target.blockPosition()));
                lightning.setCause(owner instanceof ServerPlayer player ? player : null);
                serverLevel.addFreshEntity(lightning);
                hitSound = SoundEvents.TRIDENT_THUNDER;
                volume = 5.0F;
            }
        }
        this.playSound(hitSound, volume, 1.0F);
    }

    private void KSFF$tryCatchFish() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        HarpoonKind kind = this.kind();
        if (!kind.matchesDimension(serverLevel.dimension())) {
            return;
        }
        if (!kind.isInMedium(serverLevel, this)) {
            return;
        }
        BlockPos pos = this.blockPosition();
        if (!kind.hasLargeEnoughArea(serverLevel, pos) && !kind.hasLargeEnoughArea(serverLevel, pos.above())) {
            return;
        }
        this.KSFF$catchAttempted = true;
        int luck = this.getOwner() instanceof Player player ? Mth.floor(player.getLuck()) : 0;
        ItemStack weapon = this.getPickupItemStackOrigin();

        int treasureLevel = KSFFHarpoonEnchantmentHelper.treasureSenseLevel(weapon, serverLevel);
        luck += treasureLevel * KSFFTideFishingConstants.TREASURE_SENSE_LUCK_PER_LEVEL;

        int plentyLevel = KSFFHarpoonEnchantmentHelper.plentyScaleLevel(weapon, serverLevel);
        float catchChance = Math.min(1.0F, KSFFTideFishingConstants.HARPOON_CATCH_CHANCE
                + plentyLevel * KSFFTideFishingConstants.PLENTY_SCALE_CHANCE_PER_LEVEL);

        if (serverLevel.random.nextFloat() < catchChance) {
            CatchResult result = KSFFHarpoonFishing.rollFish(serverLevel, kind, this.position(), pos,
                    weapon, luck);
            if (result.isPresent()
                    && this.KSFF$spawnCatchItems(serverLevel, result.items(), true)) {
                this.KSFF$onCaughtFish(serverLevel);
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.FISHING_BOBBER_SPLASH, SoundSource.PLAYERS, 0.8F, 1.2F);

                int feastLevel = KSFFHarpoonEnchantmentHelper.feastCatchLevel(weapon, serverLevel);
                if (feastLevel > 0 && serverLevel.random.nextFloat()
                        < feastLevel * KSFFTideFishingConstants.FEAST_CATCH_EXTRA_CHANCE_PER_LEVEL) {
                    CatchResult extra = KSFFHarpoonFishing.rollFish(serverLevel, kind, this.position(), pos,
                            weapon, luck);
                    if (extra.isPresent()) {
                        this.KSFF$spawnCatchItems(serverLevel, extra.items(), true);
                    }
                }
                return;
            }
        }

        List<ItemStack> junk = KSFFHarpoonFishing.rollJunk(serverLevel, kind, this.position(), pos,
                weapon, luck);
        if (this.KSFF$spawnCatchItems(serverLevel, junk, false)) {
            serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(),
                    SoundEvents.FISHING_BOBBER_SPLASH, SoundSource.PLAYERS, 0.6F, 0.8F);
        }
    }

    private boolean KSFF$spawnCatchItems(ServerLevel serverLevel, List<ItemStack> items, boolean logCatch) {
        boolean spawned = false;
        boolean homing = KSFFHarpoonEnchantmentHelper.homingHaulLevel(
                this.getPickupItemStackOrigin(), serverLevel) > 0;
        for (ItemStack stack : items) {
            if (stack.isEmpty()) {
                continue;
            }
            ItemStack drop = stack.copy();
            if (homing) {
                this.KSFF$homingCatches.add(drop);
            } else {
                ItemEntity item = new ItemEntity(serverLevel, this.getX(), this.getY() + 0.25, this.getZ(), drop);
                item.setDefaultPickUpDelay();
                item.setDeltaMovement((serverLevel.random.nextDouble() - 0.5) * 0.1, 0.15,
                        (serverLevel.random.nextDouble() - 0.5) * 0.1);
                serverLevel.addFreshEntity(item);
            }
            if (logCatch && this.getOwner() instanceof ServerPlayer player) {
                TideUtils.tryLogCatch(drop.copy(), player);
            }
            spawned = true;
        }
        return spawned;
    }

    @Override
    protected boolean tryPickup(Player player) {
        boolean picked = super.tryPickup(player);
        if (picked && !this.KSFF$homingCatches.isEmpty()) {
            for (ItemStack stack : this.KSFF$homingCatches) {
                ItemStack copy = stack.copy();
                if (!player.getInventory().add(copy)) {
                    player.drop(copy, false);
                }
            }
            this.KSFF$homingCatches.clear();
        }
        return picked;
    }

    @Override
    public void remove(RemovalReason reason) {
        if (reason.shouldDestroy() && !this.level().isClientSide && !this.KSFF$homingCatches.isEmpty()
                && this.level() instanceof ServerLevel serverLevel) {
            this.KSFF$flushHomingCatches(serverLevel);
        }
        super.remove(reason);
    }

    private void KSFF$flushHomingCatches(ServerLevel serverLevel) {
        for (ItemStack stack : this.KSFF$homingCatches) {
            ItemEntity item = new ItemEntity(serverLevel, this.getX(), this.getY() + 0.25, this.getZ(), stack.copy());
            item.setDefaultPickUpDelay();
            serverLevel.addFreshEntity(item);
        }
        this.KSFF$homingCatches.clear();
    }

    private void KSFF$onCaughtFish(ServerLevel level) {
        ItemStack weapon = this.getPickupItemStackOrigin();
        Item item = weapon.getItem();
        boolean hasWeapon = !weapon.isEmpty();
        ServerPlayer owner = this.getOwner() instanceof ServerPlayer player ? player : null;

        boolean canDamage = hasWeapon && (owner == null || !owner.getAbilities().instabuild);
        int guardLevel = KSFFHarpoonEnchantmentHelper.scaleGuardLevel(weapon, level);
        boolean guardTriggered = guardLevel > 0 && level.random.nextFloat()
                < guardLevel * KSFFTideFishingConstants.SCALE_GUARD_NO_DURABILITY_CHANCE_PER_LEVEL;
        if (guardTriggered) {
            if (canDamage && weapon.getDamageValue() > 0) {
                weapon.setDamageValue(weapon.getDamageValue() - 1);
            }
        } else {
            int extraDamage = KSFFTideFishingConstants.HARPOON_CATCH_DURABILITY_COST
                    - KSFFTideFishingConstants.HARPOON_MISS_DURABILITY_COST;
            if (extraDamage > 0 && canDamage) {
                if (weapon.hurt(extraDamage, level.random, owner)) {
                    weapon.shrink(1);
                    weapon.setDamageValue(0);
                    level.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.ITEM_BREAK,
                            SoundSource.PLAYERS, 0.8F, 0.8F + level.random.nextFloat() * 0.4F);
                }
            }
        }

        if (owner != null && hasWeapon) {
            int seconds = KSFFServerConfig.HARPOON_CATCH_COOLDOWN_SECONDS.get();
            if (seconds > 0) {
                int quickLevel = KSFFHarpoonEnchantmentHelper.quickCastLevel(weapon, level);
                double multiplier = 1.0D - quickLevel
                        * KSFFTideFishingConstants.QUICK_CAST_COOLDOWN_REDUCTION_PER_LEVEL;
                int ticks = Math.max(1, (int) Math.round(seconds * 20 * Math.max(0.0D, multiplier)));
                owner.getCooldowns().addCooldown(item, ticks);
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("KSFFDealtDamage", this.KSFF$dealtDamage);
        tag.putBoolean("KSFFCatchAttempted", this.KSFF$catchAttempted);
        ListTag catches = new ListTag();
        for (ItemStack stack : this.KSFF$homingCatches) {
            CompoundTag entry = new CompoundTag();
            stack.save(entry);
            catches.add(entry);
        }
        tag.put("KSFFHomingCatches", catches);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.KSFF$dealtDamage = tag.getBoolean("KSFFDealtDamage");
        this.KSFF$catchAttempted = tag.getBoolean("KSFFCatchAttempted");
        this.KSFF$homingCatches.clear();
        for (Tag entry : tag.getList("KSFFHomingCatches", Tag.TAG_COMPOUND)) {
            ItemStack stack = ItemStack.of((CompoundTag) entry);
            if (!stack.isEmpty()) {
                this.KSFF$homingCatches.add(stack);
            }
        }
        this.KSFF$syncKind(this.getPickupItemStackOrigin());
        this.entityData.set(ThrownTridentAccessor.KSFF$getFoilData(), this.getPickupItemStackOrigin().hasFoil());
    }
}
