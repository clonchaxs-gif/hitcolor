package com.hitcolor.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class AutoTotem extends Module {
    public int delayTicks = 2;
    private int cooldown = 0;

    public AutoTotem() {
        super("AutoTotem", "Auto equip totem");
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (client.player == null) return;
        if (cooldown > 0) {
            cooldown--;
            return;
        }

        ItemStack offhand = client.player.getOffHandStack();
        if (offhand.isOf(Items.TOTEM_OF_UNDYING)) return;

        for (int i = 0; i < 9; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            if (stack.isOf(Items.TOTEM_OF_UNDYING)) {
                client.player.getInventory().selectedSlot = i;
                cooldown = delayTicks;
                return;
            }
        }
    }
}
