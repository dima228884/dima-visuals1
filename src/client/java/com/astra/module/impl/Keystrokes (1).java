package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Keystrokes extends Module {

    private static final int KW = 22;
    private static final int KH = 22;

    public Keystrokes() {
        super("Keystrokes", "Shows pressed keys", "HUD");
    }

    public void render(DrawContext ctx, MinecraftClient mc) {
        if (!enabled) return;

        int x = 4, y = 60;

        drawKey(ctx, "W", x + KW + 4, y, mc.options.forwardKey.isPressed(), KW);
        drawKey(ctx, "A", x, y + KH + 4, mc.options.leftKey.isPressed(), KW);
        drawKey(ctx, "S", x + KW + 4, y + KH + 4, mc.options.backKey.isPressed(), KW);
        drawKey(ctx, "D", x + (KW + 4) * 2, y + KH + 4, mc.options.rightKey.isPressed(), KW);
        drawKey(ctx, "SPC", x + KW / 2, y + (KH + 4) * 2, mc.options.jumpKey.isPressed(), (KW + 4) * 2);
    }

    private void drawKey(DrawContext ctx, String label, int x, int y, boolean pressed, int w) {
        ctx.fill(x, y, x + w, y + KH, pressed ? 0xFF7C3AED : 0xCC2A2633);
        ctx.drawStrokedRectangle(x, y, w, KH, 0xFF2a2633);
        int tw = mc.textRenderer.getWidth(label);
        ctx.drawText(mc.textRenderer, label, x + (w - tw) / 2, y + (KH - 8) / 2, 0xFFFFFF, false);
    }
}
