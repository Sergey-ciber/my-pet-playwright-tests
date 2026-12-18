package elements;

import com.microsoft.playwright.Locator;

public class LinkElement {
    private final String name;
    private final Locator locator;
    private final String href;

    public LinkElement(Locator locator, String href, String name) {
        this.name = name;
        this.locator = locator;
        this.href = href;
    }

    public String getName() {
        return name;
    }

    public Locator getLocator() {
        return locator;
    }

    public String getHref() {
        return href;
    }
}
