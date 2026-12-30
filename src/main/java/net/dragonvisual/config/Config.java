package net.dragonvisual.config;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.dragonvisual.module.Module;
import net.dragonvisual.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Stores module on/off state in config/dragonvisual.json. */
public final class Config {
    private static final Logger LOG = LoggerFactory.getLogger("Dragon Visual");

    private Config() {
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("dragonvisual.json");
    }

    public static void load(ModuleManager manager) {
        if (!Files.exists(file())) {
            return;
        }
        try {
            String text = Files.readString(file(), StandardCharsets.UTF_8);
            JsonObject json = JsonParser.parseString(text).getAsJsonObject();
            for (Module module : manager.all()) {
                if (json.has(module.name())) {
                    module.setEnabled(json.get(module.name()).getAsBoolean());
                }
            }
        } catch (IOException | RuntimeException e) {
            LOG.warn("Could not read config, using defaults", e);
        }
    }

    public static void save(ModuleManager manager) {
        JsonObject json = new JsonObject();
        for (Module module : manager.all()) {
            json.addProperty(module.name(), module.enabled());
        }
        try {
            Files.writeString(file(), new GsonBuilder().setPrettyPrinting().create().toJson(json),
                    StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOG.warn("Could not save config", e);
        }
    }
}
