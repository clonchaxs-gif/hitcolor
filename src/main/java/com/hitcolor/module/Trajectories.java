package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public class Trajectories extends Module {
    public boolean showBows = true;
    public boolean showProjectiles = true;

    public Trajectories() {
        super("Trajectories", "Projectile trajectory lines");
    }

    @Override
    public void onTick(MinecraftClient client) {
        // Рендер через WorldRenderEvents
    }
}
