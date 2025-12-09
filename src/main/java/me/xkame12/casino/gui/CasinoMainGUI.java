package me.xkame12.casino.gui;

import me.xkame12.casino.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class CasinoMainGUI {

    public static final String TITLE = "§6§lKasyno";

    public void open(Player player) {
        Inventory inv = Bukkit.createInventory(player, 27, TITLE);

        // SLOTY
        inv.setItem(11, new ItemBuilder(Material.GOLD_INGOT)
                .name("§eSloty")
                .lore("§7Kliknij aby zagrać w sloty")
                .build());

        // RULETKA
        inv.setItem(13, new ItemBuilder(Material.RED_WOOL)
                .name("§cRuletka")
                .lore("§7Kliknij aby zagrać w ruletkę")
                .build());

        // BLACKJACK
        inv.setItem(15, new ItemBuilder(Material.PAPER)
                .name("§aBlackjack")
                .lore("§7Kliknij aby zagrać w blackjacka")
                .build());

        player.openInventory(inv);
    }
}
