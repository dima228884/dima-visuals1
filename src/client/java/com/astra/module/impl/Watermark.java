package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.ColorSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Watermark extends Module {
    public final ColorSetting color = new ColorSetting("Цвет", 0x7c3aed);

    public Watermark() {
        super("Watermark", "Плашка клиента", "HUD");
        register(color);
    }

    public void render(DrawContext ctx, MinecraftClient mc) {
        String text = "Astra | " + mc.getCurrentFps() + " FPS";
        ctx.drawString(mc.textRenderer, text, 4, 4, color.withAlpha(255), true);
    }
}
