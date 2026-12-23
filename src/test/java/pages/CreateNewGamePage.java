package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import data.LevelData;
import data.QuestionData;
import data.enums.TakeTime;
import data.enums.TypeLevel;
import data.enums.Visibility;
import elements.ButtonElement;
import elements.DropdownElement;
import io.qameta.allure.Step;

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
    private final Locator gameTime;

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

    public CreateNewGamePage(Page page) {
        this.page = page;

        this.createNewGameTitle = page.locator("h2");
        this.gameNameInputField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Название игры *"));
        this.gameDescriptionInputField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Описание игры"));
        this.gameEventDatePicker = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Дата проведения"));
        this.gameTime = page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Время на прохождение (мин.)"));
        this.gameDifficulty = page.locator("form.assoc-form .assoc-stars button.assoc-star");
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
    public CreateNewGamePage setGameTime(String minutes) {
        gameTime.fill(minutes);
        assertThat(gameTime).hasValue(minutes);
        return this;
    }

    @Step("Выбрать сложность игры")
    public CreateNewGamePage selectDifficultyGame(int difficulty) {
        gameDifficulty.nth(difficulty - 1).click();
        assertThat(gameDifficulty.nth(difficulty - 1)).hasClass("assoc-star active");
        return this;
    }

    @Step("Выбрать видимость игры")
    public CreateNewGamePage selectVisibilityGame(Visibility visibility) {
        gameVisibility.getElementLocator().selectOption(new SelectOption().setValue(visibility.getValue()));
        assertThat(gameVisibility.getElementLocator().locator("option:checked")).hasText(visibility.getLabel());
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

    @Step("Добавить вопрос и заполнить все поля в блоке 'Вопрос'")
    public CreateNewGamePage addQuestionAndFillAllFields(int levelNumber, QuestionData questionData) {
        int countAnswer = questionData.getAnswers().size();
        fillQuestionText(levelNumber, questionData.getQuestionText());
        for (int i = 0; i < countAnswer; i++) {
            if (i == 0) {
                fillAnswerText(levelNumber, i + 1, questionData.getAnswers().get(i));
            } else {
                clickButtonAddAnswer(levelNumber);
                fillAnswerText(levelNumber, i + 1, questionData.getAnswers().get(i));
            }
        }
        fillCountAnswerForPassing(levelNumber, questionData.getCountAnswerForPassing());

        return this;
    }

}
