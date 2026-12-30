package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class TriggerBot extends Module {
    public int delayTicks = 2;
    private int cooldown = 0;

    public TriggerBot() {
        super("TriggerBot", "Auto attack when crosshair on target");
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        if (client.currentScreen != null) return;

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        HitResult hit = client.crosshairTarget;
        if (hit instanceof EntityHitResult ehr) {
            Entity e = ehr.getEntity();
            if (e instanceof LivingEntity living && living.isAlive() && living != client.player) {
                client.options.attackKey.setPressed(true);
                cooldown = delayTicks;
            }
        }
    }
}
