package me.xkame12.casino.gui;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class GUIManager {

    private final Map<UUID, String> game = new HashMap<>();
    private final Map<UUID, Double> bet = new HashMap<>();

    public void setGame(UUID id, String g) {
        game.put(id, g);
    }

    public String getGame(UUID id) {
        return game.get(id);
    }

    public boolean hasGame(UUID id) {
        return game.containsKey(id);
    }

    public void setBet(UUID id, double b) {
        bet.put(id, b);
    }

    public double getBet(UUID id) {
        return bet.getOrDefault(id, 0.0);
    }

    public boolean hasBet(UUID id) {
        return bet.containsKey(id);
    }

    public void clear(UUID id) {
        game.remove(id);
        bet.remove(id);
    }
}
