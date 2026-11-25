package com.avicario.fasterelytras.neoforge.client;

import com.avicario.fasterelytras.FasterElytras;
import com.avicario.fasterelytras.client.ClothConfigIntegration;
import com.avicario.fasterelytras.client.HudRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class FasterElytrasNeoForgeClient {
    private FasterElytrasNeoForgeClient() {
    }

    public static void init(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(FasterElytrasNeoForgeClient::onRegisterGuiLayers);
        if (ModList.get().isLoaded("cloth_config")) {
            modContainer.registerExtensionPoint(IConfigScreenFactory.class,
                    (IConfigScreenFactory) (container, parent) -> ClothConfigIntegration.create(parent));
        }
    }

    private static void onRegisterGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(FasterElytras.MOD_ID, "speedometer"),
                (graphics, deltaTracker) -> HudRenderer.render(graphics));
    }
}
