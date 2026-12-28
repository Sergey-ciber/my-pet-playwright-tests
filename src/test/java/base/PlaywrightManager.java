package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import config.TestConfig;

public final class PlaywrightManager {

    private static volatile Playwright playwright;
    private static volatile Browser browser;

    private PlaywrightManager() {}

    public static Playwright playwright() {
        if (playwright == null) {
            synchronized (PlaywrightManager.class) {
                if (playwright == null) {
                    playwright = Playwright.create();
                }
            }
        }
        return playwright;
    }

    public static Browser browser() {
        if (browser == null) {
            synchronized (PlaywrightManager.class) {
                if (browser == null) {
                    BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                            .setHeadless(TestConfig.isHeadless())
                            .setSlowMo(TestConfig.getSlowMo());

                    browser = switch (TestConfig.getBrowser()) {
                        case "firefox" -> playwright().firefox().launch(options);
                        case "webkit" -> playwright().webkit().launch(options);
                        default -> playwright().chromium().launch(options);
                    };
                }
            }
        }
        return browser;
    }

    public static synchronized void close() {
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }

    static {
        // закроет браузер при завершении JVM (в т.ч. после прогона Maven/Surefire)
        Runtime.getRuntime().addShutdownHook(new Thread(PlaywrightManager::close));
    }
}
