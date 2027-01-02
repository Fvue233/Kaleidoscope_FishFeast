package com.chinaex123.kaleidoscope_fish_feast.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class KSFFServerConfig {
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.IntValue HARPOON_CATCH_COOLDOWN_SECONDS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("鱼叉配置").push("Harpoon settings");
        HARPOON_CATCH_COOLDOWN_SECONDS = builder
                .comment("鱼叉捕到鱼后的冷却时间（秒）")
                .comment("Cooldown in seconds after a harpoon catches a fish. 0 disables the cooldown")
                .defineInRange("catch_cooldown_seconds", 10, 0, 3600);
        builder.pop();

        SPEC = builder.build();
    }
}
