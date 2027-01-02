package com.chinaex123.kaleidoscope_fish_feast.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class KSFFClientConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue HUD_ENABLED;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("界面配置").push("Hud");
        HUD_ENABLED = builder
                .comment("是否在准星右侧显示油炸锅油量信息")
                .comment("Show deep fryer oil info next to the crosshair")
                .define("enabled", false);
        builder.pop();

        SPEC = builder.build();
    }
}
