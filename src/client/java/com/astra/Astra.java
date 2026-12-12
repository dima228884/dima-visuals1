package com.astra;

import net.minecraft.util.Identifier;

public final class Astra {
    public static final String MOD_ID = "astra";

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
