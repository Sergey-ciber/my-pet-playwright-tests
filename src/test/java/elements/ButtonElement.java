package elements;

import com.microsoft.playwright.Locator;

public class ButtonElement {

    private final String name;
    private final Locator locator;
    private final String buttonText;

    public ButtonElement(String name, Locator locator, String buttonText) {
        this.name = name;
        this.locator = locator;
        this.buttonText = buttonText;
    }

    public String getName() {
        return name;
    }

    public Locator getLocator() {
        return locator;
    }

    public String getButtonText() {
        return buttonText;
    }
}
