package com.chinaex123.kaleidoscope_fish_feast.event;

import com.chinaex123.kaleidoscope_fish_feast.effect.*;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEffect;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingBreatheEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class KSFFEffectEvents {

    /** 硬骨头：低于阈值的伤害完全免疫。 */
    @SubscribeEvent
    public static void onIncomingDamage(LivingAttackEvent event) {
        LivingEntity entity = event.getEntity();
        if (event.getAmount() < SturdyBonesEffect.IMMUNITY_THRESHOLD
                && entity.hasEffect(KSFFEffect.STURDY_BONES.get())
                && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setCanceled(true);
        }
    }

    /** 吐泡泡：停止氧气消耗。 */
    @SubscribeEvent
    public static void onLivingBreathe(LivingBreatheEvent event) {
        if (event.getEntity().hasEffect(KSFFEffect.BUBBLE_BLOW.get())) {
            event.setConsumeAirAmount(0);
        }
    }

    /** 吐泡泡：移除水下挖掘减速。 */
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();
        if (!player.hasEffect(KSFFEffect.BUBBLE_BLOW.get()) || !player.isEyeInFluid(FluidTags.WATER)) {
            return;
        }
        if (!EnchantmentHelper.hasAquaAffinity(player)) {
            event.setNewSpeed(event.getNewSpeed() * 5.0F);
        }
    }

    /** 暖胃：免疫饥饿效果。 */
    @SubscribeEvent
    public static void onEffectApplicable(MobEffectEvent.Applicable event) {
        MobEffectInstance instance = event.getEffectInstance();
        if (instance.getEffect() == MobEffects.HUNGER && event.getEntity().hasEffect(KSFFEffect.WARM_BELLY.get())) {
            event.setResult(Event.Result.DENY);
        }
    }

    /** 魔化：击杀续时长；古鳞：濒死触发图腾并清除自身。 */
    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide) {
            return;
        }

        // 古鳞优先：触发复活时不算真正死亡
        if (victim.hasEffect(KSFFEffect.ANCIENT_SCALES.get())
                && !event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            event.setCanceled(true);
            triggerAncientScales(victim);
            return;
        }

        // 魔化：击杀者每击杀一个生物延长 2 秒
        Entity killer = event.getSource().getEntity();
        if (killer instanceof ServerPlayer player) {
            MobEffectInstance bewitched = player.getEffect(KSFFEffect.BEWITCHED.get());
            if (bewitched != null && !bewitched.isInfiniteDuration()) {
                int newDuration = bewitched.getDuration() + BewitchedEffect.KILL_EXTENSION_TICKS;
                player.addEffect(new MobEffectInstance(
                        KSFFEffect.BEWITCHED.get(),
                        newDuration,
                        bewitched.getAmplifier(),
                        bewitched.isAmbient(),
                        bewitched.isVisible(),
                        bewitched.showIcon()
                ));
            }
        }
    }

    /** 复刻原版不死图腾效果，并额外清除古鳞效果。 */
    private static void triggerAncientScales(LivingEntity entity) {
        entity.removeEffect(KSFFEffect.ANCIENT_SCALES.get());
        entity.setHealth(1.0F);
        entity.removeAllEffects();
        entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
        entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
        entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 800, 0));
        entity.level().broadcastEntityEvent(entity, (byte) 35);
        entity.fallDistance = 0.0F;
    }

    @SubscribeEvent
    public static void onEffectAdded(MobEffectEvent.Added event) {
        MobEffect effect = event.getEffectInstance().getEffect();
        if (effect == KSFFEffect.WARM_BELLY.get()) {
            event.getEntity().removeEffect(MobEffects.HUNGER);
        } else if (effect == KSFFEffect.VOID_TRANSIT.get() && event.getEntity() instanceof ServerPlayer player) {
            VoidTransitEffect.recordPosition(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.player instanceof ServerPlayer player) {
            VoidWalkEffect.updateFlight(player, player.hasEffect(KSFFEffect.VOID_WALK.get()));
        }
    }

    /** 效果自然结束：虚空穿梭返回记录坐标。 */
    @SubscribeEvent
    public static void onEffectExpired(MobEffectEvent.Expired event) {
        MobEffectInstance instance = event.getEffectInstance();
        if (instance == null) {
            return;
        }
        LivingEntity entity = event.getEntity();
        MobEffect effect = instance.getEffect();
        clearPeriodicTimers(entity, effect);
        if (!(entity instanceof ServerPlayer player)) {
            return;
        }
        if (isSameEffect(effect, KSFFEffect.VOID_TRANSIT.get())) {
            VoidTransitEffect.returnToRecorded(player);
        }
    }

    /** 效果被提前移除（牛奶、命令、死亡等）：虚空穿梭不返回。 */
    @SubscribeEvent
    public static void onEffectRemoved(MobEffectEvent.Remove event) {
        LivingEntity entity = event.getEntity();
        MobEffect effect = event.getEffect();
        clearPeriodicTimers(entity, effect);
        if (!(entity instanceof ServerPlayer player)) {
            return;
        }
        if (isSameEffect(effect, KSFFEffect.VOID_TRANSIT.get())) {
            VoidTransitEffect.clearRecord(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (!(event.getEntity() instanceof ServerPlayer cloned)) {
            return;
        }
        if (event.isWasDeath()) {
            VoidTransitEffect.clearRecord(cloned);
        } else if (event.getOriginal() instanceof ServerPlayer original) {
            VoidTransitEffect.copyRecord(original, cloned);
            copyPeriodicTimers(original, cloned);
        }
    }

    private static void copyPeriodicTimers(ServerPlayer original, ServerPlayer cloned) {
        CompoundTag from = original.getPersistentData();
        CompoundTag to = cloned.getPersistentData();
        copyIntTag(from, to, CrispyShellEffect.TICK_KEY);
        copyIntTag(from, to, WishingStarEffect.TICK_KEY);
        copyIntTag(from, to, MidasTouchEffect.TICK_KEY);
    }

    private static void copyIntTag(CompoundTag from, CompoundTag to, String key) {
        if (from.contains(key, Tag.TAG_INT)) {
            to.putInt(key, from.getInt(key));
        }
    }

    private static void clearPeriodicTimers(LivingEntity entity, MobEffect effect) {
        if (isSameEffect(effect, KSFFEffect.CRISPY_SHELL.get())) {
            entity.getPersistentData().remove(CrispyShellEffect.TICK_KEY);
        } else if (isSameEffect(effect, KSFFEffect.WISHING_STAR.get())) {
            entity.getPersistentData().remove(WishingStarEffect.TICK_KEY);
        } else if (isSameEffect(effect, KSFFEffect.MIDAS_TOUCH.get())) {
            entity.getPersistentData().remove(MidasTouchEffect.TICK_KEY);
        }
    }

    private static boolean isSameEffect(MobEffect holder, MobEffect expected) {
        return holder == expected;
    }
}
