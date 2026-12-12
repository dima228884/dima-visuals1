package com.astra.settings;

public class SliderSetting extends Setting {
    public double value, min, max, step;

    public SliderSetting(String name, double value, double min, double max, double step) {
        super(name);
        this.value = value;
        this.min = min;
        this.max = max;
        this.step = step;
    }

    public int getInt() { return (int) value; }
}
