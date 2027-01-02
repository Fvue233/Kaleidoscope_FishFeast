package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class VoidWalkEffect extends MobEffect {
    private static final String FLIGHT_KEY = "ksff_void_walk_flight";
    public VoidWalkEffect(MobEffectCategory category, int color) { super(category, color); }

    public static void updateFlight(ServerPlayer player, boolean active) {
        CompoundTag data = player.getPersistentData();
        if (active) {
            if (!data.contains(FLIGHT_KEY)) {
                data.putBoolean(FLIGHT_KEY, player.getAbilities().mayfly);
            }
            if (!player.getAbilities().mayfly) {
                data.putBoolean(FLIGHT_KEY, false);
                player.getAbilities().mayfly = true;
                player.onUpdateAbilities();
            }
        } else if (data.contains(FLIGHT_KEY)) {
            boolean previous = data.getBoolean(FLIGHT_KEY);
            data.remove(FLIGHT_KEY);
            if (!previous && !player.isCreative() && !player.isSpectator()) {
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
                player.onUpdateAbilities();
            }
        }
    }
}
