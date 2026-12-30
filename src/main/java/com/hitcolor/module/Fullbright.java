package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public class Fullbright extends Module {
    public Fullbright() {
        super("Fullbright", "Max gamma");
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.options == null) return;
        client.options.getGamma().setValue(10.0);
    }

    @Override
    public void onToggle() {
        var client = MinecraftClient.getInstance();
        if (client.options != null && !enabled) {
            client.options.getGamma().setValue(1.0);
        }
    }
}
