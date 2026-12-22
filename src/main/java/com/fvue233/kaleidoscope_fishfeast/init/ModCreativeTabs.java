package com.fvue233.kaleidoscope_fishfeast.init;

import com.fvue233.kaleidoscope_fishfeast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/**
 * 鱼宴专属创造物品栏（鱼类食材由 {@link CookeryTabAppender} 追加到前置模组的食物物品栏）。
 */
public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KaleidoscopeFishFeast.MODID);

    public static final Supplier<CreativeModeTab> FISH_FEAST = TABS.register("fish_feast", () -> CreativeModeTab.builder()
            .title(Component.translatable("item_group.kaleidoscope_fishfeast.fish_feast"))
            .icon(() -> BuiltInRegistries.ITEM.get(KaleidoscopeFishFeast.id("sweet_sour_fish")).getDefaultInstance())
            .displayItems((parameters, output) -> {
                // 鱼类食材与工具
                ModItems.MATERIALS.forEach(item -> output.accept(item.get()));
                // 三十五道菜（食物方块对应的碗装物品）
                FishFeastFoods.DISHES.forEach(id -> output.accept(BuiltInRegistries.ITEM.get(id)));
            }).build());

    private ModCreativeTabs() {
    }
}
