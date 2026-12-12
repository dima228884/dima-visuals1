package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.BooleanSetting;
import com.astra.settings.ColorSetting;
import com.astra.settings.SliderSetting;

public class Hitboxes extends Module {
    public final BooleanSetting players = new BooleanSetting("Игроки", true);
    public final BooleanSetting mobs = new BooleanSetting("Мобы", false);
    public final ColorSetting color = new ColorSetting("Цвет", 0xff2e2e);
    public final SliderSetting alpha = new SliderSetting("Прозрачность", 60, 0, 100, 5);

    public Hitboxes() {
        super("Hitboxes", "Хитбоксы противников", "Бой");
        register(players); register(mobs); register(color); register(alpha);
    }
}
