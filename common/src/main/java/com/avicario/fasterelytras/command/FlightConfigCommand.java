package com.avicario.fasterelytras.command;

import com.avicario.fasterelytras.config.FlightConfig;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public final class FlightConfigCommand {
    private FlightConfigCommand() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("fasterelytras")
                .requires(source -> source.hasPermission(2))
                .then(literal("config")
                        .then(literal("show")
                                .executes(FlightConfigCommand::showConfig))
                        .then(literal("set")
                                .then(literal("altitudeDeterminesSpeed")
                                        .then(argument("value", BoolArgumentType.bool())
                                                .executes(context -> setAltitudeDeterminesSpeed(context, BoolArgumentType.getBool(context, "value")))))
                                .then(literal("minSpeed")
                                        .then(argument("value", DoubleArgumentType.doubleArg(0))
                                                .executes(context -> setMinSpeed(context, DoubleArgumentType.getDouble(context, "value")))))
                                .then(literal("maxSpeed")
                                        .then(argument("value", DoubleArgumentType.doubleArg(0))
                                                .executes(context -> setMaxSpeed(context, DoubleArgumentType.getDouble(context, "value")))))
                                .then(literal("minHeight")
                                        .then(argument("value", DoubleArgumentType.doubleArg())
                                                .executes(context -> setMinHeight(context, DoubleArgumentType.getDouble(context, "value")))))
                                .then(literal("maxHeight")
                                        .then(argument("value", DoubleArgumentType.doubleArg())
                                                .executes(context -> setMaxHeight(context, DoubleArgumentType.getDouble(context, "value"))))))
                        .then(literal("reset")
                                .executes(FlightConfigCommand::resetConfig))));
    }

    private static int showConfig(CommandContext<CommandSourceStack> context) {
        FlightConfig config = FlightConfig.getOrCreateInstance();

        Component configText = Component.literal("")
                .append(Component.translatable("command.fasterelytras.config.current"))
                .append("\n")
                .append(Component.translatable("command.fasterelytras.config.altitude_determines_speed", config.isAltitudeDeterminesSpeed()))
                .append("\n")
                .append(Component.translatable("command.fasterelytras.config.min_speed", config.getMinSpeed()))
                .append("\n")
                .append(Component.translatable("command.fasterelytras.config.max_speed", config.getMaxSpeed()))
                .append("\n")
                .append(Component.translatable("command.fasterelytras.config.min_height", config.getMinHeight()))
                .append("\n")
                .append(Component.translatable("command.fasterelytras.config.max_height", config.getMaxHeight()));

        context.getSource().sendSuccess(() -> configText, true);
        return Command.SINGLE_SUCCESS;
    }

    private static int setAltitudeDeterminesSpeed(CommandContext<CommandSourceStack> context, boolean value) {
        FlightConfig.getOrCreateInstance().setAltitudeDeterminesSpeed(value);
        context.getSource().sendSuccess(
                () -> Component.translatable("command.fasterelytras.set.altitude_determines_speed", value), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int setMinSpeed(CommandContext<CommandSourceStack> context, double value) {
        FlightConfig.getOrCreateInstance().setMinSpeed(value);
        context.getSource().sendSuccess(
                () -> Component.translatable("command.fasterelytras.set.min_speed", value), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int setMaxSpeed(CommandContext<CommandSourceStack> context, double value) {
        FlightConfig.getOrCreateInstance().setMaxSpeed(value);
        context.getSource().sendSuccess(
                () -> Component.translatable("command.fasterelytras.set.max_speed", value), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int setMinHeight(CommandContext<CommandSourceStack> context, double value) {
        FlightConfig.getOrCreateInstance().setMinHeight(value);
        context.getSource().sendSuccess(
                () -> Component.translatable("command.fasterelytras.set.min_height", value), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int setMaxHeight(CommandContext<CommandSourceStack> context, double value) {
        FlightConfig.getOrCreateInstance().setMaxHeight(value);
        context.getSource().sendSuccess(
                () -> Component.translatable("command.fasterelytras.set.max_height", value), true);
        return Command.SINGLE_SUCCESS;
    }

    private static int resetConfig(CommandContext<CommandSourceStack> context) {
        FlightConfig.getOrCreateInstance().resetToDefaults();
        context.getSource().sendSuccess(
                () -> Component.translatable("command.fasterelytras.reset"), true);
        return Command.SINGLE_SUCCESS;
    }
}
