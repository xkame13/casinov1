package me.xkame12.casino.game;

import org.bukkit.entity.Player;

public interface Game {
    String getId();
    void open(Player player);
}
