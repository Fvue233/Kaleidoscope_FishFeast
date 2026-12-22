package com.fvue233.kaleidoscope_fishfeast;

import com.fvue233.kaleidoscope_fishfeast.init.FishFeastFoods;
import com.fvue233.kaleidoscope_fishfeast.init.ModCreativeTabs;
import com.fvue233.kaleidoscope_fishfeast.init.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(KaleidoscopeFishFeast.MODID)
public class KaleidoscopeFishFeast {
    public static final String MODID = "kaleidoscope_fishfeast";
    public static final Logger LOGGER = LogUtils.getLogger();

    public KaleidoscopeFishFeast(IEventBus modEventBus, ModContainer modContainer) {
        // 前置模组 CommonRegistry 在 RegisterEvent 中遍历 FoodBiteRegistry.FOOD_DATA_MAP，
        // 为其中条目注册食物方块与碗装食物物品，因此必须在注册事件发生前注入菜品数据。
        FishFeastFoods.init();

        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
    }

    /** 全部内容（方块、物品、模型、配方）统一注册在本模组命名空间下。 */
    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
