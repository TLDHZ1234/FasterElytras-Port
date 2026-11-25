package com.avicario.fasterelytras.client;

import com.avicario.fasterelytras.config.FlightConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Cloth Config screen shared by all three loaders; the loader specific part is only
 * how the factory is registered (ModMenu on Fabric, extension points elsewhere).
 */
public final class ClothConfigIntegration {
    private ClothConfigIntegration() {
    }

    public static Screen create(Screen parent) {
        FlightConfig config = FlightConfig.getOrCreateInstance();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("title.fasterelytras.config"))
                .setSavingRunnable(config::save);

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory settings = builder.getOrCreateCategory(Component.translatable("category.fasterelytras.settings"));

        settings.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.fasterelytras.show_speedometer"), config.isShowSpeedometer())
                .setDefaultValue(false)
                .setTooltip(Component.translatable("tooltip.fasterelytras.show_speedometer"))
                .setSaveConsumer(config::setShowSpeedometer)
                .build());

        settings.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.fasterelytras.enable_vertical"), config.isEnableVertical())
                .setDefaultValue(false)
                .setTooltip(Component.translatable("tooltip.fasterelytras.enable_vertical"))
                .setSaveConsumer(config::setEnableVertical)
                .build());

        settings.addEntry(entryBuilder.startBooleanToggle(Component.translatable("option.fasterelytras.altitude_determines_speed"), config.isAltitudeDeterminesSpeed())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("tooltip.fasterelytras.altitude_determines_speed"))
                .setSaveConsumer(config::setAltitudeDeterminesSpeed)
                .build());

        settings.addEntry(entryBuilder.startDoubleField(Component.translatable("option.fasterelytras.min_speed"), config.getMinSpeed())
                .setDefaultValue(36.0)
                .setTooltip(Component.translatable("tooltip.fasterelytras.min_speed"))
                .setSaveConsumer(config::setMinSpeed)
                .build());

        settings.addEntry(entryBuilder.startDoubleField(Component.translatable("option.fasterelytras.max_speed"), config.getMaxSpeed())
                .setDefaultValue(39.0)
                .setTooltip(Component.translatable("tooltip.fasterelytras.max_speed"))
                .setSaveConsumer(config::setMaxSpeed)
                .build());

        settings.addEntry(entryBuilder.startDoubleField(Component.translatable("option.fasterelytras.min_height"), config.getMinHeight())
                .setDefaultValue(0.0)
                .setTooltip(Component.translatable("tooltip.fasterelytras.min_height"))
                .setSaveConsumer(config::setMinHeight)
                .build());

        settings.addEntry(entryBuilder.startDoubleField(Component.translatable("option.fasterelytras.max_height"), config.getMaxHeight())
                .setDefaultValue(256.0)
                .setTooltip(Component.translatable("tooltip.fasterelytras.max_height"))
                .setSaveConsumer(config::setMaxHeight)
                .build());

        return builder.build();
    }
}
