package data.enums;

import java.util.Arrays;

public enum Visibility {

    FOR_ALL("PUBLIC", "Для всех"),
    FOR_MY_Teams("TEAM", "Для моей команды");


    private final String value;   // атрибут value у <option>
    private final String label;   // видимый текст

    Visibility(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }

    /** Поиск константы по HTML-атрибуту value ("PUBLIC", "TEAM") */
    public static Visibility fromValue(String value) {
        return Arrays.stream(values())
                .filter(v -> v.value.equals(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Неизвестное значение Visibility: " + value));
    }

    /** Поиск константы по видимому тексту ("Для всех", "Для моей команды") */
    public static Visibility fromLabel(String label) {
        return Arrays.stream(values())
                .filter(v -> v.label.equals(label))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Неизвестная подпись Visibility: " + label));
    }
}
