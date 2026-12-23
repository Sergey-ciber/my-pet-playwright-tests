package data.enums;

public enum HintType {

    FIRST_LETTER("FIRST_LETTER", "Первая буква"),
    GENERAL("GENERAL", "Общая подсказка");


    private final String value;   // атрибут value у <option>
    private final String label;   // видимый текст

    HintType(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }


}
