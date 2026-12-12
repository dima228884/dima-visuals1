package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.BooleanSetting;
import com.astra.settings.ColorSetting;

/**
 * ЗАГЛУШКА: настройки готовы, отрисовка траекторий снарядов
 * подключается после проверки класса ProjectileUtil под 1.21.11.
 */
public class Trajectories extends Module {
    public final BooleanSetting arrows = new BooleanSetting("Стрелы", true);
    public final BooleanSetting pearls = new BooleanSetting("Перлы", true);
    public final BooleanSetting potions = new BooleanSetting("Зелья", false);
    public final BooleanSetting tridents = new BooleanSetting("Трезубцы", true);
    public final ColorSetting color = new ColorSetting("Цвет", 0xffd166);

    public Trajectories() {
        super("Trajectories", "Траектории снарядов", "Бой");
        register(arrows); register(pearls); register(potions);
        register(tridents); register(color);
    }
}
