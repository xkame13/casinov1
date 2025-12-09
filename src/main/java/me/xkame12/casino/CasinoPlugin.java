package me.xkame12.casino;

import me.xkame12.casino.commands.CasinoCommandExecutor;
import me.xkame12.casino.config.ConfigManager;
import me.xkame12.casino.config.Messages;
import me.xkame12.casino.currency.EconomyManager;
import me.xkame12.casino.game.GameManager;
import me.xkame12.casino.gui.GUIManager;
import me.xkame12.casino.listeners.InventoryClickListener;
import me.xkame12.casino.listeners.PlayerJoinListener;
import me.xkame12.casino.listeners.PlayerQuitListener;
import me.xkame12.casino.scoreboard.CasinoScoreboard;
import me.xkame12.casino.stats.StatsManager;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class CasinoPlugin extends JavaPlugin {

    private static CasinoPlugin instance;

    private EconomyManager economyManager;
    private ConfigManager configManager;
    private Messages messages;
    private GameManager gameManager;
    private GUIManager guiManager;
    private CasinoScoreboard casinoScoreboard;
    private StatsManager statsManager;

    @Override
    public void onEnable() {
        instance = this;

        if (!setupEconomy()) {
            getLogger().severe(" Brak Vault lub systemu ekonomii!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        saveDefaultConfig();

        //  MENEDŻERY
        this.configManager = new ConfigManager(this);
        this.messages = new Messages(this);
        this.economyManager = new EconomyManager(this);
        this.guiManager = new GUIManager();
        this.gameManager = new GameManager(this);
        this.casinoScoreboard = new CasinoScoreboard(this);
        this.statsManager = new StatsManager(this);

        //  REJESTRACJA GIER
        gameManager.registerDefaultGames();

        //  KOMENDA
        getCommand("casino").setExecutor(new CasinoCommandExecutor(this));

        //  LISTENERY
        Bukkit.getPluginManager().registerEvents(new InventoryClickListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        Bukkit.getPluginManager().registerEvents(new PlayerQuitListener(this), this);

        getLogger().info(" CasinoPlugin uruchomiony poprawnie!");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;

        RegisteredServiceProvider<Economy> rsp =
                getServer().getServicesManager().getRegistration(Economy.class);

        if (rsp == null) return false;

        EconomyManager.setEconomy(rsp.getProvider());
        return true;
    }

    // =========================
    //  GETTERY
    // =========================
    public static CasinoPlugin getInstance() { return instance; }

    public EconomyManager getEconomyManager() { return economyManager; }

    public ConfigManager getConfigManager() { return configManager; }

    public Messages getMessages() { return messages; }

    public GameManager getGameManager() { return gameManager; }

    public GUIManager getGuiManager() { return guiManager; }

    public CasinoScoreboard getCasinoScoreboard() { return casinoScoreboard; }

    public StatsManager getStatsManager() { return statsManager; }
}
