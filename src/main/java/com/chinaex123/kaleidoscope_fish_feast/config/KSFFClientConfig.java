package com.chinaex123.kaleidoscope_fish_feast.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class KSFFClientConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue HUD_ENABLED;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("界面配置").push("Hud");
        HUD_ENABLED = builder
                .comment("是否在准星右侧显示油炸锅油量信息")
                .comment("Show deep fryer oil info next to the crosshair")
                .define("enabled", false);
        builder.pop();

        SPEC = builder.build();
    }
}
