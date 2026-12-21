package data.enums;

public enum TakeTime {

    YES("yes", "Да"),
    NO("no", "Нет");


    private final String value;   // атрибут value у <option>
    private final String label;   // видимый текст

    TakeTime(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }


}
