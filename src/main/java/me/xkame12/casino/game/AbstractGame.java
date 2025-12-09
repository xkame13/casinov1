package me.xkame12.casino.game;

import me.xkame12.casino.CasinoPlugin;

public abstract class AbstractGame implements Game {

    protected final CasinoPlugin plugin;
    private final String id;

    public AbstractGame(CasinoPlugin plugin, String id) {
        this.plugin = plugin;
        this.id = id;
    }

    @Override
    public String getId() {
        return id;
    }
}
