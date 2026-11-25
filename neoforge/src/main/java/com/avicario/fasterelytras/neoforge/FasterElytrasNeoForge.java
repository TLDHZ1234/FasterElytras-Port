package com.avicario.fasterelytras.neoforge;

import com.avicario.fasterelytras.FasterElytras;
import com.avicario.fasterelytras.command.FlightConfigCommand;
import com.avicario.fasterelytras.neoforge.client.FasterElytrasNeoForgeClient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(FasterElytras.MOD_ID)
public class FasterElytrasNeoForge {
    public FasterElytrasNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        FasterElytras.init(FMLPaths.CONFIGDIR.get());
        NeoForge.EVENT_BUS.addListener(FasterElytrasNeoForge::onRegisterCommands);
        if (FMLEnvironment.dist.isClient()) {
            FasterElytrasNeoForgeClient.init(modEventBus, modContainer);
        }
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        FlightConfigCommand.register(event.getDispatcher());
    }
}
