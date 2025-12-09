package me.xkame12.casino.stats;

import me.xkame12.casino.CasinoPlugin;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class StatsManager {

    private final CasinoPlugin plugin;

    private final File file;
    private final YamlConfiguration config;

    public StatsManager(CasinoPlugin plugin) {
        this.plugin = plugin;

        this.file = new File(plugin.getDataFolder(), "stats.yml");
        this.config = YamlConfiguration.loadConfiguration(file);

        save(); //  tworzy plik jeśli nie istnieje
    }

    // =========================
    //  WYGRANE
    // =========================
    public void addWin(UUID uuid) {
        String path = uuid + ".wins";
        config.set(path, getWins(uuid) + 1);
        save();
    }

    public int getWins(UUID uuid) {
        return config.getInt(uuid + ".wins", 0);
    }

    // =========================
    //  PRZEGRANE
    // =========================
    public void addLose(UUID uuid) {
        String path = uuid + ".loses";
        config.set(path, getLoses(uuid) + 1);
        save();
    }

    public int getLoses(UUID uuid) {
        return config.getInt(uuid + ".loses", 0);
    }

    // =========================
    //  ROZEGRANE GRY
    // =========================
    public void addGame(UUID uuid) {
        String path = uuid + ".games";
        config.set(path, getGames(uuid) + 1);
        save();
    }

    public int getGames(UUID uuid) {
        return config.getInt(uuid + ".games", 0);
    }

    // =========================
    //  ZAPIS DO PLIKU
    // =========================
    private void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
