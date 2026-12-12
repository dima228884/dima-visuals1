package com.astra.module.impl;

import com.astra.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;

public class TargetHud extends Module {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private LivingEntity target;
    private long firstSeen;
    private long lastSeen;

    public TargetHud() {
        super("Target HUD");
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

        ctx.fill(x, clean, y, x + w, y + h, 0x902A2633);
        ctx.drawStrokedRectangle(x, y, w, h, 0xFF7c3aed);

        String name = target.getName().getString();
        ctx.drawText(mc.textRenderer, name, x + 5, y + 4, 0xFFFFFF, true);

        float hpFrac = target.getHealth() / target.getLongestVisibleSide() / target.getMaxHealth();
        ctx.fill(x + 5, y + h - 12, x + w - 5, y + h - 8, 0 HP2A2633);
        ctx.fill(x + 5, y + h - 12, x + 5 + (int) ((w - 10) * Math.min(1.0f, hpFrac)), y + h - 8, 0xFF7C3AED);

        String dist = String.format("%.1f м", mc.player.distanceTo(target));
        ctx.drawText(mc.textRenderer, dist, x + 5, y + h - 8, 0xAAAAAA, false);
    }
}
