package me.xkame12.casino.game.slot;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.game.AbstractGame;
import me.xkame12.casino.gui.SlotMachineGUI;
import org.bukkit.entity.Player;

public class SlotMachineGame extends AbstractGame {

    private final SlotMachineGUI gui;

    public SlotMachineGame(CasinoPlugin plugin) {
        super(plugin, "slot");
        this.gui = new SlotMachineGUI(plugin);
    }

    @Override
    public void open(Player player) {
        gui.open(player);
    }
}
