package auth;

import base.PlaywrightManager;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import config.TestConfig;
import pages.LoginPage;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class UiAuthManager {

    public static final Path STORAGE_STATE = Path.of(TestConfig.getAuthorizationPath());

    // static -> логин выполнится один раз на JVM (на весь запуск тестов),
    // даже если классов с тестами много
    private static boolean loggedIn = false;

    private UiAuthManager() {}

    public static synchronized void ensureLoggedIn() {
        if (loggedIn && Files.exists(STORAGE_STATE)) {
            return;
        }
        try {
            Files.createDirectories(STORAGE_STATE.getParent());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        BrowserContext context = PlaywrightManager.browser().newContext();
        context.setDefaultTimeout(Math.max(TestConfig.getTimeout(), 30_000));
        try {
            Page page = context.newPage();
            page.navigate(TestConfig.getBaseUrl(), new Page.NavigateOptions()
                    .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                    .setTimeout(60_000));

            LoginPage loginPage = new LoginPage(page);
            loginPage.enterUsername(TestConfig.getStandardUser());
            loginPage.enterUserPassword(TestConfig.getPassword());
            loginPage.clickLogin();
            page.waitForURL(url -> url.contains("/games"), new Page.WaitForURLOptions()
                    .setTimeout(30_000));

            context.storageState(new BrowserContext.StorageStateOptions()
                    .setPath(STORAGE_STATE));

            loggedIn = true;
        } finally {
            context.close(); // важно: закрываем только контекст, браузер общий
        }
    }
}
