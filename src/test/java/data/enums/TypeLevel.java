package data.enums;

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


}
