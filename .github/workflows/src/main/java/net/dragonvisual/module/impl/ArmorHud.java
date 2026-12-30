package net.dragonvisual.module.impl;

import net.dragonvisual.module.Category;
import net.dragonvisual.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

/** Worn armor with durability bars, right of the hotbar. */
public final class ArmorHud extends Module {
    private static final EquipmentSlot[] SLOTS = {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    public ArmorHud() {
        super("Armor", Category.HUD, true);
    }

    @Override
    public void onHud(MinecraftClient client, DrawContext context) {
        int x = context.getScaledWindowWidth() / 2 + 100;
        int y = context.getScaledWindowHeight() - 20;
        for (EquipmentSlot slot : SLOTS) {
            ItemStack stack = client.player.getEquippedStack(slot);
            if (stack.isEmpty()) {
                continue;
            }
            context.drawItem(stack, x, y);
            context.drawStackOverlay(client.textRenderer, stack, x, y);
            x += 18;
        }
    }
}
