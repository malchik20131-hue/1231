package ru.example.pulsemod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Простые JSON-настройки мода (config/pulsemod.json). */
public class PulseConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    public static PulseConfig INSTANCE = load();

    /** Показывать кольцо здоровья. */
    public boolean healthRing = true;
    /** Показывать виджет FPS/координат. */
    public boolean infoHud = true;
    /** Показывать «ударные» вспышки при получении урона игроком. */
    public boolean damageFlash = true;
    /** Смещение кольца по вертикали (пиксели, gui-scale). */
    public int ringOffsetY = 28;
    /** Радиус кольца в покое. */
    public int ringRadius = 10;

    public static PulseConfig load() {
        Path file = file();
        try {
            if (Files.exists(file)) {
                PulseConfig cfg = GSON.fromJson(Files.readString(file), PulseConfig.class);
                if (cfg != null) return cfg;
            }
        } catch (Exception ignored) {}
        return new PulseConfig();
    }

    public void save() {
        try {
            Path file = file();
            Files.createDirectories(file.getParent());
            Files.writeString(file, GSON.toJson(this));
        } catch (IOException e) {
            System.err.println("[pulsemod] Не удалось сохранить конфиг: " + e.getMessage());
        }
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("pulsemod.json");
    }
}
