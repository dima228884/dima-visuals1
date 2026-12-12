package com.astra.module;

import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public final List<Module> modules = new ArrayList<>();

    public void register(Module... mods) {
        modules.addAll(List.of(mods));
    }

    public void onTick(MinecraftClient client) {
        for (Module m : modules) {
            if (m.enabled) m.onTick(client);
        }
    }

    @SuppressWarnings("unchecked")
    public <T extends Module> T get(Class<T> clazz) {
        for (Module m : modules) {
            if (clazz.isInstance(m)) return (T) m;
        }
        return null;
    }
}
