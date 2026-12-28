package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginPage {

    private final Page page;
    private final Locator errorMessage;

    public LoginPage(Page page) {
        this.page = page;
        this.errorMessage = page.locator("//*[@id=\"root\"]/div/div/form/div");
    }

    @Step("Ввести логин: {username}")
    public void enterUsername(String username) {
        page.locator("//*[@id=\"root\"]/div/div/form/label[1]/input").fill(username);
    }

    @Step("Ввести пароль")
    public void enterUserPassword(String userPassword) {
        page.locator("//*[@id=\"root\"]/div/div/form/label[2]/input").fill(userPassword);
    }

    @Step("Нажать на кнопку Login")
    public void clickLogin() {
        page.locator("//*[@id=\"root\"]/div/div/form/button").click();
    }

    @Step("Войти как {username}")
    public GamesPage loginAs(String username, String password) {
        enterUsername(username);
        enterUserPassword(password);
        clickLogin();
        return new GamesPage(page);
    }


    @Step("Попытаться войти с невалидными данными: username: {username}, password: {password}")
    public LoginPage loginExpectingError(String username, String password) {
        enterUsername(username);
        enterUserPassword(password);
        clickLogin();
        return this;
    }

    @Step("Проверить сообщение при невалидных данных авторизации")
    public void assertErrorMessage(String expectedMessage) {
        assertThat(errorMessage).isVisible();
        assertThat(errorMessage).containsText(expectedMessage);
    }
}
