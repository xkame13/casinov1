package me.xkame12.casino.listeners;

import me.xkame12.casino.CasinoPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    private final CasinoPlugin plugin;

    public PlayerJoinListener(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        //  Czyścimy stare dane
        plugin.getGuiManager().clear(player.getUniqueId());

        //  Zawsze pokazujemy scoreboard
        plugin.getCasinoScoreboard().show(player);

        //  Wiadomość powitalna
        player.sendMessage(plugin.getMessages().prefix() + "§aKasyno jest dostępne! Wpisz §e/casino");
    }
}
