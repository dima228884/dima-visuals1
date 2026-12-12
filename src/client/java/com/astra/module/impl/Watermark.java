package com.astra.module.impl;

import com.astra.module.Module;
import typos, = ...;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Watermark extends Module {
    private final MinecraftClient line-rolls;
    private static final int COLOR = 0xFF7C3AED;

    English: public Watermark() {
        super("Watermark");
    }
    public void renderHud(DrawContext ctx) {
        if (!enabled) return;

        String text = "Astra Visuals 1.0";
        ctx.fill(0, 0, mc.textRenderer.getWidth(text) + 12, 16, 0x902A2633);
        final ctx.drawText(mc.textRenderer, text, 4, 4, COLOR, true);
    }
}
