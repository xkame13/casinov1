package me.xkame12.casino.gui;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.util.SoundUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

public class BlackjackGUI {

    public static final String TITLE = "§8§lBlackjack";

    private final CasinoPlugin plugin;
    private final Random random = new Random();

    private final Map<UUID, Integer> playerScore = new HashMap<>();
    private final Map<UUID, Integer> dealerScore = new HashMap<>();

    //  zabezpieczenie przed spamem
    private final Set<UUID> playing = new HashSet<>();

    public BlackjackGUI(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    // =========================
    //  START GRY Z ANIMACJĄ
    // =========================
    public void open(Player player) {

        if (playing.contains(player.getUniqueId())) return;
        playing.add(player.getUniqueId());

        Inventory inv = Bukkit.createInventory(player, 27, TITLE);

        inv.setItem(11, new org.bukkit.inventory.ItemStack(Material.GREEN_WOOL)); // HIT
        inv.setItem(15, new org.bukkit.inventory.ItemStack(Material.RED_WOOL));   // STAND

        player.openInventory(inv);

        new BukkitRunnable() {

            int step = 0;
            int pScore = 0;
            int dScore = 0;

            @Override
            public void run() {

                if (!player.isOnline()) {
                    playing.remove(player.getUniqueId());
                    cancel();
                    return;
                }

                SoundUtil.playClick(player);

                if (step == 0 || step == 2) { // karta dla gracza
                    pScore += drawCard();
                    plugin.getCasinoScoreboard().setPlayerCards(player, pScore);
                }

                if (step == 1 || step == 3) { // karta dla krupiera
                    dScore += drawCard();
                    plugin.getCasinoScoreboard().setDealerCards(player, dScore);
                }

                step++;

                if (step >= 4) {
                    playerScore.put(player.getUniqueId(), pScore);
                    dealerScore.put(player.getUniqueId(), dScore);
                    cancel();
                }
            }

        }.runTaskTimer(plugin, 0L, 10L);
    }

    // =========================
    //  HIT
    // =========================
    public void hit(Player player) {

        if (!playing.contains(player.getUniqueId())) return;

        int current = playerScore.getOrDefault(player.getUniqueId(), 0);
        int newScore = current + drawCard();

        playerScore.put(player.getUniqueId(), newScore);
        plugin.getCasinoScoreboard().setPlayerCards(player, newScore);
        SoundUtil.playClick(player);

        if (newScore > 21) {
            lose(player);
        }
    }

    // =========================
    //  STAND
    // =========================
    public void stand(Player player) {

        if (!playing.contains(player.getUniqueId())) return;

        new BukkitRunnable() {

            int dealer = dealerScore.getOrDefault(player.getUniqueId(), 0);

            @Override
            public void run() {

                if (!player.isOnline()) {
                    playing.remove(player.getUniqueId());
                    cancel();
                    return;
                }

                if (dealer < 17) {
                    dealer += drawCard();
                    dealerScore.put(player.getUniqueId(), dealer);
                    plugin.getCasinoScoreboard().setDealerCards(player, dealer);
                    SoundUtil.playClick(player);
                    return;
                }

                int p = playerScore.getOrDefault(player.getUniqueId(), 0);

                if (dealer > 21 || p > dealer) win(player);
                else lose(player);

                cancel();
            }

        }.runTaskTimer(plugin, 0L, 15L);
    }

    // =========================
    //  WYGRANA
    // =========================
    private void win(Player player) {

        double bet = plugin.getGuiManager().getBet(player.getUniqueId());
        double winAmount = bet * 2;

        plugin.getEconomyManager().give(player, winAmount);
        plugin.getCasinoScoreboard().removeBank(winAmount);

        SoundUtil.playWin(player);
        player.sendMessage(plugin.getMessages().win(winAmount));
        end(player);
    }

    // =========================
    //  PRZEGRANA
    // =========================
    private void lose(Player player) {
        SoundUtil.playLose(player);
        player.sendMessage(plugin.getMessages().lose());
        end(player);
    }

    // =========================
    //  KONIEC GRY
    // =========================
    private void end(Player player) {

        player.closeInventory();
        playerScore.remove(player.getUniqueId());
        dealerScore.remove(player.getUniqueId());

        plugin.getGuiManager().clear(player.getUniqueId());

        // NIE chowamy scoreboardu
        //  tylko czyścimy dane blackjacka
        plugin.getCasinoScoreboard().clearBlackjack(player);

        playing.remove(player.getUniqueId());
    }

    // =========================
    //  LOSOWANIE KARTY
    // =========================
    private int drawCard() {
        int card = random.nextInt(11) + 1;
        return Math.min(card, 10);
    }
}
