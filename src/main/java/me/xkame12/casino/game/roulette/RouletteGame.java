package me.xkame12.casino.game.roulette;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.game.AbstractGame;
import me.xkame12.casino.gui.RouletteGUI;
import org.bukkit.entity.Player;

public class RouletteGame extends AbstractGame {

    private final RouletteGUI gui;

    public RouletteGame(CasinoPlugin plugin) {
        super(plugin, "roulette");
        this.gui = new RouletteGUI(plugin);
    }

    @Override
    public void open(Player player) {
        gui.open(player);
    }
}
