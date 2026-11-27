package dev.skychanger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SkyConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("skychanger.json");
    private static SkyConfig instance;

    public boolean skyEnabled = true;
    public String selected = SkyPreset.SUNSET.name();

    public static SkyConfig get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    public SkyPreset preset() {
        try {
            return SkyPreset.valueOf(selected);
        } catch (IllegalArgumentException e) {
            return SkyPreset.SUNSET;
        }
    }

    private static SkyConfig load() {
        try {
            if (Files.exists(FILE)) {
                SkyConfig cfg = GSON.fromJson(Files.readString(FILE), SkyConfig.class);
                if (cfg != null) return cfg;
            }
        } catch (Exception e) {
            SkyChangerClient.LOGGER.warn("Nie udalo sie wczytac configu", e);
        }
        return new SkyConfig();
    }

    public void save() {
        try {
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException e) {
            SkyChangerClient.LOGGER.warn("Nie udalo sie zapisac configu", e);
        }
    }
}
