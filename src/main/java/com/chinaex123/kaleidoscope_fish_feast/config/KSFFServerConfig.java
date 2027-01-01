package com.chinaex123.kaleidoscope_fish_feast.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class KSFFServerConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue HARPOON_CATCH_COOLDOWN_SECONDS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("鱼叉配置 / Harpoon settings").push("harpoon");
        HARPOON_CATCH_COOLDOWN_SECONDS = builder
                .comment("鱼叉捕到鱼后的冷却时间（秒），0 表示不启用冷却")
                .comment("Cooldown in seconds after a harpoon catches a fish. 0 disables the cooldown")
                .defineInRange("catch_cooldown_seconds", 5, 0, 3600);
        builder.pop();

        SPEC = builder.build();
    }
}
