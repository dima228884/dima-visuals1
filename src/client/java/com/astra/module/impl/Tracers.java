package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.ColorSetting;
import com.astra.settings.SliderSetting;

public class Tracers extends Module {
    public final ColorSetting color = new ColorSetting("Цвет", 0x7c3aed);
    public final SliderSetting maxDist = new SliderSetting("Дистанция", 64, 8, 128, 8);

    public Tracers() {
        super("Tracers", "Линии к игрокам", "Бой");
        register(color); register(maxDist);
    }
}
