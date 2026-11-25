package com.avicario.fasterelytras.fabric;

import com.avicario.fasterelytras.FasterElytras;
import com.avicario.fasterelytras.command.FlightConfigCommand;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;

public class FasterElytrasFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FasterElytras.init(FabricLoader.getInstance().getConfigDir());
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                FlightConfigCommand.register(dispatcher));
    }
}
