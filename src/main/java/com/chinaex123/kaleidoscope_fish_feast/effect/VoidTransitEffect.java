package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

/**
 * 虚空穿梭：获得效果时记录当前坐标与维度，不立即传送；
 * 效果自然结束时返回记录坐标。喝牛奶或其他方式提前移除时不触发返回。
 */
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

    /** 首次获得效果时记录坐标；效果被刷新时不重复记录。 */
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

    /** 效果自然结束：传送回记录的坐标并清除记录。 */
    public static void returnToRecorded(ServerPlayer player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(DATA_KEY)) {
            return;
        }
        CompoundTag data = persistent.getCompound(DATA_KEY);
        persistent.remove(DATA_KEY);

        double x = data.getDouble("X");
        double y = data.getDouble("Y");
        double z = data.getDouble("Z");
        float yaw = data.getFloat("Yaw");
        float pitch = data.getFloat("Pitch");

        ServerLevel target = null;
        ResourceLocation dimensionId = ResourceLocation.tryParse(data.getString("Dimension"));
        MinecraftServer server = player.server;
        if (dimensionId != null) {
            target = server.getLevel(ResourceKey.create(Registries.DIMENSION, dimensionId));
        }
        if (target == null) {
            target = server.overworld();
        }
        player.teleportTo(target, x, y, z, yaw, pitch);
        player.fallDistance = 0.0F;
    }

    /** 喝牛奶或其它方式移除效果：只清除记录，不传送。 */
    public static void clearRecord(ServerPlayer player) {
        player.getPersistentData().remove(DATA_KEY);
    }
}
