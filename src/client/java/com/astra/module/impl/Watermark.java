package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Watermark extends Module {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private static final int COLOR = 0xFF7C3AED;

    public Watermark() {
        super("Watermark");
    }
}
