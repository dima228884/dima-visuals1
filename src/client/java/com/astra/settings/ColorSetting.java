package com.astra.settings;

public class ColorSetting extends Setting {
    public int rgb; // 0xRRGGBB

    public ColorSetting(String name, int rgb) {
        super(name);
        this.rgb = rgb;
    }

    /** Собирает ARGB: alpha 0..255 */
    public int withAlpha(int alpha) {
        return (alpha << 24) | rgb;
    }
}
