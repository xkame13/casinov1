package me.xkame12.casino.currency;

import me.xkame12.casino.CasinoPlugin;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.entity.Player;

public class EconomyManager {

    private static Economy economy;
    private final CasinoPlugin plugin;

    public EconomyManager(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    public static void setEconomy(Economy eco) {
        economy = eco;
    }

    public boolean has(Player p, double a) { return economy.has(p, a); }
    public void take(Player p, double a) { economy.withdrawPlayer(p, a); }
    public void give(Player p, double a) { economy.depositPlayer(p, a); }
    public double get(Player p) { return economy.getBalance(p); }
}
