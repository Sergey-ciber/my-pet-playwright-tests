package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import data.GameData;
import data.HintData;
import data.LevelData;
import data.QuestionData;
import data.enums.*;
import elements.ButtonElement;
import elements.DropdownElement;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CreateNewGamePage {

    private final Page page;

    /**
     * Заголовок "Создание новой игры"
     */
    private final Locator createNewGameTitle;

    /**
     * Поле ввода "Название игры"
     */
    private final Locator gameNameInputField;

    /**
     * Поле ввода "Описание игры"
     */
    private final Locator gameDescriptionInputField;

    /**
     * Дата-пикер "Дата проведения"
     */
    private final Locator gameEventDatePicker;

    /**
     * Поле ввода "Время на прохождение(мин)"
     */
    private final Locator gameTimeInputField;

    /**
     * Выбор сложности
     */
    private final Locator gameDifficulty;

    /**
     * Выпадающий список "Видимость"
     */
    private final DropdownElement gameVisibility;

    /**
     * Кнопка "Добавить уровень
     */
    private final ButtonElement addLevelButton;

    /**
     * Блок уровня (может быть несколько)
     */
    private final Locator levelBlock;

    /**
     * Название уровня
     */
    private final Locator levelName;

    /**
     * Время уровня
     */
    private final Locator levelTime;

    /**
     * Выпадающий список "Тип уровня"
     */
    private final DropdownElement levelTypeDropdown;

    /**
     * Выпадающий список "Учитывать время уровня"
     */
    private final DropdownElement takeTimeDropdown;

    /**
     * Поле ввода текста вопроса
     */
    private final Locator questionTextField;

    /**
     * Поле ввода текста вопроса
     */
    private final Locator addQuestionButton;

    /**
     * Поле ввода текста ответа
     */
    private final Locator answerTextField;

    /**
     * Кнопка добавления варианта ответа
     */
    private final Locator addAnswerButton;

    /**
     * Поле ввода 'Порог прохождения'
     */
    private final Locator countAnswerForPassingField;

    /**
     * Кнопка добавления подсказки
     */
    private final Locator addHintButton;

    /**
     * Блок с подсказкой>
     */
    private final Locator hintBlock;

    /**
     * Выпадающий список Тип подсказки в блоке 'Подсказки к вопросу'
     */
    private final DropdownElement hintTypeDropdown;

    /**
     * Поле ввода 'Время появления (мин. от начала уровня)' в блоке 'Подсказки к вопросу'
     */
    private final Locator hintTimeField;

    /**
     * Поле ввода 'Штрафное время' в блоке 'Подсказки к вопросу'
     */
    private final Locator penaltyTimeField;

    /**
     * Поле ввода 'Текст подсказки' в блоке 'Подсказки к вопросу'
     */
    private final Locator hintTextField;

    /**
     * Кнопка 'Сохранить игру'
     */
    private final Locator saveGameButton;

    /**
     * Кнопка 'Сохранить игру'
     */
    private final Locator saveGameNotification;

    /**
     * Панель уровня в свернутом виде
     */
    private final Locator collapsedLevelPanel;

    /**
     * Кнопка для разворачивания свернутых уровней
     */
    private final Locator unwrapLevelBlockButton;

    public CreateNewGamePage(Page page) {
        this.page = page;

        this.createNewGameTitle = page.locator("h2");
        this.gameNameInputField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Название игры *"));
        this.gameDescriptionInputField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Описание игры"));
        this.gameEventDatePicker = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Дата проведения"));
        this.gameTimeInputField = page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Время на прохождение (мин.)"));
        this.gameDifficulty = page.locator("//div[@class=\"assoc-stars\"]");
        this.gameVisibility = new DropdownElement("Видимость", page.getByLabel("ВидимостьДля всехДля моей команды"));
        this.addLevelButton = new ButtonElement("Добавить уровень", page.getByLabel("Добавить уровень"), "Добавить уровень");
        this.levelBlock = page.locator("//div[@class='assoc-panel']");
        this.levelName = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Название уровня *")).first();
        this.levelTime = page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Время уровня (мин.) *")).first();
        this.levelTypeDropdown = new DropdownElement("Тип уровня", page.getByLabel("Тип уровня *ОбычныйИгра в ассоциации").first());
        this.takeTimeDropdown = new DropdownElement("Учитывать время уровня в статистике за игру?",
                page.getByLabel("Учитывать время уровня в статистике за игру?ДаНет").first());
        this.questionTextField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Вопрос *"));
        this.addQuestionButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Добавить вопрос")).first();
        this.answerTextField = page.locator("//div[@class=\"answers-block\"]//input");
        this.addAnswerButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ Добавить вариант ответа"));
        this.countAnswerForPassingField = page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Порог прохождения *"));
        this.addHintButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Добавить подсказку"));
        this.hintBlock = page.locator("//div[@class=\"assoc-panel hint-block\"]");
        this.hintTypeDropdown = new DropdownElement("Тип подсказки *", page.locator(".hint-block")
                .locator("label:has(span:text-is('Тип подсказки *')) select"));
        this.hintTimeField = page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Время появления (мин. от начала уровня) *"));
        this.penaltyTimeField = page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Штрафное время (мин.)"));
        this.hintTextField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Текст подсказки"));
        this.saveGameButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Сохранить игру"));
        this.saveGameNotification = page.getByText("Игра успешно сохранена");
        this.unwrapLevelBlockButton = page.locator("//button[@class=\"assoc-level-toggle\"]");
        this.collapsedLevelPanel = page.locator("div.assoc-panel:has(button.assoc-level-toggle)");

    }


    @Step("Проверить, что открыт раздел 'Создать игру'")
    public CreateNewGamePage assertOpenedCreateGame() {
        assertThat(createNewGameTitle).containsText("Создание новой игры");
        return this;
    }

    @Step("Ввести название игры")
    public CreateNewGamePage setGameName(String name) {
        gameNameInputField.fill(name);
        assertThat(gameNameInputField).hasValue(name);
        return this;
    }

    @Step("Ввести описание игры")
    public CreateNewGamePage setGameDescription(String description) {
        gameDescriptionInputField.fill(description);
        assertThat(gameDescriptionInputField).hasValue(description);
        return this;
    }

    @Step("Выбрать дату проведения игры")
    public CreateNewGamePage selectGameDate(String date) {
        gameEventDatePicker.fill(date);
        assertThat(gameEventDatePicker).hasValue(date);
        return this;
    }

    @Step("Установить время на прохождения игры")
    public CreateNewGamePage setGameTimeInputField(String minutes) {
        gameTimeInputField.fill(minutes);
        assertThat(gameTimeInputField).hasValue(minutes);
        return this;
    }

    @Step("Выбрать сложность игры")
    public CreateNewGamePage selectDifficultyGame(DifficultyGame difficulty) {
        gameDifficulty.locator("button").nth(difficulty.getValue() - 1).click();
        assertThat(gameDifficulty.locator("button").nth(difficulty.getValue() - 1)).hasClass("assoc-star active");
        return this;
    }

    @Step("Выбрать видимость игры")
    public CreateNewGamePage selectVisibilityGame(Visibility visibility) {
        gameVisibility.getElementLocator().selectOption(new SelectOption().setValue(visibility.getValue()));
        assertThat(gameVisibility.getElementLocator().locator("option:checked")).hasText(visibility.getLabel());
        return this;
    }

    @Step("Заполнить все поля в блоке создании новой игры")
    public CreateNewGamePage fillAllFieldsCreatedGame(GameData gameData) {
        setGameName(gameData.getGameName());
        setGameDescription(gameData.getGameDescription());
        selectGameDate(gameData.getEventData());
        setGameTimeInputField(gameData.getTimeToComplete());
        selectDifficultyGame(gameData.getDifficulty());
        selectVisibilityGame(gameData.getVisibility());
        return this;
    }


    @Step("Нажать кнопку 'Добавить уровень'")
    public CreateNewGamePage clickButonAddLevel() {
        int countBlocks = levelBlock.count();
        addLevelButton.getLocator().click();
        assertThat(levelBlock).hasCount(countBlocks + 1);
        return this;
    }

    /* Нужно указывать номер уровня */
    @Step("Выбрать тип уровня")
    public CreateNewGamePage selectLevelType(int levelNumber, TypeLevel typeLevel) {
        Locator block = levelBlock.nth(levelNumber + 1);
        Locator select = block.locator("label:has-text('Тип уровня') select");
        select.selectOption(new SelectOption().setValue(typeLevel.getValue()));
        assertThat(select.locator("option:checked")).hasText(typeLevel.getLabel());
        return this;
    }

    /* Нужно указывать номер уровня */
    @Step("Ввести название уровня")
    public CreateNewGamePage setLevelName(int levelNumber, String name) {
        levelBlock.nth(levelNumber + 1).locator(levelName).fill(name);
        assertThat(levelBlock.nth(levelNumber + 1).locator(levelName)).hasValue(name);
        return this;
    }

    /* Нужно указывать номер уровня */
    @Step("Ввести время уровня")
    public CreateNewGamePage setLevelTime(int levelNumber, String time) {
        levelBlock.nth(levelNumber + 1).locator(levelTime).fill(time);
        assertThat(levelBlock.nth(levelNumber + 1).locator(levelTime)).hasValue(time);
        return this;
    }

    /* Нужно указывать номер уровня */
    @Step("Выбрать учитывать время уровня или нет уровня")
    public CreateNewGamePage selectTakeLevelTime(int levelNumber, TakeTime takeTime) {
        levelBlock.nth(levelNumber + 1).locator(takeTimeDropdown.getElementLocator()).selectOption(new SelectOption().setValue(takeTime.getValue()));
        assertThat(levelBlock.nth(levelNumber + 1).locator(takeTimeDropdown.getElementLocator()).locator("option:checked")).hasText(takeTime.getLabel());
        return this;
    }

    /* Метод заполняет все поля уровня. В параметрах нужно указать номер уровня */
    @Step("Добавить уровень и заполнить все поля в блоке 'Уровень'")
    public CreateNewGamePage createLevelAndFillAllFields(LevelData levelData) {

        /* Создаем новый уровень  */
        clickButonAddLevel();

        /* Получаем номер уровня  */
        int levelNumber = levelBlock.count() - 2;

        /* Выбираем тип уровня  */
        selectLevelType(levelNumber, levelData.getLevelType());

        /* Заполняем название уровня  */
        setLevelName(levelNumber, levelData.getLevelName());

        /* Заполняем время уровня  */
        setLevelTime(levelNumber, levelData.getLevelTime());

        /* Выбираем учитывать время уровня или нет  */
        selectTakeLevelTime(levelNumber, levelData.isTakeTime());
        return this;
    }

    @Step("Нажать кнопку 'Добавить вопрос'")
    public CreateNewGamePage clickButtonAddQuestion(int levelNumber) {
        int countQuestions = levelBlock.nth(levelNumber + 1).locator("//div[@class=\"assoc-panel question-block\"]").count();
        levelBlock.nth(levelNumber + 1).locator(addQuestionButton).click();
        assertThat(levelBlock.nth(levelNumber + 1).locator("//div[@class=\"assoc-panel question-block\"]")).hasCount(countQuestions + 1);
        return this;
    }


    @Step("Заполнить поле 'Вопрос' в блоке уровня")
    public CreateNewGamePage fillQuestionText(int levelNumber, String questionText) {
        levelBlock.nth(levelNumber + 1).locator(questionTextField).fill(questionText);
        assertThat(levelBlock.nth(levelNumber + 1).locator(questionTextField)).hasText(questionText);
        return this;
    }

    @Step("Нажать кнопку 'Добавить вариант ответа'")
    public CreateNewGamePage clickButtonAddAnswer(int levelNumber) {
        int countAnswers = levelBlock.nth(levelNumber + 1).locator(answerTextField).count();
        levelBlock.nth(levelNumber + 1).locator(addAnswerButton).click();
        assertThat(levelBlock.nth(levelNumber + 1).locator(answerTextField)).hasCount(countAnswers + 1);
        return this;
    }

    @Step("Заполнить поле 'Вариант ответа'")
    public CreateNewGamePage fillAnswerText(int levelNumber, int answerNumber, String answerText) {
        levelBlock.nth(levelNumber + 1).locator(answerTextField.nth(answerNumber - 1)).fill(answerText);
        assertThat(levelBlock.nth(levelNumber + 1).locator(answerTextField.nth(answerNumber - 1))).hasValue(answerText);
        return this;
    }

    @Step("Заполнить поле 'Порог прохождения'")
    public CreateNewGamePage fillCountAnswerForPassing(int levelNumber, String answerCount) {
        levelBlock.nth(levelNumber + 1).locator(countAnswerForPassingField).fill(answerCount);
        assertThat(levelBlock.nth(levelNumber + 1).locator(countAnswerForPassingField)).hasValue(answerCount);
        return this;
    }

    @Step("Нажать кнопку добавить подсказку")
    public CreateNewGamePage clickAddHintButton(int levelNumber) {
        int countHintBlock = levelBlock.nth(levelNumber + 1).locator(hintBlock).count();
        levelBlock.nth(levelNumber + 1).locator(addHintButton).click();
        assertThat(levelBlock.nth(levelNumber + 1).locator(hintBlock)).hasCount(countHintBlock + 1);
        return this;
    }

    @Step("Выбрать тип подсказки в блоке с подсказками")
    public CreateNewGamePage selectHintType(int levelNumber, HintType hintType) {
        levelBlock.nth(levelNumber + 1).locator(hintTypeDropdown.getElementLocator()).last().selectOption(new SelectOption().setValue(hintType.getValue()));
        assertThat(levelBlock.nth(levelNumber + 1).locator(hintTypeDropdown.getElementLocator()).last().locator("option:checked")).hasText(hintType.getLabel());
        return this;
    }

    @Step("Заполнить поле Время появления (мин. от начала уровня) в блоке с подсказками")
    public CreateNewGamePage fillHintTimeField(int levelNumber, String hintTime) {
        levelBlock.nth(levelNumber + 1).locator(hintTimeField).last().fill(hintTime);
        assertThat(levelBlock.nth(levelNumber + 1).locator(hintTimeField).last()).hasValue(hintTime);
        return this;
    }

    @Step("Заполнить поле Штрафное время (мин.) в блоке с подсказками")
    public CreateNewGamePage fillHintPenaltyTimeField(int levelNumber, String penaltyTime) {
        levelBlock.nth(levelNumber + 1).locator(penaltyTimeField).last().fill(penaltyTime);
        assertThat(levelBlock.nth(levelNumber + 1).locator(penaltyTimeField).last()).hasValue(penaltyTime);
        return this;
    }

    @Step("Заполнить поле Текст подсказки в блоке с подсказками")
    public CreateNewGamePage fillHintTextField(int levelNumber, String hintText) {
        levelBlock.nth(levelNumber + 1).locator(hintTextField).last().fill(hintText);
        assertThat(levelBlock.nth(levelNumber + 1).locator(hintTextField).last()).hasValue(hintText);
        return this;
    }

    @Step("Нажать кнопку 'Сохранить игру'")
    public CreateNewGamePage saveGameButtonClick() {
        saveGameButton.click();
        assertThat(saveGameNotification).isVisible();
        assertThat(unwrapLevelBlockButton.first()).isVisible();
        return this;
    }

    @Step("Развернуть все свернутые блоки с уровнями")
    public CreateNewGamePage unwrapLevelBlockButtonClick() {
        int levelsCount = unwrapLevelBlockButton.count();
        for (int i = 0; i < levelsCount; i++) {
            unwrapLevelBlockButton.nth(i).click();
            assertThat(levelBlock.nth(i + 2).locator("//div[@class=\"field-row\"]").first()).isVisible();
        }
        return this;
    }

    @Step("Добавить вопрос и заполнить все поля в блоке 'Вопрос'")
    public CreateNewGamePage addQuestionAndFillAllFields(int levelNumber, QuestionData questionData) {

        // Нажать кнопку Добавить вопрос
        clickButtonAddQuestion(levelNumber);

        // Заполнить поле Вопрос
        fillQuestionText(levelNumber, questionData.getQuestionText());

        //Получить количество вариантов ответа
        int countAnswer = questionData.getAnswers().size();

        //Добавить варианты ответа
        for (int i = 0; i < countAnswer; i++) {
            if (i == 0) {
                fillAnswerText(levelNumber, i + 1, questionData.getAnswers().get(i));
            } else {
                clickButtonAddAnswer(levelNumber);
                fillAnswerText(levelNumber, i + 1, questionData.getAnswers().get(i));
            }
        }
        // Заполнить поле Порог прохождения
        fillCountAnswerForPassing(levelNumber, questionData.getCountAnswerForPassing());
        return this;
    }

    @Step("Добавить все подсказки и заполнить у них все поля")
    public CreateNewGamePage addAllHintAndFillAllFields(int levelNumber, List<HintData> hintDataList) {
        for (HintData hintData : hintDataList) {
            clickAddHintButton(levelNumber);
            selectHintType(levelNumber, hintData.getHintType());
            fillHintTimeField(levelNumber, hintData.getHintTime());
            fillHintPenaltyTimeField(levelNumber, hintData.getPenaltyTime());
            fillHintTextField(levelNumber, hintData.getHintText());
        }
        return this;
    }

    @Step("Извлеч данные из созданной игры")
    public GameData extractDataFromGame() {
        GameData gameData = new GameData();
        int countStars = gameDifficulty.locator("//button[@class=\"assoc-star active\"]").count();
        int levelCount = collapsedLevelPanel.count();
        System.out.println("Количество уровней " + levelCount);
        gameData
                .setGameName(gameNameInputField.inputValue())
                .setGameDescription(gameDescriptionInputField.inputValue())
                .setEventData(gameEventDatePicker.inputValue())
                .setTimeToComplete(gameTimeInputField.inputValue())
                .setDifficulty(DifficultyGame.fromValue(countStars))
                .setVisibility(Visibility.fromValue(gameVisibility.getElementLocator().inputValue()));

        return gameData;
    }

    @Step("Извлеч данные из выбранного уровня")
    public LevelData extractDataFromLevelByLevelNumber(int levelNumber) {

        LevelData levelData = new LevelData();
        levelData.setLevelName(levelBlock.nth(levelNumber + 1).locator(levelName).inputValue())
                .setLevelTime(levelBlock.nth(levelNumber + 1).locator(levelTime).inputValue())
                .setLevelType(TypeLevel.fromValue(levelBlock.nth(levelNumber + 1).locator(levelTypeDropdown.getElementLocator()
                        .locator("option:checked")).inputValue()))
                .setTakeTime(TakeTime.fromValue(levelBlock.nth(levelNumber + 1).locator(takeTimeDropdown.getElementLocator()
                        .locator("option:checked")).inputValue()))
                .setQuestionData(extractDataFromQuestionByLevelNumber(levelNumber));
        // System.out.println("Отображаем levelData " + levelData);
        return levelData;
    }

    @Step("Извлеч данные из блока Уровень по всем уровням")
    public List<LevelData> extractDataFromAllLevel() {
        int levelCount = collapsedLevelPanel.count();
        List<LevelData> levelDataList = new ArrayList<>();

        for (int i = 0; i < levelCount; i++) {
            levelDataList.add(extractDataFromLevelByLevelNumber(i + 1));
        }
        // System.out.println("Отображаем levelDataList " + levelDataList);
        return levelDataList;
    }

    @Step("Извлеч данные из блока Подсказки к вопросу по номеру уровня")
    public List<HintData> extractDataFromHintByLevelNumber(int levelNumber) {
        List<HintData> hintDataList = new ArrayList<>();
        int hintCount = levelBlock.nth(levelNumber + 1).locator(hintBlock).count();
        for (int i = 0; i < hintCount; i++) {
            HintData hintData = new HintData();
            hintData
                    .setHintType(HintType.fromValue(levelBlock.nth(levelNumber + 1).locator(hintTypeDropdown.getElementLocator()).nth(i)
                            .locator("option:checked").inputValue()))
                    .setHintTime(levelBlock.nth(levelNumber + 1).locator(hintTimeField).nth(i).inputValue())
                    .setPenaltyTime(levelBlock.nth(levelNumber + 1).locator(penaltyTimeField).nth(i).inputValue())
                    .setHintText(levelBlock.nth(levelNumber + 1).locator(hintTextField).nth(i).inputValue());
            hintDataList.add(hintData);
        }
        // System.out.println("Отображаем hintDataList " + hintDataList);
        return hintDataList;
    }


    @Step("Извлеч данные из блока с вопросами")
    public QuestionData extractDataFromQuestionByLevelNumber(int levelNumber) {
        QuestionData questionData = new QuestionData();

        questionData
                .setQuestionText(levelBlock.nth(levelNumber + 1).locator(questionTextField).inputValue())
                .setAnswers(levelBlock.nth(levelNumber + 1).locator(answerTextField).all().stream()
                        .map(Locator::inputValue)
                        .toList())
                .setCountAnswerForPassing(levelBlock.nth(levelNumber + 1).locator(countAnswerForPassingField).inputValue())
                .setHintList(extractDataFromHintByLevelNumber(levelNumber));
        // System.out.println("Отображаем questionData " + questionData);
        return questionData;
    }


}
