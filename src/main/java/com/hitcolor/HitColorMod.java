package com.hitcolor;

import com.hitcolor.gui.ClickGUI;
import com.hitcolor.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class HitColorMod implements ClientModInitializer {
    public static KeyBinding guiKey;
    public static KeyBinding panicKey;
    public static boolean hideVisuals = false;

    @Override
    public void onInitializeClient() {
        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.hitcolor.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.hitcolor"
        ));
        panicKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.hitcolor.panic",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_END,
                "category.hitcolor"
        ));

        ModuleManager.init();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (guiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGUI());
                }
            }
            while (panicKey.wasPressed()) {
                ModuleManager.panic(client);
            }
            ModuleManager.onTick(client);
        });
    }
}
