package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.BooleanSetting;
import com.astra.settings.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Keystrokes extends Module {
    public final BooleanSetting showCps = new BooleanSetting("CPS", true);
    public final BooleanSetting showMouse = new BooleanSetting("Кнопки мыши", true);
    public final SliderSetting scale = new SliderSetting("Размер", 100, 70, 150, 5);

    public Keystrokes() {
        super("Keystrokes", "Нажатия клавиш", "HUD");
        register(showCps); register(showMouse); register(scale);
    }

    public void render(DrawContext ctx, MinecraftClient mc) {
        int x = 10, y = 140, s = scale.getInt();
        int w = 60 * s / 100, h = 20 * s / 100, gap = 2;

        key(ctx, mc.options.forwardKey.isPressed(), x + w + gap, y, w, h, "W");
        key(ctx, mc.options.leftKey.isPressed(), x, y + h + gap, w, h, "A");
        key(ctx, mc.options.backKey.isPressed(), x + w + gap, y + h + gap, w, h, "S");
        key(ctx, mc.options.rightKey.isPressed(), x + (w + gap) * 2, y + h + gap, w, h, "D");

        if (showMouse.value) {
            key(ctx, mc.options.attackKey.isPressed(), x, y + (h + gap) * 2, w, h, "LMB");
            key(ctx, mc.options.useKey.isPressed(), x + w + gap, y + (h + gap) * 2, w, h, "RMB");
        }
    }

    private void key(DrawContext ctx, boolean pressed, int x, int y, int w, int h, String label) {
        int bg = pressed ? 0xE07c3aed : 0xC01b1a23;
        ctx.fill(x, y, x + w, y + h, bg);
        ctx.drawBorder(x, y, w, h, 0xFF2a2633);
        MinecraftClient mc = MinecraftClient.getInstance();
        int tw = mc.textRenderer.getWidth(label);
        ctx.drawString(mc.textRenderer, label, x + (w - tw) / 2, y + (h - 8) / 2, 0xFFFFFF, false);
    }
}
