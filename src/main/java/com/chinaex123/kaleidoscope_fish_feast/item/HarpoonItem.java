package com.chinaex123.kaleidoscope_fish_feast.item;

import com.chinaex123.kaleidoscope_fish_feast.client.render.KSFFHarpoonItemRenderer;
import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public class HarpoonItem extends TridentItem {
    public static final float THROWN_SPEED = 2.5F;
    private final HarpoonKind kind;
    private final Multimap<Attribute, AttributeModifier> modifiers;

    public HarpoonItem(Properties properties, HarpoonKind kind) {
        super(properties);
        this.kind = kind;
        this.modifiers = ImmutableMultimap.<Attribute, AttributeModifier>builder()
                .put(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_UUID,
                        "Tool modifier", kind.meleeDamage() - 1.0, AttributeModifier.Operation.ADDITION))
                .put(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_UUID,
                        "Tool modifier", -2.9, AttributeModifier.Operation.ADDITION))
                .build();
    }

    public HarpoonKind kind() {
        return this.kind;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        return slot == EquipmentSlot.MAINHAND ? this.modifiers : super.getDefaultAttributeModifiers(slot);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    this.renderer = new KSFFHarpoonItemRenderer();
                }
                return this.renderer;
            }
        });
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        if (!(entityLiving instanceof Player player)) {
            return;
        }
        int useTime = this.getUseDuration(stack) - timeLeft;
        if (useTime < THROW_THRESHOLD_TIME || stack.getDamageValue() >= stack.getMaxDamage() - 1) {
            return;
        }
        int riptide = EnchantmentHelper.getRiptide(stack);
        if (riptide > 0 && !player.isInWaterOrRain()) {
            return;
        }
        if (!level.isClientSide) {
            stack.hurtAndBreak(KSFFTideFishingConstants.HARPOON_MISS_DURABILITY_COST, player,
                    broken -> broken.broadcastBreakEvent(entityLiving.getUsedItemHand()));
            if (riptide == 0) {
                KSFFHarpoonEntity harpoon = new KSFFHarpoonEntity(level, player, stack);
                harpoon.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, THROWN_SPEED, 1.0F);
                if (player.getAbilities().instabuild) {
                    harpoon.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                }
                level.addFreshEntity(harpoon);
                level.playSound(null, harpoon, SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 1.0F, 1.0F);
                if (!player.getAbilities().instabuild) {
                    player.getInventory().removeItem(stack);
                }
            }
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        if (riptide > 0) {
            float yaw = player.getYRot() * ((float) Math.PI / 180.0F);
            float pitch = player.getXRot() * ((float) Math.PI / 180.0F);
            float dx = -Mth.sin(yaw) * Mth.cos(pitch);
            float dy = -Mth.sin(pitch);
            float dz = Mth.cos(yaw) * Mth.cos(pitch);
            float len = Mth.sqrt(dx * dx + dy * dy + dz * dz);
            float strength = 3.0F * (1.0F + riptide) / 4.0F;
            player.push(dx * strength / len, dy * strength / len, dz * strength / len);
            player.startAutoSpinAttack(20);
            if (player.onGround()) {
                player.move(MoverType.SELF, new Vec3(0.0, 1.1999999F, 0.0));
            }
            SoundEvent sound = riptide >= 3 ? SoundEvents.TRIDENT_RIPTIDE_3
                    : riptide == 2 ? SoundEvents.TRIDENT_RIPTIDE_2 : SoundEvents.TRIDENT_RIPTIDE_1;
            level.playSound(null, player, sound, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1
                || EnchantmentHelper.getRiptide(stack) > 0 && !player.isInWaterOrRain()) {
            return InteractionResultHolder.fail(stack);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (this.kind.ignites() && !target.level().isClientSide) {
            target.setSecondsOnFire((int) HarpoonKind.IGNITE_SECONDS);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    public static void registerDispenserBehavior(HarpoonItem item) {
        DispenserBlock.registerBehavior(item, new AbstractProjectileDispenseBehavior() {
            @Override
            protected Projectile getProjectile(Level level, Position pos, ItemStack stack) {
                return item.asProjectile(level, pos, stack, Direction.NORTH);
            }
        });
    }

    public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
        KSFFHarpoonEntity harpoon = new KSFFHarpoonEntity(level, pos.x(), pos.y(), pos.z(), stack.copyWithCount(1));
        harpoon.pickup = AbstractArrow.Pickup.ALLOWED;
        return harpoon;
    }
}

