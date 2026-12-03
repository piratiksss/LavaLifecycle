package io.github.piratiksss.lavalifecycle;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = LavaLifecycle.MODID, dist = Dist.CLIENT)
public class LavaLifecycleClient {

    public LavaLifecycleClient(ModContainer container) {

        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                ConfigurationScreen::new
        );

    }
}