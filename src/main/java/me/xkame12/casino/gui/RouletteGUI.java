package me.xkame12.casino.gui;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.util.ItemBuilder;
import me.xkame12.casino.util.SoundUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class RouletteGUI {

    public static final String TITLE = "§c§lRuletka";
    private final CasinoPlugin plugin;
    private final Random random = new Random();

    // zabezpieczenie przed spamem
    private final Set<Player> spinning = new HashSet<>();

    public RouletteGUI(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    // =========================
    //  OTWARCIE RULETKI
    // =========================
    public void open(Player player) {
        Inventory inv = Bukkit.createInventory(player, 27, TITLE);

        inv.setItem(11, new ItemBuilder(Material.RED_WOOL)
                .name("§cPostaw NA CZERWONE")
                .lore("§72x wygrana")
                .build());

        inv.setItem(13, new ItemBuilder(Material.GREEN_WOOL)
                .name("§aPostaw NA ZIELONE (0)")
                .lore("§714x wygrana")
                .build());

        inv.setItem(15, new ItemBuilder(Material.BLACK_WOOL)
                .name("§8Postaw NA CZARNE")
                .lore("§72x wygrana")
                .build());

        player.openInventory(inv);
    }

    // =========================
    //  ANIMOWANE KRĘCENIE RULETKI
    // =========================
    public void spin(Player player, int slot) {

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

                int fakeNumber = random.nextInt(37);

                Material mat = fakeNumber == 0
                        ? Material.GREEN_STAINED_GLASS_PANE
                        : fakeNumber % 2 == 0
                        ? Material.RED_STAINED_GLASS_PANE
                        : Material.BLACK_STAINED_GLASS_PANE;

                inv.setItem(13, new ItemBuilder(mat)
                        .name("§f" + fakeNumber)
                        .build());

                SoundUtil.playClick(player);

                ticks++;

                if (ticks >= 30) { // ~3 sekundy
                    cancel();
                    finish(player, slot);
                }
            }

        }.runTaskTimer(plugin, 0L, 2L);
    }

    // =========================
    //  ZAKOŃCZENIE ANIMACJI I WYNIK
    // =========================
    private void finish(Player player, int slot) {

        int number = random.nextInt(37); // 0–36

        boolean win = false;
        double multiplier = 0;

        if (number == 0 && slot == 13) {
            win = true;
            multiplier = 14;
        }

        if (number != 0) {
            boolean red = number % 2 == 0;

            if (red && slot == 11) {
                win = true;
                multiplier = 2;
            }

            if (!red && slot == 15) {
                win = true;
                multiplier = 2;
            }
        }

        double bet = plugin.getGuiManager().getBet(player.getUniqueId());

        if (win) {
            double winAmount = bet * multiplier;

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
