package data.enums;

public enum SortingGames {

    BY_DATE("date", "По дате"),
    BY_TITLE("title", "По названию"),
    BY_DIFFICULT("difficulty", "По сложности");

    private final String value;   // атрибут value у <option>
    private final String label;   // видимый текст

    SortingGames(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() { return value; }
    public String getLabel() { return label; }


}
