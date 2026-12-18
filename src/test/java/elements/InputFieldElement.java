package elements;

import com.microsoft.playwright.Locator;

public class InputFieldElement {
    private final String name;
    private final Locator elementLocator;
    private final Locator nameTextLocator;
    private final Locator fildLocator;

    public InputFieldElement(String name, Locator elementLocator) {
        this.name = name;
        this.elementLocator = elementLocator;
        this.nameTextLocator = elementLocator.locator("span");
        this.fildLocator = elementLocator.locator("input");
    }

    public String getName() {
        return name;
    }

    public Locator getElementLocator() {
        return elementLocator;
    }

    public Locator getNameTextLocator() {
        return nameTextLocator;
    }

    public Locator getFildLocator() {
        return fildLocator;
    }
}
