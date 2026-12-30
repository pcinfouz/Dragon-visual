package net.dragonvisual;

import net.dragonvisual.config.Config;
import net.dragonvisual.gui.ClickGuiScreen;
import net.dragonvisual.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

/** Entry point: modules -> config -> keybind -> tick and HUD hooks. */
public final class DragonVisual implements ClientModInitializer {
    public static final String ID = "dragonvisual";
    public static final ModuleManager MODULES = new ModuleManager();

    @Override
    public void onInitializeClient() {
        Config.load(MODULES);

        KeyBinding openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.dragonvisual.clickgui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.create(Identifier.of(ID, "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }
            if (client.player != null) {
                MODULES.tick(client);
            }
        });

        HudElementRegistry.addLast(Identifier.of(ID, "hud"),
                (context, tickCounter) -> MODULES.renderHud(context));
    }
}
