package com.avicario.fasterelytras.client;

import net.minecraft.network.chat.Component;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Rolling average of the last frames, mirroring the original single loader implementation.
 */
public final class Speedometer {
    private static final int MAX_SAMPLES = 20;
    private static final Deque<Double> SAMPLES = new ArrayDeque<>();

    private Speedometer() {
    }

    public static void add(double speed) {
        SAMPLES.addLast(speed);
        while (SAMPLES.size() > MAX_SAMPLES) {
            SAMPLES.removeFirst();
        }
    }

    public static double getAverage() {
        if (SAMPLES.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (double sample : SAMPLES) {
            sum += sample;
        }
        return sum / SAMPLES.size();
    }

    public static String getDisplayText() {
        return Component.translatable("hud.fasterelytras.speed", String.format("%.2f", getAverage())).getString();
    }
}
