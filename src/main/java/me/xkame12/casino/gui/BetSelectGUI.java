package me.xkame12.casino.gui;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class BetSelectGUI {

    public static final String TITLE = "§a§lWybierz stawkę";

    public void open(Player player) {
        Inventory inv = Bukkit.createInventory(player, 27, TITLE);

        inv.setItem(11, new ItemBuilder(Material.EMERALD)
                .name("§a10$")
                .lore("§7Mała stawka")
                .build());

        inv.setItem(13, new ItemBuilder(Material.EMERALD)
                .name("§e50$")
                .lore("§7Średnia stawka")
                .build());

        inv.setItem(15, new ItemBuilder(Material.EMERALD)
                .name("§c100$")
                .lore("§7Wysoka stawka")
                .build());

        player.openInventory(inv);
    }

    /**
     *  ZABIERA PIENIĄDZE OD RAZU
     *  DODAJE DO BANKU KASYNA
     *  ZAPISUJE STAWKĘ DO GUIManagera
     */
    public double handleBet(Player player, int slot, CasinoPlugin plugin) {

        double bet;

        switch (slot) {
            case 11 -> bet = 10;
            case 13 -> bet = 50;
            case 15 -> bet = 100;
            default -> {
                return 0;
            }
        }

        if (!plugin.getEconomyManager().has(player, bet)) {
            player.sendMessage(plugin.getMessages().noMoney());
            return 0;
        }

        //  ZABIERAMY PIENIĄDZE OD RAZU
        plugin.getEconomyManager().take(player, bet);

        //  DODAJEMY DO BANKU KASYNA
        plugin.getCasinoScoreboard().addBank(bet);

        //  ZAPISUJEMY STAWKĘ
        plugin.getGuiManager().setBet(player.getUniqueId(), bet);

        plugin.getCasinoScoreboard().update(player);

        return bet;
    }
}
