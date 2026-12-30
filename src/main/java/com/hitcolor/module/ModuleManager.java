package com.hitcolor.module;

import com.hitcolor.HitColorMod;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();
    public static AimAssist aimAssist;
    public static TriggerBot triggerBot;
    public static Reach reach;
    public static Velocity velocity;
    public static AutoTotem autoTotem;
    public static Fullbright fullbright;
    public static Nametags nametags;
    public static Trajectories trajectories;
    public static Hud hud;

    public static void init() {
        aimAssist = new AimAssist();
        triggerBot = new TriggerBot();
        reach = new Reach();
        velocity = new Velocity();
        autoTotem = new AutoTotem();
        fullbright = new Fullbright();
        nametags = new Nametags();
        trajectories = new Trajectories();
        hud = new Hud();

        modules.add(aimAssist);
        modules.add(triggerBot);
        modules.add(reach);
        modules.add(velocity);
        modules.add(autoTotem);
        modules.add(fullbright);
        modules.add(nametags);
        modules.add(trajectories);
        modules.add(hud);
    }

    public static void onTick(MinecraftClient client) {
        for (Module m : modules) {
            if (m.enabled) {
                m.onTick(client);
            }
        }
    }

    public static void panic(MinecraftClient client) {
        for (Module m : modules) {
            m.enabled = false;
            m.onToggle();
        }
        HitColorMod.hideVisuals = true;
        if (client.currentScreen != null) {
            client.setScreen(null);
        }
    }
}
