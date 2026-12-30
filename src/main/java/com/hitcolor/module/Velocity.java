package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public class Velocity extends Module {
    public float horizontal = 0.3f;
    public float vertical = 0.3f;

    public Velocity() {
        super("Velocity", "Reduce knockback");
    }

    @Override
    public void onTick(MinecraftClient client) {
        // Реализуется через миксин на ClientPlayerEntity.setVelocity
    }
}
