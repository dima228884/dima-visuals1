package com.astra.module.impl;

import com.astra.module.Module;
import com.astra.settings.BooleanSetting;
import com.astra.settings.ModeSetting;

/**
 * ЗАГЛУШКА: логика цифр урона добавляется после подключения
 * события урона (client-side оценка урона) под 1.21.11.
 */
public class DamageNumbers extends Module {
    public final ModeSetting style = new ModeSetting("Стиль", "Обычный", "Крит красным", "Хил зелёным");
    public final BooleanSetting floating = new BooleanSetting("Парящие цифры", true);

    public DamageNumbers() {
        super("Damage Numbers", "Цифры урона", "Бой");
        register(style); register(floating);
    }
}
