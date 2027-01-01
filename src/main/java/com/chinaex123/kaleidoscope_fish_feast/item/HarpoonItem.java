package com.chinaex123.kaleidoscope_fish_feast.item;

import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class HarpoonItem extends TridentItem {

    public static final float THROWN_SPEED = 2.5F;

    private final HarpoonKind kind;

    public HarpoonItem(Properties properties, HarpoonKind kind) {
        super(properties);
        this.kind = kind;
    }

    public HarpoonKind kind() {
        return this.kind;
    }

    public static ItemAttributeModifiers createHarpoonAttributes(HarpoonKind kind) {
        double attackDamage = kind.meleeDamage() - 1.0;
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(BASE_ATTACK_DAMAGE_ID, attackDamage, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.9F, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entityLiving, int timeLeft) {
        if (!(entityLiving instanceof Player player)) {
            return;
        }
        int useTime = this.getUseDuration(stack, entityLiving) - timeLeft;
        if (useTime < THROW_THRESHOLD_TIME) {
            return;
        }
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
            return;
        }
        float spinStrength = EnchantmentHelper.getTridentSpinAttackStrength(stack, player);
        if (spinStrength > 0.0F && !player.isInWaterOrRain()) {
            return;
        }
        Holder<SoundEvent> throwSound = EnchantmentHelper.pickHighestLevel(
                        stack, EnchantmentEffectComponents.TRIDENT_SOUND)
                .orElse(SoundEvents.TRIDENT_THROW);
        if (!level.isClientSide) {
            stack.hurtAndBreak(KSFFTideFishingConstants.HARPOON_MISS_DURABILITY_COST, player, LivingEntity.getSlotForHand(entityLiving.getUsedItemHand()));
            if (spinStrength == 0.0F) {
                KSFFHarpoonEntity harpoon = new KSFFHarpoonEntity(level, player, stack);
                harpoon.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, THROWN_SPEED, 1.0F);
                if (player.hasInfiniteMaterials()) {
                    harpoon.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
                }
                level.addFreshEntity(harpoon);
                level.playSound(null, harpoon, throwSound.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
                if (!player.hasInfiniteMaterials()) {
                    player.getInventory().removeItem(stack);
                }
            }
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        if (spinStrength > 0.0F) {
            float yaw = player.getYRot();
            float pitch = player.getXRot();
            float dx = -Mth.sin(yaw * (float) (Math.PI / 180.0)) * Mth.cos(pitch * (float) (Math.PI / 180.0));
            float dy = -Mth.sin(pitch * (float) (Math.PI / 180.0));
            float dz = Mth.cos(yaw * (float) (Math.PI / 180.0)) * Mth.cos(pitch * (float) (Math.PI / 180.0));
            float len = Mth.sqrt(dx * dx + dy * dy + dz * dz);
            dx *= spinStrength / len;
            dy *= spinStrength / len;
            dz *= spinStrength / len;
            player.push(dx, dy, dz);
            player.startAutoSpinAttack(20, 8.0F, stack);
            if (player.onGround()) {
                player.move(MoverType.SELF, new Vec3(0.0, 1.1999999F, 0.0));
            }
            level.playSound(null, player, throwSound.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
            return InteractionResultHolder.fail(stack);
        }
        if (EnchantmentHelper.getTridentSpinAttackStrength(stack, player) > 0.0F && !player.isInWaterOrRain()) {
            return InteractionResultHolder.fail(stack);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (this.kind.ignites() && !target.level().isClientSide) {
            target.igniteForSeconds(HarpoonKind.IGNITE_SECONDS);
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
        KSFFHarpoonEntity harpoon = new KSFFHarpoonEntity(level, pos.x(), pos.y(), pos.z(), stack.copyWithCount(1));
        harpoon.pickup = AbstractArrow.Pickup.ALLOWED;
        return harpoon;
    }
}
