package data.enums;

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


}
