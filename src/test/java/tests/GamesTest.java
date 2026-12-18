package tests;

import base.BaseTest;
import config.TestConfig;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.GamesPage;
import pages.LoginPage;

@Epic("Мой-сбой")
@Feature("Страница с играми")
@DisplayName("Тесты страницы с играми")
public class GamesTest extends BaseTest {
    GamesPage gamesPage;

    @BeforeEach
    void openLogin() {
        openBaseUrl();
        gamesPage = new LoginPage(page).loginAs(TestConfig.getStandardUser(), TestConfig.getPassword());
        gamesPage.assertUrl();
    }

    @Test
    @DisplayName("Проверка видимости всех элементов на странице с играми")
    public void checkVisibilityElementsOnPage() {
        gamesPage
                .assertVisibilityLinks()
                .assertVisibilityButtons()
                .assertVisibilityGamesTitle()
                .assertVisibilityFilterElements()
                .assertVisibilityOthersElements();
    }

    @Test
    @DisplayName("Проверка соответствия названия элементов")
    public void checkComplianceElementsName() {
        gamesPage.assertComplianceTextLinkElements();
        gamesPage.assertComplianceTextButtonElements();
        gamesPage.assertComplianceTextFiltrationElements();
        gamesPage.assertComplianceTextOthersElements();
    }

    @Test
    @DisplayName("Проверка элементов выпадающего списка 'Сложность'")
    public void checkChildElementsDropdownDifficult() {
        String[] expected = {"Все", "★", "★★", "★★★", "★★★★", "★★★★★"};
        gamesPage.assertChildElementsDropdownDifficult(expected);
    }

    @Test
    @DisplayName("Проверка элементов выпадающего списка 'Сложность'")
    public void checkChildElementsDropdownSorting() {
        String[] expected = {"По дате", "По названию", "По сложности"};
        gamesPage.assertChildElementsDropdownSorting(expected);
    }

    @Test
    @DisplayName("Проверка работы поиска игр")
    public void checkSearchGames() {
        String expectedText = "Тест";
        gamesPage
                .fillSearchField(expectedText)
                .assertOnlyGamesContainingText(expectedText);
    }
}
