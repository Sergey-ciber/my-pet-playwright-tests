package tests;

import base.BaseTest;
import config.TestConfig;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

@Epic("Мой-сбой")
@Feature("Авторизация")
@DisplayName("Тесты авторизации")
public class LoginTest extends BaseTest {

    @Override
    protected boolean useAuthState() {
        return false; // тест логина стартует без cookies/сессии
    }

    LoginPage loginPage;

    @BeforeEach
    void openLogin() {
        openBaseUrl();
        loginPage = new LoginPage(page);
    }

    @Test
    @DisplayName("LG_01: Авторизация с валидным логином и паролем")
    void successfulLogin() {
        loginPage
                .loginAs(TestConfig.getStandardUser(), TestConfig.getPassword())
                .assertUrl();
    }

    @Test
    @DisplayName("LG_02: Авторизация с не валидным логином")
    void loginExpectingError() {
        loginPage
                .loginExpectingError("wrongLogin", TestConfig.getPassword())
                .assertErrorMessage("Неверный логин или пароль");
    }

    @Test
    @DisplayName("LG_03: Авторизация с не валидным паролем")
    void passwordExpectingError() {
        loginPage
                .loginExpectingError(TestConfig.getStandardUser(), "wrongPassword")
                .assertErrorMessage("Неверный логин или пароль");
    }

    @Test
    @DisplayName("LG_04: Авторизация с пустым логином")
    void emptyLoginExpectingError() {
        loginPage
                .loginExpectingError("", TestConfig.getPassword())
                .assertErrorMessage("username: не должно быть пустым");
    }

    @Test
    @DisplayName("LG_05: Авторизация с пустым паролем")
    void emptyPasswordExpectingError() {
        loginPage
                .loginExpectingError(TestConfig.getStandardUser(), "")
                .assertErrorMessage("password: не должно быть пустым");
    }

    @Test
    @DisplayName("LG_06: Авторизация с пустым логином и паролем")
    void emptyLoginAndPasswordExpectingError() {
        loginPage
                .loginExpectingError("", "")
                .assertErrorMessage("username: не должно быть пустым");
    }

}
