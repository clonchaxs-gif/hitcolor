package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public class Reach extends Module {
    public float reach = 3.0f;

    public Reach() {
        super("Reach", "Extended attack range");
    }

    @Override
    public void onTick(MinecraftClient client) {
        // Реализуется через миксин на EntityInteractionRange
    }
}
