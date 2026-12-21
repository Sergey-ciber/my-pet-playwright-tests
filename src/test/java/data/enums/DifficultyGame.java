package data.enums;

public enum DifficultyGame {

    // ONE_STARS("1", "★"),
    TWO_STARS("2", "★★"),
    THREE_STARS("3", "★★★");
   // FOUR_STARS("4", "★★★★"),
   // FIVE_STARS("5", "★★★★");

    private final String value;   // атрибут value у <option>
    private final String label;   // видимый текст

    DifficultyGame(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }
}
