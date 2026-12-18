package elements;

import com.microsoft.playwright.Locator;

public class DropdownElement {
    private final String name;
    private final Locator elementLocator;
    private final Locator dropdownChildElements;
    private final Locator nameTextLocator;

    public DropdownElement(String name, Locator elementLocator) {
        this.name = name;
        this.elementLocator = elementLocator;
        this.dropdownChildElements = elementLocator.locator("option");
        this.nameTextLocator = elementLocator.locator("span");
    }

    public String getName() {
        return name;
    }

    public Locator getElementLocator() {
        return elementLocator;
    }

    public Locator getDropdownChildElements() {
        return dropdownChildElements;
    }

    public Locator getNameTextLocator() {
        return nameTextLocator;
    }
}
