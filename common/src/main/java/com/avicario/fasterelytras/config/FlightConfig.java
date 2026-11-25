package com.avicario.fasterelytras.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FlightConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static FlightConfig instance;
    private static Path configFile = Paths.get("config", "fasterelytras.json");

    // Client
    private boolean showSpeedometer = false;
    private boolean enableVertical = false;

    // Defaults
    private boolean altitudeDeterminesSpeed = true;
    private double minSpeed = 36.0;
    private double maxSpeed = 39.0;
    private double minHeight = 0.0;
    private double maxHeight = 256.0;

    /**
     * Called by the loader entry point with the loader specific config directory.
     */
    public static void init(Path configDirectory) {
        configFile = configDirectory.resolve("fasterelytras.json");
        instance = loadConfig();
    }

    public static FlightConfig getOrCreateInstance() {
        if (instance == null) {
            instance = loadConfig();
        }
        return instance;
    }

    private static FlightConfig loadConfig() {
        try {
            if (Files.exists(configFile)) {
                String json = Files.readString(configFile);
                FlightConfig loaded = GSON.fromJson(json, FlightConfig.class);
                if (loaded != null) {
                    return loaded;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new FlightConfig();
    }

    public void save() {
        try {
            Path parent = configFile.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(configFile, GSON.toJson(this));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void resetToDefaults() {
        this.altitudeDeterminesSpeed = true;
        this.minSpeed = 36.0;
        this.maxSpeed = 39.0;
        this.minHeight = 0.0;
        this.maxHeight = 256.0;
        this.showSpeedometer = false;
        this.enableVertical = false;
        save();
    }

    public boolean isShowSpeedometer() {
        return showSpeedometer;
    }

    public void setShowSpeedometer(boolean showSpeedometer) {
        this.showSpeedometer = showSpeedometer;
        save();
    }

    public boolean isEnableVertical() {
        return enableVertical;
    }

    public void setEnableVertical(boolean enableVertical) {
        this.enableVertical = enableVertical;
        save();
    }

    public boolean isAltitudeDeterminesSpeed() {
        return altitudeDeterminesSpeed;
    }

    public void setAltitudeDeterminesSpeed(boolean altitudeDeterminesSpeed) {
        this.altitudeDeterminesSpeed = altitudeDeterminesSpeed;
        save();
    }

    public double getMinSpeed() {
        return minSpeed;
    }

    public void setMinSpeed(double minSpeed) {
        this.minSpeed = minSpeed;
        save();
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(double maxSpeed) {
        this.maxSpeed = maxSpeed;
        save();
    }

    public double getMinHeight() {
        return minHeight;
    }

    public void setMinHeight(double minHeight) {
        this.minHeight = minHeight;
        save();
    }

    public double getMaxHeight() {
        return maxHeight;
    }

    public void setMaxHeight(double maxHeight) {
        this.maxHeight = maxHeight;
        save();
    }
}
