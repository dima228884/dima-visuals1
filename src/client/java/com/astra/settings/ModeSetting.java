package com.astra.settings;

public class ModeSetting extends Setting {
    public final String[] modes;
    public int index;

    public ModeSetting(String name, String... modes) {
        super(name);
        this.modes = modes;
    }

    public String get() { return modes[index]; }
    public boolean is(String mode) { return get().equals(mode); }
}
