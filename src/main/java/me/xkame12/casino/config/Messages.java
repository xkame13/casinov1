package me.xkame12.casino.config;

import me.xkame12.casino.CasinoPlugin;
import me.xkame12.casino.util.ChatUtil;

public class Messages {

    private final CasinoPlugin plugin;

    public Messages(CasinoPlugin plugin) {
        this.plugin = plugin;
    }

    public String prefix() {
        return ChatUtil.color(plugin.getConfig().getString(
                "messages.prefix", "&8[&6Kasyno&8] "));
    }

    public String noMoney() {
        return prefix() + ChatUtil.color("&cNie masz wystarczająco pieniędzy!");
    }

    public String betTaken(double amount) {
        return prefix() + ChatUtil.color("&ePostawiono &6" + amount + "$");
    }

    public String win(double amount) {
        return prefix() + ChatUtil.color("&aWygrałeś &2" + amount + "$");
    }

    public String lose() {
        return prefix() + ChatUtil.color("&cPrzegrałeś zakład!");
    }

    public String gameSelected(String game) {
        return prefix() + ChatUtil.color("&7Wybrano grę: &e" + game);
    }

    public String reload() {
        return prefix() + ChatUtil.color("&aConfig został przeładowany.");
    }
}
