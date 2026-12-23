package com.chinaex123.kaleidoscope_fish_feast.compat.jade.block;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum KSFFDeepFryerOilProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {

    INSTANCE;

    private static final String KEY_OIL = "KSFFDeepFryerOil";
    private static final ResourceLocation UID = KaleidoscopeFishFeast.id("deep_fryer_oil");

    @Override
    public ResourceLocation getUid() {
        return UID;
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof DeepFryerBlockEntity fryer) {
            data.putInt(KEY_OIL, fryer.getOil());
        }
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();
        if (!data.contains(KEY_OIL)) {
            return;
        }
        tooltip.add(Component.translatable("jade.kaleidoscope_fish_feast.deep_fryer.oil",
                data.getInt(KEY_OIL), DeepFryerBlockEntity.MAX_OIL));
    }
}
