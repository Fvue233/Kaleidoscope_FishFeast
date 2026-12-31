package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class VoidTransitEffect extends MobEffect {

    public static final String DATA_KEY = "ksff_void_transit";

    public VoidTransitEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEffectStarted(LivingEntity livingEntity, int amplifier) {
        if (livingEntity instanceof ServerPlayer player && !player.level().isClientSide) {
            recordPosition(player);
        }
    }

    public static void recordPosition(ServerPlayer player) {
        if (player.getPersistentData().contains(DATA_KEY)) {
            return;
        }
        CompoundTag data = new CompoundTag();
        data.putString("Dimension", player.level().dimension().location().toString());
        data.putDouble("X", player.getX());
        data.putDouble("Y", player.getY());
        data.putDouble("Z", player.getZ());
        data.putFloat("Yaw", player.getYRot());
        data.putFloat("Pitch", player.getXRot());
        player.getPersistentData().put(DATA_KEY, data);
    }

    public static void returnToRecorded(ServerPlayer player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(DATA_KEY, Tag.TAG_COMPOUND)) {
            persistent.remove(DATA_KEY);
            return;
        }
        CompoundTag data = persistent.getCompound(DATA_KEY);
        persistent.remove(DATA_KEY);

        String dimensionName = data.getString("Dimension");
        if (dimensionName.isEmpty()) {
            return;
        }
        ResourceLocation dimensionId = ResourceLocation.tryParse(dimensionName);
        MinecraftServer server = player.server;
        if (dimensionId == null) {
            return;
        }
        ServerLevel target = server.getLevel(ResourceKey.create(Registries.DIMENSION, dimensionId));
        if (target == null) {
            return;
        }

        double x = data.getDouble("X");
        double y = data.getDouble("Y");
        double z = data.getDouble("Z");
        float yaw = data.getFloat("Yaw");
        float pitch = data.getFloat("Pitch");
        player.teleportTo(target, x, y, z, yaw, pitch);
        player.fallDistance = 0.0F;
    }

    public static void copyRecord(ServerPlayer original, ServerPlayer cloned) {
        CompoundTag originalData = original.getPersistentData();
        if (originalData.contains(DATA_KEY, Tag.TAG_COMPOUND)) {
            cloned.getPersistentData().put(DATA_KEY, originalData.getCompound(DATA_KEY).copy());
        }
    }

    public static void clearRecord(ServerPlayer player) {
        player.getPersistentData().remove(DATA_KEY);
    }
}
