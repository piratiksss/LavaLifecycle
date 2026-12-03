package io.github.piratiksss.lavalifecycle;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

import io.github.piratiksss.lavalifecycle.config.LavaLifecycleConfig;

@Mod(LavaLifecycle.MODID)
public class LavaLifecycle {

    public static final String MODID = "lavalifecycle";

    public LavaLifecycle(ModContainer modContainer) {
        // Register mod configuration
        modContainer.registerConfig(
            ModConfig.Type.COMMON,
            LavaLifecycleConfig.SPEC
        );
    }
}
