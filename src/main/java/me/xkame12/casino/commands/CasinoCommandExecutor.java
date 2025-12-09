package me.xkame12.casino.commands;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.gui.CasinoMainGUI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CasinoCommandExecutor implements CommandExecutor {

    private final CasinoPlugin plugin;

    public CasinoCommandExecutor(CasinoPlugin plugin) { //  TEN KONSTRUKTOR NAPRAWIA BŁĄD
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("§cTa komenda jest tylko dla graczy!");
            return true;
        }

        new CasinoMainGUI().open(player); //  otwiera GUI kasyna
        return true;
    }
}
