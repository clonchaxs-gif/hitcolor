package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.MaceItem;
import net.minecraft.item.SwordItem;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AimAssist extends Module {
    public float aimSpeed = 0.35f;
    public float range = 12.0f;
    public float fov = 60.0f;
    public boolean targetPlayers = true;
    public boolean targetHostile = true;
    public boolean targetPassive = false;
    public boolean aimAtHead = true;
    public boolean predictMovement = true;
    public boolean onlyWithWeapon = true;

    private LivingEntity currentTarget;

    public AimAssist() {
        super("AimAssist", "Smooth aim assistance");
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        if (client.currentScreen != null) return;

        if (onlyWithWeapon && !isHoldingWeapon(client.player)) {
            currentTarget = null;
            return;
        }

        currentTarget = findTarget(client);
        if (currentTarget == null) return;

        applyAim(client, currentTarget);
    }

    private boolean isHoldingWeapon(PlayerEntity player) {
        var stack = player.getMainHandStack();
        return stack.getItem() instanceof SwordItem
                || stack.getItem() instanceof AxeItem
                || stack.getItem() instanceof MaceItem;
    }

    private LivingEntity findTarget(MinecraftClient client) {
        Vec3d eyePos = client.player.getEyePos();
        Vec3d lookVec = client.player.getRotationVec(1.0f);
        LivingEntity best = null;
        double bestScore = Double.MAX_VALUE;

        for (Entity e : client.world.getEntities()) {
            if (!(e instanceof LivingEntity living)) continue;
            if (living == client.player) continue;
            if (!living.isAlive()) continue;
            if (living.isInvisible()) continue;

            if (living instanceof PlayerEntity) {
                if (!targetPlayers) continue;
            } else if (living instanceof HostileEntity) {
                if (!targetHostile) continue;
            } else if (living instanceof PassiveEntity) {
                if (!targetPassive) continue;
            } else {
                continue;
            }

            Vec3d targetPos = living.getPos().add(0, living.getHeight() * (aimAtHead ? 0.85 : 0.5), 0);
            double dist = eyePos.distanceTo(targetPos);
            if (dist > range) continue;

            Vec3d toTarget = targetPos.subtract(eyePos).normalize();
            double dot = lookVec.dotProduct(toTarget);
            double angle = Math.toDegrees(Math.acos(MathHelper.clamp(dot, -1.0, 1.0)));
            if (angle > fov / 2.0) continue;

            if (!client.player.canSee(living)) continue;

            double score = angle * 0.6 + dist * 0.4;
            if (score < bestScore) {
                bestScore = score;
                best = living;
            }
        }
        return best;
    }

    private void applyAim(MinecraftClient client, LivingEntity target) {
        Vec3d eyePos = client.player.getEyePos();
        Vec3d targetPos = target.getPos().add(0, target.getHeight() * (aimAtHead ? 0.85 : 0.5), 0);

        if (predictMovement) {
            targetPos = targetPos.add(target.getVelocity().multiply(2.5));
        }

        Vec3d diff = targetPos.subtract(eyePos);
        float targetYaw = (float) (Math.toDegrees(Math.atan2(-diff.x, diff.z)));
        float targetPitch = (float) Math.toDegrees(Math.atan2(-diff.y, Math.sqrt(diff.x * diff.x + diff.z * diff.z)));

        float currentYaw = client.player.getYaw();
        float currentPitch = client.player.getPitch();

        float yawDelta = MathHelper.wrapDegrees(targetYaw - currentYaw);
        float pitchDelta = targetPitch - currentPitch;

        float speed = aimSpeed * 0.5f;
        float newYaw = currentYaw + yawDelta * speed;
        float newPitch = currentPitch + pitchDelta * speed;

        newPitch = MathHelper.clamp(newPitch, -90.0f, 90.0f);

        client.player.setYaw(newYaw);
        client.player.setPitch(newPitch);
    }
}
