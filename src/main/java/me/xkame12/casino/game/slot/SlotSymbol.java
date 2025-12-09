package me.xkame12.casino.game.slot;

import org.bukkit.Material;

import java.util.Random;

public enum SlotSymbol {

    CHERRY(Material.APPLE, "§cWiśnia", 2),
    GOLD(Material.GOLD_INGOT, "§6Złoto", 3),
    DIAMOND(Material.DIAMOND, "§bDiament", 5);

    private final Material material;
    private final String display;
    private final double multiplier;

    SlotSymbol(Material material, String display, double multiplier) {
        this.material = material;
        this.display = display;
        this.multiplier = multiplier;
    }

    public Material getMaterial() {
        return material;
    }

    public String getDisplay() {
        return display;
    }

    public double getMultiplier() {
        return multiplier;
    }

    //  TO JEST TO, CZEGO BRAKOWAŁO:
    private static final Random RANDOM = new Random();

    public static SlotSymbol random() {
        SlotSymbol[] values = values();
        return values[RANDOM.nextInt(values.length)];
    }
}
