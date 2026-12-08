package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

// Все семь чисел передаются вместе. Проверяем их до изменения сцены.
public record ParkCounts(int clouds, int mountains, int trees, int benches,
                         int lamps, int flowers, int stars) {
    public static final int MAX_CLOUDS = 10;
    public static final int MAX_MOUNTAINS = 4;
    public static final int MAX_TREES = 6;
    public static final int MAX_BENCHES = 8;
    public static final int MAX_LAMPS = 5;
    public static final int MAX_FLOWERS = 30;
    public static final int MAX_STARS = 200;

    public ParkCounts {
        check("Облака", clouds, MAX_CLOUDS);
        check("Горы", mountains, MAX_MOUNTAINS);
        check("Деревья", trees, MAX_TREES);
        check("Скамейки", benches, MAX_BENCHES);
        check("Фонари", lamps, MAX_LAMPS);
        check("Цветы", flowers, MAX_FLOWERS);
        check("Звёзды", stars, MAX_STARS);
    }

    private static void check(String name, int count, int max) {
        if (count < 0 || count > max) {
            throw new IllegalArgumentException("«" + name + "» — допустимо от 0 до " + max + ".");
        }
    }
}
