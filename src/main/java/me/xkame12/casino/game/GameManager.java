package me.xkame12.casino.game;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.game.roulette.RouletteGame;
import me.xkame12.casino.game.slot.SlotMachineGame;

import java.util.HashMap;
import java.util.Map;

public class GameManager {

    private final Map<String, Game> games = new HashMap<>();
    private final CasinoPlugin plugin;

    public GameManager(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    public void registerDefaultGames() {
        registerGame(new SlotMachineGame(plugin));
        registerGame(new RouletteGame(plugin));
    }

    public void registerGame(Game game) {
        games.put(game.getId(), game);
    }

    public void openGame(String id, org.bukkit.entity.Player player) {
        Game game = games.get(id);
        if (game != null) game.open(player);
    }
}
