package me.xkame12.casino.listeners;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.gui.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InventoryClickListener implements Listener {

    private final CasinoPlugin plugin;

    //  STAŁE INSTANCJE GUI
    private final CasinoMainGUI mainGUI = new CasinoMainGUI();
    private final BetSelectGUI betGUI = new BetSelectGUI();
    private final BlackjackGUI blackjackGUI;
    private final SlotMachineGUI slotMachineGUI;
    private final RouletteGUI rouletteGUI;

    public InventoryClickListener(CasinoPlugin plugin) {
        this.plugin = plugin;
        this.blackjackGUI = new BlackjackGUI(plugin);
        this.slotMachineGUI = new SlotMachineGUI(plugin);
        this.rouletteGUI = new RouletteGUI(plugin);
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!(e.getWhoClicked() instanceof Player player)) return;
        if (e.getClickedInventory() == null) return;

        String title = e.getView().getTitle();
        int slot = e.getRawSlot();

        // =========================
        //  MENU GŁÓWNE KASYNA
        // =========================
        if (title.equals(CasinoMainGUI.TITLE)) {
            e.setCancelled(true);

            // SLOTY
            if (slot == 11) {
                plugin.getGuiManager().setGame(player.getUniqueId(), "slot");
                betGUI.open(player);
            }

            // RULETKA
            if (slot == 13) {
                plugin.getGuiManager().setGame(player.getUniqueId(), "roulette");
                betGUI.open(player);
            }

            // BLACKJACK
            if (slot == 15) {
                plugin.getGuiManager().setGame(player.getUniqueId(), "blackjack");
                betGUI.open(player);
            }
            return;
        }

        // =========================
        //  WYBÓR STAWKI
        // =========================
        if (title.equals(BetSelectGUI.TITLE)) {
            e.setCancelled(true);

            String game = plugin.getGuiManager().getGame(player.getUniqueId());
            if (game == null) {
                player.closeInventory();
                player.sendMessage("§cNajpierw wybierz grę!");
                return;
            }

            double bet = betGUI.handleBet(player, slot, plugin);
            if (bet <= 0) return;

            plugin.getCasinoScoreboard().show(player);

            if (game.equalsIgnoreCase("blackjack")) {
                blackjackGUI.open(player);
            }

            if (game.equalsIgnoreCase("slot")) {
                slotMachineGUI.open(player);
            }

            if (game.equalsIgnoreCase("roulette")) {
                rouletteGUI.open(player);
            }

            return;
        }

        // =========================
        //  BLACKJACK
        // =========================
        if (title.equals(BlackjackGUI.TITLE)) {
            e.setCancelled(true);

            if (slot == 11) blackjackGUI.hit(player);
            if (slot == 15) blackjackGUI.stand(player);
            return;
        }

        // =========================
        //  SLOTY
        // =========================
        if (title.equals(SlotMachineGUI.TITLE)) {
            e.setCancelled(true);

            if (slot == 13) { // ZAKRĘĆ
                slotMachineGUI.spin(player);
            }
            return;
        }

        // =========================
        //  RULETKA
        // =========================
        if (title.equals(RouletteGUI.TITLE)) {
            e.setCancelled(true);

            if (slot == 11 || slot == 13 || slot == 15) {
                rouletteGUI.spin(player, slot);
            }
        }
    }
}
