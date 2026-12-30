package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public class Hud extends Module {
    public boolean showCoords = true;
    public boolean showFps = true;
    public boolean showArmor = true;

    public Hud() {
        super("HUD", "On-screen info");
    }

    @Override
    public void onTick(MinecraftClient client) {
        // Рендер через HudRenderCallback
    }
}
