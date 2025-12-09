package me.xkame12.casino.gui;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.game.slot.SlotSymbol;
import me.xkame12.casino.util.ItemBuilder;
import me.xkame12.casino.util.SoundUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashSet;
import java.util.Set;

public class SlotMachineGUI {

    public static final String TITLE = "§6§lSloty";
    private final CasinoPlugin plugin;

    // zabezpieczenie przed spamem
    private final Set<Player> spinning = new HashSet<>();

    public SlotMachineGUI(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    // =========================
    //  OTWARCIE SLOTÓW
    // =========================
    public void open(Player player) {
        Inventory inv = Bukkit.createInventory(player, 27, TITLE);

        inv.setItem(13, new ItemBuilder(Material.LEVER)
                .name("§aZAKRĘĆ")
                .lore("§7Kliknij aby rozpocząć")
                .build());

        player.openInventory(inv);
    }

    // =========================
    //  ANIMOWANE LOSOWANIE
    // =========================
    public void spin(Player player) {

        if (spinning.contains(player)) return;
        spinning.add(player);

        double bet = plugin.getGuiManager().getBet(player.getUniqueId());
        if (bet <= 0) {
            spinning.remove(player);
            return;
        }

        Inventory inv = player.getOpenInventory().getTopInventory();

        new BukkitRunnable() {

            int ticks = 0;

            @Override
            public void run() {

                if (!player.isOnline() || !player.getOpenInventory().getTitle().equals(TITLE)) {
                    spinning.remove(player);
                    cancel();
                    return;
                }

                // losowanie animacyjne
                SlotSymbol s1 = SlotSymbol.random();
                SlotSymbol s2 = SlotSymbol.random();
                SlotSymbol s3 = SlotSymbol.random();

                inv.setItem(11, new ItemBuilder(s1.getMaterial()).name(s1.getDisplay()).build());
                inv.setItem(13, new ItemBuilder(Material.LEVER).name("§aKręcenie...").build());
                inv.setItem(15, new ItemBuilder(s3.getMaterial()).name(s3.getDisplay()).build());

                SoundUtil.playClick(player);

                ticks++;

                if (ticks >= 25) { // ~2.5 sekundy
                    cancel();
                    finish(player, inv);
                }
            }

        }.runTaskTimer(plugin, 0L, 2L);
    }

    // =========================
    //  ZAKOŃCZENIE ANIMACJI I WYNIK
    // =========================
    private void finish(Player player, Inventory inv) {

        SlotSymbol f1 = SlotSymbol.random();
        SlotSymbol f2 = SlotSymbol.random();
        SlotSymbol f3 = SlotSymbol.random();

        inv.setItem(11, new ItemBuilder(f1.getMaterial()).name(f1.getDisplay()).build());
        inv.setItem(13, new ItemBuilder(f2.getMaterial()).name(f2.getDisplay()).build());
        inv.setItem(15, new ItemBuilder(f3.getMaterial()).name(f3.getDisplay()).build());

        double bet = plugin.getGuiManager().getBet(player.getUniqueId());

        boolean win = (f1 == f2 && f2 == f3);

        if (win) {
            double winAmount = bet * f1.getMultiplier();

            plugin.getEconomyManager().give(player, winAmount);
            plugin.getCasinoScoreboard().removeBank(winAmount);

            SoundUtil.playWin(player);
            player.sendMessage(plugin.getMessages().win(winAmount));
        } else {
            SoundUtil.playLose(player);
            player.sendMessage(plugin.getMessages().lose());
        }

        spinning.remove(player);

        // czyścimy stawkę i odświeżamy scoreboard
        plugin.getGuiManager().clear(player.getUniqueId());
        plugin.getCasinoScoreboard().update(player);

        player.closeInventory();
    }
}
