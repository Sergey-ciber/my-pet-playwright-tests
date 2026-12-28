package data.enums;

import java.util.Arrays;

public enum TypeLevel {

    NORMAL("NORMAL", "Обычный"),
    ASSOCIATIONS("ASSOCIATIONS", "Игра в ассоциации");


    private final String value;   // атрибут value у <option>
    private final String label;   // видимый текст

    TypeLevel(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }

    /** Поиск константы по HTML-атрибуту value ("PUBLIC", "TEAM") */
    public static TypeLevel fromValue(String value) {
        return Arrays.stream(values())
                .filter(v -> v.value.equals(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Неизвестное значение Visibility: " + value));
    }

    /** Поиск константы по видимому тексту ("Для всех", "Для моей команды") */
    public static TypeLevel fromLabel(String label) {
        return Arrays.stream(values())
                .filter(v -> v.label.equals(label))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Неизвестная подпись Visibility: " + label));
    }
}
