package net.dragonvisual.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Base class. Override only the hooks a module needs. */
public abstract class Module {
    private final String name;
    private final Category category;
    private boolean enabled;

    protected Module(String name, Category category, boolean enabledByDefault) {
        this.name = name;
        this.category = category;
        this.enabled = enabledByDefault;
    }

    public final String name() {
        return name;
    }

    public final Category category() {
        return category;
    }

    public final boolean enabled() {
        return enabled;
    }

    public final void setEnabled(boolean value) {
        if (enabled == value) {
            return;
        }
        enabled = value;
        if (!value) {
            onDisable(MinecraftClient.getInstance());
        }
    }

    public void onTick(MinecraftClient client) {
    }

    public void onHud(MinecraftClient client, DrawContext context) {
    }

    protected void onDisable(MinecraftClient client) {
    }
}
