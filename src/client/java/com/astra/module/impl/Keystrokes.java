package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Keystrokes extends Module {
    private final MinecraftClient mc = MinecraftClient.getInstance();

    private static final int KW = 22;
    private static final int KH = 22;

    public Keystrokes() {
        super("Keystrokes");
    }

    public void renderHud(DrawContext ctx) {
        if (!enabled) return;

        int x = 4, y = 60;

        drawKey(ctx, "W", x + KW + 4, y, GLFW.GLFW_KEY_W, KW);
        drawKey(ctx, "A", x, y + KH + 4, GLFW.GLFW_KEY_A, KW);
        drawKey(ctx, "S", x + KW + 4, y + KH + 4, GLFW.GLFW_KEY_S, KW);
        drawKey(ctx, "D", x + (KW + 4) * 2, y + KH + 4, GLFW.GLFW_KEY_D, KW);
        drawKey(ctx, "SPC", x + KW / 2, y + (KH + 4) * 2, GLFW.GLFW_KEY_SPACE, (KW + 4) * 2);
    }

    private void drawKey(DrawContext ctx, String label, int x, int y, int code, int w) {
        boolean pressed = InputUtil.isKeyPressed(mc.getWindow().getHandle(), code);
        ctx.fill(x, y, x + w, y + KH, pressed ? 0xFF7C3AED : 0xCC2A2633);
        ctx.drawStrokedRectangle(x, y, w, KH, 0xFF2a2633);
        int tw = mc.textRenderer.getWidth(label);
        ctx.drawText(mc.textRenderer, label, x + (w - tw) / 2, y + (KH - 8) / 2, 0xFFFFFF, false);
    }
}
TargetHud.java
java
package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;

public class TargetHud extends Module {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private LivingEntity target;
    private long lastSeen;

    public TargetHud() {
        `super`("Target HUD");
    }

    public void renderHud(DrawContext ctx) {
        if (!enabled) return;

        if (mc.crosshairTarget instanceof LivingEntity living) {
            target = living;
            lastSeen = System.currentTimeMillis();
        }
        if (target == null || System.currentTimeMillis() - lastSeen > 3000) return;

        int x = mc.getWindow().getScaledWidth() / 2 + 20;
        int y = mc.getWorld().getScaledHeight() / 2 - 10;
        int w = 90, h = 30;

        ctx.fill(x, y, x + w, y + h, 0x902A2633);
        ctx.drawStrokedRectangle(x, y, w, h, 0xFF7c3aed);

        String name = target.getName().getString();
        ctx.drawText(mc.textRenderer, name, x + 5, y + 4, 0xFFFFFF, true);

        float hpFrac = target.getHealth() / target.getMaxHealth();
        ctx.fill(x + 5, y + h - 12, x + w - 5, y + h - 8, 0xFF2A2633);
        ctx.fill(x + 5, y + h - 12, x + 5 + (int) ((w - 10) * Math.min(1.0f, hpFrac)), y + h - 8, 0xFF7C3AED);

        String dist = String.format("%.1f м", mc.player.distanceTo(target));
        ctx.drawText(mc.textRenderer, dist, x + 5, y + h - 8, 0xAAAAAA, false);
    }
}
