package data.enums;

import java.util.Arrays;

public enum DifficultyGame {

    ONE_STARS(1, "★"),
    TWO_STARS(2, "★★"),
    THREE_STARS(3, "★★★"),
    FOUR_STARS(4, "★★★★"),
    FIVE_STARS(5, "★★★★★");

    private final int value;   // атрибут value у <option>
    private final String label;   // видимый текст

    DifficultyGame(int value, String label) {
        this.value = value;
        this.label = label;
    }

    public int getValue() { return value; }
    public String getLabel() { return label; }

    /** Поиск константы по HTML-атрибуту value ("PUBLIC", "TEAM") */
    public static DifficultyGame fromValue(int value) {
        return Arrays.stream(values())
                .filter(v -> v.value == value)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Неизвестное значение Visibility: " + value));
    }

    /** Поиск константы по видимому тексту ("Для всех", "Для моей команды") */
    public static DifficultyGame fromLabel(String label) {
        return Arrays.stream(values())
                .filter(v -> v.label.equals(label))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Неизвестная подпись Visibility: " + label));
    }
}
