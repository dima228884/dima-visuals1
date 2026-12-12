package com.astra.gui;

import com.astra.AstraClient;
import com.astra.module.Module;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 140;
    private static final int ROW_H = 16;
    private static final int PAD = 6;

    public ClickGuiScreen() {
        super(Text.literal("Astra"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx, mouseX, mouseY, delta);

        int x = 20, col = 0, y0 = 40, y = y0;
        for (Module m : AstraClient.manager.modules) {
            if (y > 200) { y = y0; col++; }
            int px = x + col * (PANEL_W + PAD);
            int c = m.enabled ? 0xFF7C3AED : 0xFF2A2633;
            ctx.fill(px, y, px + PANEL_W, y + ROW_H, c);
            ctx.drawText(textRenderer, m.name, px + 5, y + 4, 0xFFFFFF, false);
            y += ROW_H + 2;
        }

        ctx.drawText(textRenderer, "Astra Visuals", 20, 20, 0xFF7C3AED, true);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int x = 20, col = 0, y0 = 40, y = y0;
        for (Module m : AstraClient.manager.modules) {
            if (y > 200) { y = y0; col++; }
            int px = x + col * (PANEL_W + PAD);
            if (mouseX >= px && mouseX <= px + PANEL_W && mouseY >= y && mouseY <= y + ROW_H) {
                m.toggle();
                return true;
            }
            y += ROW_H + 2;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
