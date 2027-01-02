package com.chinaex123.kaleidoscope_fish_feast.compat.jade;

import com.chinaex123.kaleidoscope_fish_feast.block.DeepFryerBlock;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.compat.jade.block.KSFFDeepFryerOilProvider;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin("kaleidoscope_fish_feast")
public class KSFFJadePlugin implements IWailaPlugin {

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(KSFFDeepFryerOilProvider.INSTANCE, DeepFryerBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(KSFFDeepFryerOilProvider.INSTANCE, DeepFryerBlock.class);
    }
}
