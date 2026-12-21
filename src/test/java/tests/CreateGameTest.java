package tests;

import base.BaseTest;
import config.TestConfig;
import data.GameData;
import data.GameDataFactory;
import data.LevelData;
import data.LevelDataFactory;
import data.enums.TypeLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CreateNewGamePage;
import pages.GamesPage;
import pages.LoginPage;

@Epic("Мой-сбой")
@Feature("Страница создания новой игры")
@DisplayName("Тесты страницы создания новой игры")
public class CreateGameTest extends BaseTest {

    CreateNewGamePage createNewGamePage;

    @BeforeEach
    void openLogin() {
        openBaseUrl();
        createNewGamePage = new LoginPage(page)
                .loginAs(TestConfig.getStandardUser(), TestConfig.getPassword())
                .openCreateGamePage()
                .assertOpenedCreateGame();
    }

    @Test
    @DisplayName("Заполнение полей создания новой игры")
    public void fillFieldsCreateNewGame() {
        GameData game = GameDataFactory.createHard();
        LevelData levelData = LevelDataFactory.createLevelTypeNormal();

        /* Заполняем поля данными по игре  */
        createNewGamePage.setGameName(game.getGameName());
        createNewGamePage.setGameDescription(game.getGameDescription());
        createNewGamePage.selectGameDate(game.getEventData());
        createNewGamePage.setGameTime(game.getTimeToComplete());
        createNewGamePage.selectDifficultyGame(game.getDifficulty());
        createNewGamePage.selectVisibilityGame(game.getVisibility());
        createNewGamePage.clickButonAddLevel();

        /* Заполняем поля данными по уровню  */
        createNewGamePage.selectLevelType(1, levelData.getLevelType());
        createNewGamePage.setLevelName(1, levelData.getLevelName());
        createNewGamePage.setLevelTime(1, String.valueOf(levelData.getLevelTime()));
        createNewGamePage.selectTakeLevelTime(1, levelData.isTakeTime());

        int i = 5;
    }




}
