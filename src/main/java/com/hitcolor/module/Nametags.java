package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public class Nametags extends Module {
    public float scale = 1.5f;

    public Nametags() {
        super("Nametags", "Larger nametags");
    }

    @Override
    public void onTick(MinecraftClient client) {
        // Рендер через миксин на EntityRenderer
    }
}
