package net.dragonvisual.module.impl;

import net.dragonvisual.module.Category;
import net.dragonvisual.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class Watermark extends Module {
    public Watermark() {
        super("Watermark", Category.HUD, true);
    }

    @Override
    public void onHud(MinecraftClient client, DrawContext context) {
        String text = "Dragon Visual";
        int width = client.textRenderer.getWidth(text);
        context.fill(4, 4, 12 + width, 18, 0x90101018);
        context.fill(4, 4, 6, 18, 0xFFE0453A);
        context.drawTextWithShadow(client.textRenderer, text, 9, 7, 0xFFFFFFFF);
    }
}
