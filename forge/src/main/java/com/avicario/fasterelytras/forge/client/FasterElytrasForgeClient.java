package com.avicario.fasterelytras.forge.client;

import com.avicario.fasterelytras.client.ClothConfigIntegration;
import com.avicario.fasterelytras.client.HudRenderer;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class FasterElytrasForgeClient {
    private static final IGuiOverlay SPEEDOMETER =
            (gui, graphics, partialTick, width, height) -> HudRenderer.render(graphics);

    private FasterElytrasForgeClient() {
    }

    public static void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(FasterElytrasForgeClient::onRegisterGuiOverlays);
        if (ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(
                    ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory(
                            (minecraft, parent) -> ClothConfigIntegration.create(parent)));
        }
    }

    private static void onRegisterGuiOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("fasterelytras_speedometer", SPEEDOMETER);
    }
}
