package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Watermark extends Module {

    public Watermark() {
        super("Watermark", "Astra overlay", "HUD");
    }

    public void render(DrawContext ctx, MinecraftClient mc) {
        if (!enabled) return;

        String text = "Astra Visuals 1.0";
        ctx.fill(0, 0, mc.textRenderer.getWidth(text) + 12, 16, 0x902A2633);
        ctx.drawText(mc.textRenderer, text, 4, 4, 0xFF7C3AED, true);
    }
}
