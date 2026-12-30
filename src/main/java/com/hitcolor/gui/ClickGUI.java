package com.hitcolor.gui;

import com.hitcolor.HitColorMod;
import com.hitcolor.module.Module;
import com.hitcolor.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGUI extends Screen {
    public ClickGUI() {
        super(Text.literal("HitColor"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int x = 20;
        int y = 20;

        context.drawText(this.textRenderer, "§cHitColor §7— ClickGUI", x, y, 0xFFFFFF, true);
        y += 20;

        for (Module m : ModuleManager.modules) {
            String color = m.enabled ? "§a" : "§c";
            context.drawText(this.textRenderer,
                    color + m.name + " §7— " + m.description,
                    x, y, 0xFFFFFF, false);
            y += 14;
        }

        y += 10;
        context.drawText(this.textRenderer,
                "§7Visuals: " + (HitColorMod.hideVisuals ? "§cHIDDEN" : "§aVISIBLE"),
                x, y, 0xFFFFFF, false);
        y += 14;
        context.drawText(this.textRenderer,
                "§7Panic: §fEND §7| GUI: §fRIGHT SHIFT",
                x, y, 0xFFFFFF, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        for (Module m : ModuleManager.modules) {
            if (keyCode == 32 + ModuleManager.modules.indexOf(m)) {
                m.toggle();
                return true;
            }
        }
        if (keyCode == 264) {
            HitColorMod.hideVisuals = !HitColorMod.hideVisuals;
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
