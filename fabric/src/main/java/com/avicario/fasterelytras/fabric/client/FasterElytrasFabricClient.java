package com.avicario.fasterelytras.fabric.client;

import com.avicario.fasterelytras.client.HudRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

public class FasterElytrasFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((graphics, tickCounter) -> HudRenderer.render(graphics));
    }
}
