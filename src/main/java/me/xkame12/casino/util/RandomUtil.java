package me.xkame12.casino.util;

import java.util.List;
import java.util.Random;

public class RandomUtil {

    private static final Random RANDOM = new Random();

    public static int nextInt(int bound) {
        return RANDOM.nextInt(bound);
    }

    public static <T> T randomElement(List<T> list) {
        if (list == null || list.isEmpty()) return null;
        return list.get(RANDOM.nextInt(list.size()));
    }

    public static boolean chance(double percent) {
        return RANDOM.nextDouble() * 100.0 < percent;
    }
}
