package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;

public class FullBright extends Module {
    private double savedGamma = 1.0;

    public FullBright() {
        super("FullBright", "Максимальная яркость", "Визуал");
    }

    @Override
    protected void onEnable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        savedGamma = mc.options.getGamma().getValue();
        mc.options.getGamma().setValue(15.0);
    }

    @Override
    protected void onDisable() {
        MinecraftClient.getInstance().options.getGamma().setValue(savedGamma);
    }
}
