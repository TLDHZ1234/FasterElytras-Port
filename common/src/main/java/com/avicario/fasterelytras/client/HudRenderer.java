package com.avicario.fasterelytras.client;

import com.avicario.fasterelytras.config.FlightConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/**
 * Shared HUD implementation; each loader only wires the render callback up.
 */
public final class HudRenderer {
    private HudRenderer() {
    }

    public static void render(GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) {
            return;
        }

        FlightConfig config = FlightConfig.getOrCreateInstance();
        if (!config.isShowSpeedometer()) {
            return;
        }

        Speedometer.add(calculateSpeed(player, config.isEnableVertical()));
        graphics.drawString(minecraft.font, Speedometer.getDisplayText(), 10, 200, 0xFFFFFFFF, true);
    }

    private static double calculateSpeed(Player player, boolean includeVertical) {
        Vec3 velocity = player.getDeltaMovement();
        double horizontal = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z) * 20.0;
        if (!includeVertical || player.onGround()) {
            return horizontal;
        }
        return Math.sqrt(velocity.x * velocity.x + velocity.y * velocity.y + velocity.z * velocity.z) * 20.0;
    }
}
