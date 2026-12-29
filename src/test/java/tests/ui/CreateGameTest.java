package tests.ui;

import base.BaseTest;
import data.*;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CreateNewGamePage;
import pages.GamesPage;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;


@Epic("Мой-сбой")
@Feature("Страница создания новой игры")
@DisplayName("Тесты страницы создания новой игры")
public class CreateGameTest extends BaseTest {

    CreateNewGamePage createNewGamePage;

    @BeforeEach
    void openCreateGamePAge() {
        openBaseUrl();
        assertTrue(page.url().contains("/games"));
        createNewGamePage = new GamesPage(page)
                .openCreateGamePage()
                .assertOpenedCreateGame();
    }

    @Test
    @DisplayName("CG_01: Создание новой игры и заполнение всех полей")
    public void fillFieldsCreateNewGame() {
        GameData game = GameDataFactory.createHard();
        List<LevelData> levelDataList = new ArrayList<>();
        int levelCount = 3;

        for(int i = 0; i < levelCount; i++) {
            levelDataList.add(LevelDataFactory.createDefault());
        }

        /* Заполняем поля данными по игре  */
        createNewGamePage.fillAllFieldsCreatedGame(game);


        /* Заполняем поля данными по уровню  */
        for(int i = 0; i < levelDataList.size(); i++) {
            createNewGamePage.createLevelAndFillAllFields(levelDataList.get(i));
            createNewGamePage.addQuestionAndFillAllFields(i + 1, levelDataList.get(i).getQuestionData());
            createNewGamePage.addAllHintAndFillAllFields(i + 1, levelDataList.get(i).getQuestionData().getHintList());
        }

        /* Нажимаем кнопку Сохранить  */
        createNewGamePage.saveGameButtonClick();
    }

    @Test
    @DisplayName("GP_02: Создаем новую игру, заполняем все поля, сохраняем созданную игру и проверяем корректность заполнения всех полей")
    public void checkCreateQuestionsData() {
        //Создаем данные для заполнения полей в блоке создания новой игры
        GameData gameData = GameDataFactory.createDefault();

        //Создаем набор уровней
        int levelCount = 3;
        List<LevelData> levelDataList = new ArrayList<>();
        for(int i = 0; i < levelCount; i++) {
            levelDataList.add(LevelDataFactory.createDefault());
        }

        //Заполняем поля в блоке создания новой игры
        createNewGamePage
                .fillAllFieldsCreatedGame(gameData);

        /* Создаем уровни и заполняем все поля  */
        for(int i = 0; i < levelDataList.size(); i++) {
            createNewGamePage.createLevelAndFillAllFields(levelDataList.get(i));
            createNewGamePage.addQuestionAndFillAllFields(i + 1, levelDataList.get(i).getQuestionData());
            createNewGamePage.addAllHintAndFillAllFields(i + 1, levelDataList.get(i).getQuestionData().getHintList());
        }

        // Нажимаем кнопку Сохранить игру
        createNewGamePage.saveGameButtonClick();

        // Разворачиваем все блоки с уровнями
        createNewGamePage.unwrapLevelBlockButtonClick();

        // Извлекаем данные из блока Создание новой игры
        GameData createdGame =  createNewGamePage.extractDataFromGame();

        // Извлекаем данные из блоков уровней
        List<LevelData> createdLevelsList =  createNewGamePage.extractDataFromAllLevel();

        // Проверяем соответствие введенных данных с теми, что отображаются в созданной игре.
        assertThat(gameData)
                .usingRecursiveComparison()
                .isEqualTo(createdGame);

        // Проверяем соответствие введенных данных с теми, что отображаются в уровнях, вопросах и подсказках.
        assertThat(levelDataList)
                .usingRecursiveComparison()
                .isEqualTo(createdLevelsList);
    }
}
