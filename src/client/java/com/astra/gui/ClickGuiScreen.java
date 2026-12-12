package com.astra.gui;

import com.astra.AstraClient;
import com.astra.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 140, ROW_H = 16, PAD = 6, COL_H = 220;

    public ClickGuiScreen() {
        super(Text.literal("Astra"));
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        renderBackground(ctx, mx, my, delta);

        List<Module> mods = AstraClient.manager.modules;
        int x = 20, y0 = 40, col = 0, y = y0;

        for (Module m : mods) {
            if (y > y0 + COL_H) { y = y0; col++; }
            int px = x + col * (PANEL_W + PAD);
            int bg = m.enabled ? 0xFF7c3aed : 0xFF2a2633;
            ctx.fill(px, y, px + PANEL_W, y + ROW_H, bg);
            ctx.drawString(textRenderer, m.name, px + 5, y + 4, 0xFFFFFF, false);
            y += ROW_H + 2;
        }

        ctx.drawString(textRenderer, "Astra Visuals", 20, 20, 0xFF7c3aed, true);
        super.render(ctx, mx, my, delta);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        List<Module> mods = AstraClient.manager.modules;
        int x = 20, y0 = 40, col = 0, y = y0;

        for (Module m : mods) {
            if (y > y0 + COL_H) { y = y0; col++; }
            int px = x + col * (PANEL_W + PAD);
            if (mx >= px && mx <= px + PANEL_W && my >= y && my <= y + ROW_H) {
                m.toggle();
                return true;
            }
            y += ROW_H + 2;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
