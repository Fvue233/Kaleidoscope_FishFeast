package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.li64.tide.registries.items.TideFishingRodItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = TideFishingRodItem.class, remap = false)
public interface TideFishingRodItemAccessor {

    @Accessor("baitSlots")
    int KSFF$getBaitSlots();
}
