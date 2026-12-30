package net.dragonvisual.module.impl;

import net.dragonvisual.module.Category;
import net.dragonvisual.module.Module;
import net.minecraft.client.MinecraftClient;

/** Holds the vanilla sprint key down while enabled. */
public final class ToggleSprint extends Module {
    public ToggleSprint() {
        super("Toggle Sprint", Category.PLAYER, false);
    }

    @Override
    public void onTick(MinecraftClient client) {
        client.options.sprintKey.setPressed(true);
    }

    @Override
    protected void onDisable(MinecraftClient client) {
        client.options.sprintKey.setPressed(false);
    }
}
