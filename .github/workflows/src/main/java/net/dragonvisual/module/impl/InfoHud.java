package net.dragonvisual.module.impl;

import net.dragonvisual.module.Category;
import net.dragonvisual.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** FPS and block coordinates. */
public final class InfoHud extends Module {
    public InfoHud() {
        super("Info", Category.HUD, true);
    }

    @Override
    public void onHud(MinecraftClient client, DrawContext context) {
        String fps = "FPS: " + client.getCurrentFps();
        String pos = "XYZ: " + client.player.getBlockX() + " "
                + client.player.getBlockY() + " " + client.player.getBlockZ();
        context.drawTextWithShadow(client.textRenderer, fps, 4, 22, 0xFFFFFFFF);
        context.drawTextWithShadow(client.textRenderer, pos, 4, 32, 0xFFFFFFFF);
    }
}
