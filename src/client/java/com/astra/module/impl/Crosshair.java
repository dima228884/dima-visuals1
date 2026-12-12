package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.BooleanSetting;
import com.astra.settings.ColorSetting;
import com.astra.settings.ModeSetting;
import com.astra.settings.SliderSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Crosshair extends Module {
    public final ModeSetting style = new ModeSetting("Форма", "Крест", "Точка", "Круг", "Ромб");
    public final ColorSetting color = new ColorSetting("Цвет", 0xffffff);
    public final BooleanSetting hitAnimation = new BooleanSetting("Анимация попадания", true);
    public final SliderSetting thickness = new SliderSetting("Толщина", 2, 1, 6, 1);

    public Crosshair() {
        super("Crosshair", "Свой прицел", "HUD");
        register(style); register(color); register(hitAnimation); register(thickness);
    }

    public void render(DrawContext ctx, MinecraftClient mc) {
        int cx = ctx.getScaledWindowWidth() / 2;
        int cy = ctx.getScaledWindowHeight() / 2;
        int t = thickness.getInt();
        int argb = color.withAlpha(255);

        if (style.is("Точка")) {
            ctx.fill(cx - t / 2, cy - t / 2, cx + t / 2, cy + t / 2, argb);
        } else {
            int len = 6 + t;
            ctx.fill(cx - len, cy - t / 2, cx + len, cy + t / 2, argb);
            ctx.fill(cx - t / 2, cy - len, cx + t / 2, cy + len, argb);
        }
    }
}
