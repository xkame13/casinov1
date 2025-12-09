package me.xkame12.casino.config;

import me.xkame12.casino.CasinoPlugin;
import org.bukkit.configuration.file.FileConfiguration;

public class GameConfig {

    private final CasinoPlugin plugin;
    private final FileConfiguration config;

    public GameConfig(CasinoPlugin plugin) {
        this.plugin = plugin;
        this.config = plugin.getConfig();
    }

    // =========================
    //  SLOTY
    // =========================
    public double getSlotMinBet() {
        return config.getDouble("slot.min", 10);
    }

    public double getSlotMaxBet() {
        return config.getDouble("slot.max", 1000);
    }

    public double getSlotMultiplier() {
        return config.getDouble("slot.multiplier", 2.0);
    }

    // =========================
    //  BLACKJACK
    // =========================
    public double getBlackjackMinBet() {
        return config.getDouble("blackjack.min", 50);
    }

    public double getBlackjackMaxBet() {
        return config.getDouble("blackjack.max", 5000);
    }

    public double getBlackjackPayoutMultiplier() {
        return config.getDouble("blackjack.multiplier", 2.0);
    }

    // =========================
    //  RULETKA
    // =========================
    public double getRouletteMinBet() {
        return config.getDouble("roulette.min", 20);
    }

    public double getRouletteMaxBet() {
        return config.getDouble("roulette.max", 3000);
    }

    public double getRouletteWinMultiplier() {
        return config.getDouble("roulette.multiplier", 2.0);
    }

    // =========================
    //  BANK KASYNA
    // =========================
    public double getCasinoStartBank() {
        return config.getDouble("casino.start-bank", 1_000_000);
    }

    // =========================
    //  RELOAD CONFIGA
    // =========================
    public void reload() {
        plugin.reloadConfig();
    }
}
