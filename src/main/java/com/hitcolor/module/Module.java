package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;

public abstract class Module {
    public final String name;
    public final String description;
    public boolean enabled;

    public Module(String name, String description) {
        this.name = name;
        this.description = description;
        this.enabled = false;
    }

    public void toggle() {
        enabled = !enabled;
        onToggle();
    }

    public void onToggle() {}

    public abstract void onTick(MinecraftClient client);
}
