package me.xkame12.casino.config;

import me.xkame12.casino.CasinoPlugin;

public class ConfigManager {

    private final CasinoPlugin plugin;

    public ConfigManager(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    // =========================
    //  SLOTY
    // =========================
    public double getSlotMin() {
        return plugin.getConfig().getDouble("slot.min", 10);
    }

    public double getSlotMax() {
        return plugin.getConfig().getDouble("slot.max", 1000);
    }

    // ========================
    //  BLACKJACK
    // =========================
    public double getBlackjackMin() {
        return plugin.getConfig().getDouble("blackjack.min", 50);
    }

    public double getBlackjackMax() {
        return plugin.getConfig().getDouble("blackjack.max", 5000);
    }

    // =========================
    //  RULETKA
    // =========================
    public double getRouletteMin() {
        return plugin.getConfig().getDouble("roulette.min", 20);
    }

    public double getRouletteMax() {
        return plugin.getConfig().getDouble("roulette.max", 3000);
    }

    // =========================
    //  BANK KASYNA
    // =========================
    public double getCasinoStartBank() {
        return plugin.getConfig().getDouble("casino.start-bank", 1_000_000);
    }
}
