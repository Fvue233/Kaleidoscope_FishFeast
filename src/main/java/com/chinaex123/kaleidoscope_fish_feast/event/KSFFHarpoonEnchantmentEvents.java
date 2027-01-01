package com.chinaex123.kaleidoscope_fish_feast.event;

import com.chinaex123.kaleidoscope_fish_feast.enchantment.KSFFHarpoonEnchantmentHelper;
import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFTideFishingConstants;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.monster.Drowned;
import net.minecraft.world.entity.monster.Guardian;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public final class KSFFHarpoonEnchantmentEvents {

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity target = event.getEntity();
        if (target.level().isClientSide) {
            return;
        }
        Entity attacker = event.getSource().getEntity();
        if (attacker == null) {
            return;
        }
        ItemStack weapon;
        if (attacker instanceof KSFFHarpoonEntity harpoon) {
            weapon = harpoon.getWeaponItem();
        } else if (attacker instanceof LivingEntity living) {
            weapon = living.getWeaponItem();
        } else {
            return;
        }
        if (!(weapon.getItem() instanceof HarpoonItem)
                || !(target.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        int level = KSFFHarpoonEnchantmentHelper.scaleBreakerLevel(weapon, serverLevel);
        if (level <= 0 || !isAquaticTarget(target)) {
            return;
        }
        event.setAmount(event.getAmount()
                + level * KSFFTideFishingConstants.SCALE_BREAKER_DAMAGE_PER_LEVEL);
    }

    private static boolean isAquaticTarget(LivingEntity target) {
        return target instanceof AbstractFish
                || target instanceof Squid
                || target instanceof Dolphin
                || target instanceof Turtle
                || target instanceof Axolotl
                || target instanceof Frog
                || target instanceof Guardian
                || target instanceof Drowned
                || target.isInWater();
    }
}
