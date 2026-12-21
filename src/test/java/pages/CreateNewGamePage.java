package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import data.enums.TakeTime;
import data.enums.TypeLevel;
import elements.ButtonElement;
import elements.DropdownElement;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CreateNewGamePage {

    private final Page page;

    /* Заголовок "Создание новой игры" */
    private final Locator createNewGameTitle;

    /* Поле ввода "Название игры" */
    private final Locator gameNameInputField;

    /* Поле ввода "Описание игры" */
    private final Locator gameDescriptionInputField;

    /* Дата-пикер "Дата проведения" */
    private final Locator gameEventDatePicker;

    /* Поле ввода "Время на прохождение(мин)" */
    private final Locator gameTime;

    /* Выбор сложности */
    private final Locator gameDifficulty;

    /* Выпадающий список "Видимость" */
    private final DropdownElement gameVisibility;

    /* Кнопка "Добавить уровень */
    private final ButtonElement addLevelButton;

    /* Блок уровня (может быть несколько) */
    private final Locator levelBlock;

    /* Название уровня */
    private final Locator levelName;

    /* Время уровня */
    private final Locator levelTime;

    /* Выпадающий список "Тип уровня" */
    private final DropdownElement levelTypeDropdown;

    /* Выпадающий список "Учитывать время уровня" */
    private final DropdownElement takeTimeDropdown;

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

    }


    @Step("Проверить, что открыт раздел 'Создать игру'")
    public CreateNewGamePage assertOpenedCreateGame() {
        assertThat(createNewGameTitle).containsText("Создание новой игры");
        return this;
    }

    @Step("Ввести название игры")
    public void setGameName(String name) {
        gameNameInputField.fill(name);
    }

    @Step("Ввести описание игры")
    public void setGameDescription(String description) {
        gameDescriptionInputField.fill(description);
    }

    @Step("Выбрать дату проведения игры")
    public void selectGameDate(String date) {
        gameEventDatePicker.fill(date);
    }

    @Step("Установить время на прохождения игры")
    public void setGameTime(String minutes) {
        gameTime.fill(minutes);
    }

    @Step("Выбрать сложность игры")
    public void selectDifficultyGame(int difficulty) {
        gameDifficulty.nth(difficulty - 1).click();
    }

    @Step("Выбрать видимость игры")
    public void selectVisibilityGame(String visibility) {
        gameVisibility.getElementLocator().selectOption(new SelectOption().setValue(visibility));

    }

    @Step("Нажимаем кнопку 'Добавить уровень'")
    public void clickButonAddLevel() {
        int countBlocks = levelBlock.count();
        addLevelButton.getLocator().click();
        assertThat(levelBlock).hasCount(countBlocks + 1);
    }


    /* Нужно указывать номер уровня */
    @Step("Ввести название уровня")
    public void setLevelName(int levelNumber, String name) {
        levelBlock.nth(levelNumber + 1).locator(levelName).fill(name);
    }

    /* Нужно указывать номер уровня */
    @Step("Ввести время уровня")
    public void setLevelTime(int levelNumber, String time) {
        levelBlock.nth(levelNumber + 1).locator(levelTime).fill(time);
    }

    /* Нужно указывать номер уровня */
    @Step("Выбрать тип уровня")
    public void selectLevelType(int levelNumber, TypeLevel typeLevel) {
        Locator block = levelBlock.nth(levelNumber + 1);
        Locator select = block.locator("label:has-text('Тип уровня') select");
        select.selectOption(new SelectOption().setValue(typeLevel.getValue()));
        assertThat(select.locator("option:checked")).hasText(typeLevel.getLabel());
    }

    /* Нужно указывать номер уровня */
    @Step("Выбрать учитывать время уровня или нет уровня")
    public void selectTakeLevelTime(int levelNumber, TakeTime takeTime) {
        levelBlock.nth(levelNumber + 1).locator(takeTimeDropdown.getElementLocator()).selectOption(new SelectOption().setValue(takeTime.getValue()));
    }

}
