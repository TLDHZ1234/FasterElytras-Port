package com.avicario.fasterelytras.forge;

import com.avicario.fasterelytras.FasterElytras;
import com.avicario.fasterelytras.command.FlightConfigCommand;
import com.avicario.fasterelytras.forge.client.FasterElytrasForgeClient;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod(FasterElytras.MOD_ID)
public class FasterElytrasForge {
    public FasterElytrasForge() {
        FasterElytras.init(FMLPaths.CONFIGDIR.get());
        MinecraftForge.EVENT_BUS.addListener(FasterElytrasForge::onRegisterCommands);
        if (FMLEnvironment.dist.isClient()) {
            FasterElytrasForgeClient.init();
        }
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        FlightConfigCommand.register(event.getDispatcher());
    }
}
