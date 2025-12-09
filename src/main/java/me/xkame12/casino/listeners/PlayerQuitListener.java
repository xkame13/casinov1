package me.xkame12.casino.listeners;

import me.xkame12.casino.CasinoPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerQuitListener implements Listener {

    private final CasinoPlugin plugin;

    public PlayerQuitListener(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {

        Player player = e.getPlayer();

        plugin.getGuiManager().clear(player.getUniqueId());
        plugin.getCasinoScoreboard().clearBlackjack(player);
    }
}
