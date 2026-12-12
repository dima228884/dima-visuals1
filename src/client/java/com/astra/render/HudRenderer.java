package com.astra.render;

import com.astra.Astra;
import com.astra.AstraClient;
import com.astra.module.impl.Crosshair;
import com.astra.module.impl.Keystrokes;
import com.astra.module.impl.TargetHud;
import com.astra.module.impl.Watermark;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public final class HudRenderer {
    public static void init() {
        HudElementRegistry.addLast(Astra.id("widgets"), HudRenderer::render);
    }

    private static void render(DrawContext ctx, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;

        for (var m : AstraClient.manager.modules) {
            if (!m.enabled) continue;
            if (m instanceof Watermark w) w.render(ctx, mc);
            if (m instanceof TargetHud t) t.render(ctx, mc);
            if (m instanceof Keystrokes k) k.render(ctx, mc);
            if (m instanceof Crosshair c) c.render(ctx, mc);
        }
    }
}
