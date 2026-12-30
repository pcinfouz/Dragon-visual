package net.dragonvisual.module;

import java.util.List;
import net.dragonvisual.module.impl.ArmorHud;
import net.dragonvisual.module.impl.InfoHud;
import net.dragonvisual.module.impl.ToggleSprint;
import net.dragonvisual.module.impl.Watermark;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Register new modules in the list below; GUI and config pick them up. */
public final class ModuleManager {
    private final List<Module> modules = List.of(
            new Watermark(),
            new InfoHud(),
            new ArmorHud(),
            new ToggleSprint());

    public List<Module> all() {
        return modules;
    }

    public void tick(MinecraftClient client) {
        for (Module module : modules) {
            if (module.enabled()) {
                module.onTick(client);
            }
        }
    }

    public void renderHud(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) {
            return;
        }
        for (Module module : modules) {
            if (module.enabled()) {
                module.onHud(client, context);
            }
        }
    }
}
