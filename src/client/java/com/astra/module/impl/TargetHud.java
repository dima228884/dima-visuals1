package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.BooleanSetting;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;

public class TargetHud extends Module {
    public final BooleanSetting showArmor = new BooleanSetting("Броня", true);
    public final BooleanSetting showDist = new BooleanSetting("Дистанция", true);

    private static Entity target;
    private static long lastAttack;

    public TargetHud() {
        super("Target HUD", "Панель противника", "HUD");
        register(showArmor); register(showDist);

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (entity instanceof PlayerEntity) {
                target = entity;
                lastAttack = System.currentTimeMillis();
            }
            return ActionResult.PASS;
        });
    }

    public void render(DrawContext ctx, MinecraftClient mc) {
        if (target == null || !target.isAlive()) return;
        // панель живёт 3 секунды после последнего удара
        if (System.currentTimeMillis() - lastAttack > 3000) return;

        int x = 10, y = 60, w = 130, h = 30;
        ctx.fill(x, y, x + w, y + h, 0xC017161d);
        ctx.drawBorder(x, y, w, h, 0xFF7c3aed);

        String name = target.getName().getString();
        ctx.drawString(mc.textRenderer, name, x + 5, y + 4, 0xFFFFFF, false);

        float hpFrac = target.getHealth() / target.getMaxHealth();
        int barW = (int) ((w - 10) * hpFrac);
        ctx.fill(x + 5, y + 16, x + w - 5, y + 21, 0xFF444444);
        ctx.fill(x + 5, y + 16, x + 5 + Math.max(barW, 1), y + 21, 0xFFFF3333);

        if (showDist.value) {
            double dist = target.distanceTo(mc.player);
            ctx.drawString(mc.textRenderer, String.format("%.1f м", dist), x + 5, y + h - 8, 0xAAAAAA, false);
        }
    }
}
