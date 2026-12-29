package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;
import elements.ButtonElement;
import elements.DropdownElement;
import elements.LinkElement;
import elements.InputFieldElement;
import io.qameta.allure.Step;
import utils.DataExtractor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class GamesPage {
    private final Page page;
    private final List<LinkElement> linkList = new ArrayList<>();
    private final List<ButtonElement> buttonList = new ArrayList<>();
    private final Locator gameTitles;
    private final InputFieldElement searchField;
    private final Locator allGamesTitle;
    private final Locator listAllGamesTitle;
    private final DropdownElement difficultDropdown;
    private final DropdownElement sortingDropdown;


    public GamesPage(Page page) {

        this.page = page;

        /* Текст 'Все игры' */
        this.allGamesTitle = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Все игры"));

        /* Текст 'Список всех созданных игр' */
        this.listAllGamesTitle = page.getByText("Список всех созданных игр");

        /* Элементы названия игр */
        this.gameTitles = page.locator("//li[@role=\"link\"]");

        /* Элемент поле поиска */
        this.searchField = new InputFieldElement("Поиск",
                page.locator("//label[@class=\"field assoc-search-field\"]")
        );

        /* Выпадающий список 'Сложность' */
        this.difficultDropdown = new DropdownElement("Сложность",
                page.getByText("СложностьВсе★★★★★★★★★★★★★★★")
        );

        /* Выпадающий список 'Сортировка' */
        this.sortingDropdown = new DropdownElement("Сортировка",
                page.getByText("СортировкаПо датеПо названиюПо сложности")
        );

        /* Элементы ссылки */
        this.linkList.addAll(List.of(
                        new LinkElement(page.getByRole(
                                AriaRole.LINK,
                                new Page.GetByRoleOptions().setName("Игры")
                        ), "/games", "Игры"),


                        new LinkElement(page.getByRole(
                                AriaRole.LINK,
                                new Page.GetByRoleOptions().setName("Команды")
                        ), "/teams", "Команды"),


                        new LinkElement(page.getByRole(
                                AriaRole.LINK,
                                new Page.GetByRoleOptions().setName("SE")
                        ), "/profile", "SE\n" +
                                "serg1")
                )
        );


        /* Элементы buttons */
        this.buttonList.addAll(List.of(
                        new ButtonElement(
                                "Все игры",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Все игры")),
                                "Все игры"
                        ),
                        new ButtonElement(
                                "Создать игру",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Создать игру")),
                                "Создать игру"
                        ),
                        new ButtonElement(
                                "Мои игры",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Мои игры")),
                                "Мои игры"
                        ),
                        new ButtonElement(
                                "Зарегистрирован на игры",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Зарегистрирован на игры")),
                                "Зарегистрирован на игры"
                        ),
                        new ButtonElement(
                                "Приглашения в команды",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Приглашения в команды:")),
                                "\uD83D\uDD14"
                        ),
                        new ButtonElement(
                                "Выйти",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Выйти")),
                                "Выйти"
                        ),
                        new ButtonElement(
                                "Редактировать",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Редактировать")),
                                "Редактировать"
                        ),
                        new ButtonElement(
                                "Удалить",
                                page.getByRole(AriaRole.BUTTON,
                                        new Page.GetByRoleOptions().setName("Удалить")),
                                "Удалить"
                        )
                )
        );
    }

    @Step("Проверить Url = /games")
    public GamesPage assertUrl() {
        page.waitForURL(url -> url.contains("/games"));
        assertThat(page).hasURL("https://xn--90apbjkct.xn--p1ai/games");
        return this;
    }

    @Step("Проверить видимость ссылок на странице с играми")
    public GamesPage assertVisibilityLinks() {
        linkList.forEach(el ->
                assertThat(el.getLocator().first()).isVisible());
        return this;
    }

    @Step("Проверить видимость кнопок на странице с играми")
    public GamesPage assertVisibilityButtons() {
        buttonList.forEach(el ->
                assertThat(el.getLocator().first()).isVisible()
        );
        return this;
    }

    @Step("Проверить видимость созданных игр и их атрибутов на странице с играми")
    public GamesPage assertVisibilityGamesTitle() {

        gameTitles.all().forEach(el ->
                assertAll("Проверка видимости элементов названия игр",
                        () -> assertTrue(el.isVisible()),
                        () -> assertTrue(el.locator("//span[@class=\"assoc-game-title\"]").isVisible()),
                        () -> assertTrue(el.locator("//span[@class=\"assoc-game-meta\"]/span[1]").isVisible()),
                        () -> assertTrue(el.locator("//span[@class=\"assoc-game-meta\"]/span[2]").isVisible()),
                        () -> assertTrue(el.locator("//span[@class=\"assoc-game-meta\"]/span[1]").isVisible())
                )
        );
        return this;
    }

    @Step("Проверить видимость элементов фильтрации")
    public GamesPage assertVisibilityFilterElements() {
        assertAll("Проверка видимости элементов фильтрации",
                () -> assertTrue(searchField.getNameTextLocator().isVisible(),
                        "Название поля ввода '" + searchField.getName() + "' не видно"),
                () -> assertTrue(difficultDropdown.getElementLocator().isVisible(),
                        "Поле ввода '" + difficultDropdown.getName() + "' не видно"),
                () -> assertTrue(sortingDropdown.getElementLocator().isVisible(),
                        "Поле ввода '" + sortingDropdown.getName() + "' не видно")
        );
        return this;
    }

    @Step("Проверить видимость элементов 'Все игры' и 'Список всех созданных игр'")
    public GamesPage assertVisibilityOthersElements() {
        assertAll("Проверка видимости элементов 'Все игры' и 'Список всех созданных игр'",
                () -> assertTrue(allGamesTitle.isVisible(),
                        "Текст 'Все игры' не виден"),
                () -> assertTrue(listAllGamesTitle.isVisible(),
                        "Текст 'Список всех созданных игр' не виден")
        );
        return this;
    }

    @Step("Проверить соответствие текста элементов с типом ссылки")
    public void assertComplianceTextLinkElements() {
        linkList.forEach(el ->
                assertThat(el.getLocator()).hasText(el.getName(),
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true))
        );
    }

    @Step("Проверить соответствие текста элементов с типом button")
    public void assertComplianceTextButtonElements() {
        buttonList.forEach(el ->
                assertThat(el.getLocator().first()).hasText(el.getButtonText(),
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true))
        );
    }

    @Step("Проверить соответствие текста элементов фильтрации и сортировки")
    public void assertComplianceTextFiltrationElements() {
        assertAll("Проверка соответствия текста элементов фильтрации и сортировки",
                () -> assertThat(searchField.getNameTextLocator()).hasText(searchField.getName(),
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true)),
                () -> assertThat(difficultDropdown.getNameTextLocator()).hasText(difficultDropdown.getName(),
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true)),
                () -> assertThat(sortingDropdown.getNameTextLocator()).hasText(sortingDropdown.getName(),
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true))
        );
    }

    @Step("Проверить соответствие текста элементов 'Все игры' и 'Список всех созданных игр'")
    public void assertComplianceTextOthersElements() {
        assertAll("Проверка соответствия текста элементов 'Все игры' и 'Список всех созданных игр'",
                () -> assertThat(allGamesTitle).hasText("Все игры",
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true)),
                () -> assertThat(listAllGamesTitle).hasText("Список всех созданных игр",
                        new LocatorAssertions.HasTextOptions().setUseInnerText(true))
        );
    }

    @Step("Проверить элементы выпадающего списка 'Сложность'")
    public void assertChildElementsDropdownDifficult(String[] expected) {
        assertThat(difficultDropdown.getDropdownChildElements()).hasText(expected);

    }

    @Step("Проверить элементы выпадающего списка 'Сортировка'")
    public void assertChildElementsDropdownSorting(String[] expected) {
        assertThat(sortingDropdown.getDropdownChildElements()).hasText(expected);

    }

    @Step("Ввести текст в поле поиска")
    public GamesPage fillSearchField(String expectedText) {
        searchField.getFildLocator().fill(expectedText);
        return this;
    }

    @Step("Проверить, что на странице с играми отображаются только игры, содержащие текст {expectedText}")
    public GamesPage assertOnlyGamesContainingText(String expectedText) {
        assertThat(gameTitles.first()).isVisible();
        assertThat(gameTitles).containsText(expectedText);
        return this;
    }

    @Step("Выбрать сложность из выпадающего списка")
    public GamesPage selectDifficult(String selectedValue) {
        difficultDropdown.getElementLocator().selectOption(new SelectOption().setValue(selectedValue));
        return this;
    }

    @Step("Проверить, что на странице с играми отображаются только игры, имеющие сложность {expectedValue}")
    public GamesPage assertOnlyGamesHasExpectedDifficult(String expectedValue) {
        if (gameTitles.first().isVisible()) {
            int elementCount = gameTitles.locator("xpath=./div/span[2]/span[3]/span").count();
            for (int i = 0; i < elementCount; i++) {
                assertThat(gameTitles.locator("xpath=./div/span[2]/span[3]/span").nth(i)).hasText(expectedValue);
            }
        } else {
            assertThat(page.locator("//div[@class=\"empty-state\"]")).isVisible();
            assertThat(page.locator("//div[@class=\"empty-state\"]")).hasText("Игр не найдено.");
        }
        return this;
    }

    @Step("Выбрать сортировку по {value}")
    public GamesPage selectSorting(String value) {
        sortingDropdown.getElementLocator().selectOption(new SelectOption().setValue(value));
        return this;
    }

    @Step("Проверить сортировку списка игр по дате")
    public void assertSortingGamesByDate() {
        assertThat(gameTitles.first()).isVisible();

        List<String> dateTexts = gameTitles.locator("xpath=./div/span[2]/span[1]").allInnerTexts();
        List<LocalDate> dates = dateTexts.stream().map(DataExtractor::extractDate).toList();
        List<LocalDate> sortedDesc = dates.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        assertEquals(sortedDesc, dates, "Игры должны быть отсортированы по дате (сначала новые)");
    }

    @Step("Проверить сортировку списка игр по названию")
    public void assertSortingGamesByName() {
        assertThat(gameTitles.first()).isVisible();

        List<String> gamesName = gameTitles.locator("xpath=.//span[@class=\"assoc-game-title\"]").allInnerTexts();
        List<String> sortedAsc = gamesName.stream()
                .sorted(Comparator.naturalOrder())
                .toList();

        assertEquals(sortedAsc, gamesName, "Игры должны быть отсортированы по названию");
    }

    @Step("Проверить сортировку списка игр по сложности")
    public void assertSortingGamesByDifficult() {
        assertThat(gameTitles.first()).isVisible();

        List<String> gamesDifficult = gameTitles.locator("xpath=./div/span[2]/span[3]/span").allInnerTexts();
        List<String> sortedAsc = gamesDifficult.stream()
                .sorted(Comparator.naturalOrder())
                .toList();

        assertEquals(sortedAsc, gamesDifficult, "Игры должны быть отсортированы по названию");
    }

    @Step("Перейти в раздел 'Создать игру'")
    public CreateNewGamePage openCreateGamePage() {
        buttonList.get(1).getLocator().click();
        return new CreateNewGamePage(page);
    }


    @Step("Перейти в режим редактирования игры по названию")
    public CreateNewGamePage openEditModeByGameName(String gameName) {
        Locator gameCard = page.locator("li.assoc-game")
                .filter(new Locator.FilterOptions().setHasText(gameName));
        gameCard.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Редактировать")).first().click();
        return new CreateNewGamePage(page);
    }
}
