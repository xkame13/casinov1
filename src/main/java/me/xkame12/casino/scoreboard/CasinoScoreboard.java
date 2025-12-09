package me.xkame12.casino.scoreboard;

import me.xkame12.casino.CasinoPlugin;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CasinoScoreboard {

    private final CasinoPlugin plugin;

    private final Map<UUID, Scoreboard> boards = new HashMap<>();
    private final Map<UUID, Integer> playerCards = new HashMap<>();
    private final Map<UUID, Integer> dealerCards = new HashMap<>();

    private double casinoBank;

    private final File bankFile;
    private final YamlConfiguration bankConfig;

    public CasinoScoreboard(CasinoPlugin plugin) {
        this.plugin = plugin;

        this.bankFile = new File(plugin.getDataFolder(), "bank.yml");
        this.bankConfig = YamlConfiguration.loadConfiguration(bankFile);

        loadBank();
    }

    // =========================
    //
    // =========================
    private void loadBank() {
        if (!bankFile.exists()) {
            casinoBank = plugin.getConfigManager().getCasinoStartBank();
            saveBank();
            return;
        }

        casinoBank = bankConfig.getDouble(
                "casino-bank",
                plugin.getConfigManager().getCasinoStartBank()
        );
    }

    private void saveBank() {
        bankConfig.set("casino-bank", casinoBank);
        try {
            bankConfig.save(bankFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    //
    // =========================
    public void show(Player player) {
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        if (manager == null) return;

        Scoreboard board = manager.getNewScoreboard();
        Objective obj = board.registerNewObjective("casino", Criteria.DUMMY, "§6§lCASINO");
        obj.setDisplaySlot(DisplaySlot.SIDEBAR);

        boards.put(player.getUniqueId(), board);
        player.setScoreboard(board);

        update(player);
    }

    //
    //  CZYŚCIMY TYLKO DANE BLACKJACKA
    public void clearBlackjack(Player player) {
        playerCards.remove(player.getUniqueId());
        dealerCards.remove(player.getUniqueId());
        update(player);
    }

    // =========================
    //  AKTUALIZACJA Z WARUNKIEM BLACKJACKA
    // =========================
    public void update(Player player) {
        Scoreboard board = boards.get(player.getUniqueId());
        if (board == null) return;

        for (String entry : board.getEntries()) {
            board.resetScores(entry);
        }

        Objective obj = board.getObjective("casino");
        if (obj == null) return;

        double balance = plugin.getEconomyManager().get(player);
        double bet = plugin.getGuiManager().getBet(player.getUniqueId());

        boolean blackjack = playerCards.containsKey(player.getUniqueId());

        int line = 10;

        obj.getScore(" ").setScore(line--);

        //  TYLKO W BLACKJACKU
        if (blackjack) {
            int pCards = playerCards.getOrDefault(player.getUniqueId(), 0);
            int dCards = dealerCards.getOrDefault(player.getUniqueId(), 0);

            obj.getScore("§eTwoje karty: §f" + pCards).setScore(line--);
            obj.getScore("§cKrupier: §f" + dCards).setScore(line--);
            obj.getScore("  ").setScore(line--);
        }

        obj.getScore("§aSaldo:").setScore(line--);
        obj.getScore("§f" + balance + "$").setScore(line--);

        obj.getScore("   ").setScore(line--);
        obj.getScore("§6Stawka: §f" + bet + "$").setScore(line--);

        obj.getScore("    ").setScore(line--);
        obj.getScore("§dBank kasyna:").setScore(line--);
        obj.getScore("§f" + casinoBank + "$").setScore(line--);
    }

    // =========================
    //  KARTY BLACKJACK
    // =========================
    public void setPlayerCards(Player player, int cards) {
        playerCards.put(player.getUniqueId(), cards);
        update(player);
    }

    public void setDealerCards(Player player, int cards) {
        dealerCards.put(player.getUniqueId(), cards);
        update(player);
    }

    // =========================
    //  BANK
    // =========================
    public void addBank(double amount) {
        casinoBank += amount;
        saveBank();
    }

    public void removeBank(double amount) {
        casinoBank -= amount;
        if (casinoBank < 0) casinoBank = 0;
        saveBank();
    }

    public double getCasinoBank() {
        return casinoBank;
    }
}
