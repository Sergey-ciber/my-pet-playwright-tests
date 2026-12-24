package tests;

import base.BaseTest;
import config.TestConfig;
import data.*;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CreateNewGamePage;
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
        createNewGamePage
                .setGameName(game.getGameName())
                .setGameDescription(game.getGameDescription())
                .selectGameDate(game.getEventData())
                .setGameTime(game.getTimeToComplete())
                .selectDifficultyGame(game.getDifficulty())
                .selectVisibilityGame(game.getVisibility())
                .clickButonAddLevel();

        /* Заполняем поля данными по уровню  */
        createNewGamePage
                .selectLevelType(1, levelData.getLevelType())
                .setLevelName(1, levelData.getLevelName())
                .setLevelTime(1, String.valueOf(levelData.getLevelTime()))
                .selectTakeLevelTime(1, levelData.isTakeTime());
    }

    @Test
    @DisplayName("Создание нескольких уровней")
    public void createLevels() {
        GameData game = GameDataFactory.createHard();
        createNewGamePage
                .setGameName(game.getGameName())
                .setGameDescription(game.getGameDescription())
                .selectGameDate(game.getEventData())
                .setGameTime(game.getTimeToComplete())
                .selectDifficultyGame(game.getDifficulty())
                .selectVisibilityGame(game.getVisibility());

        for (int i = 0; i < 5; i++) {
            LevelData levelData = LevelDataFactory.createLevelTypeNormal();
            createNewGamePage.createLevelAndFillAllFields(levelData);
        }
    }

    @Test
    @DisplayName("Проверка создания данных для вопросов и ответов")
    public void checkCreateQuestionsData() {
        //Создаем данные для заполнения полей в блоке создания новой игры
        GameData gameData = GameDataFactory.createHard();

        //Заполняем поля в блоке создания новой игры
        createNewGamePage
                .fillAllFieldsCreatedGame(gameData);

        //Создаем уровни с вопросами, ответами и подсказками. Тут указываем количество создаваемых уровней i < 3
        for (int i = 0; i < 3; i++) {
            LevelData levelData = LevelDataFactory.createLevelTypeNormal();
            QuestionData questionData = QuestionDataFactory.createDefault();
            System.out.println(questionData.toString());
            createNewGamePage.createLevelAndFillAllFields(levelData)
                    .clickButtonAddQuestion(i + 1)
                    .addQuestionAndFillAllFields(i + 1, questionData)
                    .addAllHintAndFillAllFields(i + 1, questionData.getHintList());
        }
        // Нажимаем кнопку Сохранить игру
        createNewGamePage.saveGameButtonClick();
    }
}
