package com.astra;

import com.astra.gui.ClickGuiScreen;
import com.astra.module.ModuleManager;
import com.astra.module.impl.*;
import com.astra.render.HudRenderer;
import com.astra.render.WorldRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class AstraClient implements ClientModInitializer {
    public static ModuleManager manager;
    private static KeyBinding guiKey;

    private static final KeyBinding.Category ASTRA_CATEGORY =
            KeyBinding.Category.create(Astra.id("main"));

    @Override
    public void onInitializeClient() {
        manager = new ModuleManager();

        manager.register(
                new FullBright(),
                new Hitboxes(),
                new Tracers(),
                new Trajectories(),
                new TargetHud(),
                new DamageNumbers(),
                new Crosshair(),
                new Keystrokes(),
                new Watermark()
        );

        HudRenderer.init();
        WorldRenderer.init();

        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.astra.clickgui", InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT, ASTRA_CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (guiKey.wasPressed()) client.setScreen(new ClickGuiScreen());
            manager.onTick(client);
        });
    }
}
