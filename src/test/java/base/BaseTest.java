package base;

import auth.UiAuthExtension;
import auth.UiAuthManager;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
import config.TestConfig;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import utils.ScreenshotOnFailure;

import java.nio.file.Files;
import static utils.ScreenshotOnFailure.PAGE_HOLDER;

@ExtendWith({UiAuthExtension.class, ScreenshotOnFailure.class})
public abstract class BaseTest {

    private BrowserContext context;
    protected Page page;

    protected boolean useAuthState() {
        return true;
    }

    @BeforeEach
    void setUp() {
        Browser browser = PlaywrightManager.browser();

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(1280, 720);

        if (useAuthState() && Files.exists(UiAuthManager.STORAGE_STATE)) {
            contextOptions.setStorageStatePath(UiAuthManager.STORAGE_STATE);
        }

        context = browser.newContext(contextOptions);
        context.setDefaultTimeout(TestConfig.getTimeout());
        page = context.newPage();
        PAGE_HOLDER.set(page);
    }

    @AfterEach
    void tearDown() {
        if (context != null) {
            context.close(); // закрывает страницы этого теста, но не общий браузер
            context = null;
        }
        PAGE_HOLDER.remove();
    }

    @Step("Открыть главную страницу сайта")
    protected void openBaseUrl() {
        page.navigate(TestConfig.getBaseUrl(), new Page.NavigateOptions()
                .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                .setTimeout(60_000));
    }
}