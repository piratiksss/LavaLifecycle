package io.github.piratiksss.lavalifecycle.config;


import net.neoforged.neoforge.common.ModConfigSpec;

public final class LavaLifecycleConfig {

    public static final ModConfigSpec.BooleanValue OVERWORLD_ONLY;

    private static final ModConfigSpec.Builder BUILDER =
            new ModConfigSpec.Builder();

    // Enable or disable lava freezing
    public static final ModConfigSpec.BooleanValue ENABLED;

    // Chance denominator: 1 = every random tick,
    // 32 = 1/32 chance, 64 = 1/64 chance
    public static final ModConfigSpec.IntValue FREEZE_CHANCE;

    public static final ModConfigSpec SPEC;

    static {
        OVERWORLD_ONLY = BUILDER
            .comment("If true, lava freezes only in the Overworld.")
            .translation("lavalifecycle.config.overworldOnly")
            .define("overworldOnly", true);

        BUILDER.push("general");

        ENABLED = BUILDER
                .comment("Enable or disable lava source freezing.")
                .translation("lavalifecycle.config.enabled")
                .define("enabled", true);

        FREEZE_CHANCE = BUILDER
                .comment(
                        "Chance denominator for lava freezing.",
                        "Higher values make lava freeze more slowly."
                )
                .translation("lavalifecycle.config.freezeChance")
                .defineInRange("freezeChance", 32, 1, 100000);

        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    private LavaLifecycleConfig() {
    }
}
