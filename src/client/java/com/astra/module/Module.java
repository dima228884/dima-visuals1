package com.astra.module;

import com.astra.settings.Setting;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
    public final String name;
    public final String description;
    public final String category;
    public boolean enabled;
    public final List<Setting> settings = new ArrayList<>();

    protected Module(String name, String description, String category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
    }

    public void register(Setting s) { settings.add(s); }
    public void onTick(MinecraftClient client) {}
    protected void onEnable() {}
    protected void onDisable() {}
}
