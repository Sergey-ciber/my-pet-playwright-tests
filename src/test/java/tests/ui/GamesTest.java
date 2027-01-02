package tests.ui;

import base.BaseTest;
import data.enums.DifficultyGame;
import data.enums.SortingGames;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import pages.CreateNewGamePage;
import pages.GamesPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Мой-сбой")
@Feature("Страница с играми")
@DisplayName("Тесты страницы с играми")
public class GamesTest extends BaseTest {
    GamesPage gamesPage;

    @BeforeEach
    void openStartPage() {
        openBaseUrl();
        gamesPage = new GamesPage(page);
        assertTrue(page.url().contains("/games"));
    }

    @Test
    @DisplayName("GP_01: Проверка видимости всех элементов на странице с играми")
    public void checkVisibilityElementsOnPage() {
        gamesPage
                .assertVisibilityLinks()
                .assertVisibilityButtons()
                .assertVisibilityGamesTitle()
                .assertVisibilityFilterElements()
                .assertVisibilityOthersElements();
    }

    @Test
    @DisplayName("GP_02: Проверка соответствия названия элементов")
    public void checkComplianceElementsName() {
        gamesPage.assertComplianceTextLinkElements();
        gamesPage.assertComplianceTextButtonElements();
        gamesPage.assertComplianceTextFiltrationElements();
        gamesPage.assertComplianceTextOthersElements();
    }

    @Test
    @DisplayName("GP_03: Проверка элементов выпадающего списка 'Сложность'")
    public void checkChildElementsDropdownDifficult() {
        String[] expected = {"Все", "★", "★★", "★★★", "★★★★", "★★★★★"};
        gamesPage.assertChildElementsDropdownDifficult(expected);
    }

    @Test
    @DisplayName("GP_04: Проверка элементов выпадающего списка 'Сложность'")
    public void checkChildElementsDropdownSorting() {
        String[] expected = {"По дате", "По названию", "По сложности"};
        gamesPage.assertChildElementsDropdownSorting(expected);
    }

    @Test
    @DisplayName("GP_05: Проверка работы поиска игр")
    public void checkSearchGames() {
        String expectedText = "Тест";
        gamesPage
                .fillSearchField(expectedText)
                .assertOnlyGamesContainingText(expectedText);
    }

    @Test
    @DisplayName("GP_06: Проверка работы фильтрации по выбранной сложности")
    public void checkFilterByDifficult() {
        DifficultyGame difficult = DifficultyGame.TWO_STARS;
        gamesPage
                .selectDifficult(String.valueOf(difficult.getValue()))
                .assertOnlyGamesHasExpectedDifficult(difficult.getLabel());
    }

    @ParameterizedTest(name = "Сложность {0} -> {1}")
    @EnumSource(DifficultyGame.class)
    @DisplayName("GP_07: Проверка фильтрации по сложности")
    public void checkFilterByAllDifficult(DifficultyGame difficulty) {
        gamesPage
                .selectDifficult(String.valueOf(difficulty.getValue()))
                .assertOnlyGamesHasExpectedDifficult(difficulty.getLabel());
    }

    @ParameterizedTest(name = "Сортировка {0} -> {1}")
    @EnumSource(SortingGames.class)
    @DisplayName("GP_08: Проверка сортировки")
    public void checkSorting(SortingGames sortingGames) {
        switch (sortingGames) {
            case BY_DATE -> {
                gamesPage.selectSorting(sortingGames.getValue());
                gamesPage.assertSortingGamesByDate();
            }
            case BY_TITLE -> {
                gamesPage.selectSorting(sortingGames.getValue());
                gamesPage.assertSortingGamesByName();
            }
            case BY_DIFFICULT -> {
                gamesPage.selectSorting(sortingGames.getValue());
                gamesPage.assertSortingGamesByDifficult();
            }
        }
    }

    @Test
    @DisplayName("GP_09: Проверка перехода в раздел 'Создать игру'")
    public void checkOpenCreateNewGame() {
        CreateNewGamePage createNewGamePage = gamesPage.openCreateGamePage();
        createNewGamePage.assertOpenedCreateGame();
    }
}
