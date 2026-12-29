[README.md](https://github.com/user-attachments/files/36969303/README.md)
# pet-java-playwright

Автотесты для сайта «Мой-сбой» (`https://мойсбой.рф`) на Java 17 + Playwright + JUnit 5 + Allure.

В проекте есть:
- **UI-тесты** (`tests/ui`) — Playwright, Page Object, скриншоты при падении;
- **API-тесты** (`tests/api`) — Playwright `APIRequestContext`;
- **однократная авторизация** для UI-тестов через `storageState`;
- **Allure-отчёты**;
- **CI** через GitHub Actions.

## Требования

- JDK 17+
- Maven 3.8+
- Windows, Linux или macOS

## Первый запуск

### 1. Установить зависимости и скомпилировать проект

```powershell
mvn test-compile
```

### 2. Установить браузер Playwright

Версия Playwright задаётся в `pom.xml` (`playwright.version`). Для неё нужно один раз скачать браузер.

Windows (PowerShell) — обратите внимание на кавычки вокруг `-D`-аргументов:

```powershell
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java `
  "-Dexec.mainClass=com.microsoft.playwright.CLI" `
  "-Dexec.args=install chromium"
```

Linux/macOS:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java \
  -Dexec.mainClass=com.microsoft.playwright.CLI \
  -Dexec.args="install --with-deps chromium"
```

Если в `test.properties` выбран другой браузер (`browser.type=firefox` или `webkit`), установите его:

```powershell
# вместо chromium
"-Dexec.args=install firefox"
# или
"-Dexec.args=install webkit"
```

## Настройка

### `src/test/resources/test.properties`

Основная конфигурация (коммитится в репозиторий, без паролей):

| Ключ | Описание |
|---|---|
| `base.url` | URL тестируемого сайта |
| `user.standard` | Логин стандартного пользователя |
| `user.locked` | Логин заблокированного пользователя |
| `user.password` | Пароль |
| `browser.headless` | `true` — без окна браузера, `false` — с окном |
| `browser.type` | `chromium`, `firefox` или `webkit` |
| `browser.timeout` | Таймаут ожидания элементов, мс |
| `browser.slowMo` | Замедление действий Playwright, мс |
| `authorization.path` | Путь к файлу `storageState` для UI-авторизации |

### `local.properties` (локальные секреты)

В `test.properties` логин и пароль оставлены пустыми. Для локального запуска создайте в **корне проекта** файл `local.properties` (он указан в `.gitignore`):

```properties
user.standard=serg1
user.password=111111
browser.headless=false
```

`local.properties` загружается поверх `test.properties` и переопределяет его значения.

Если файл лежит в другом месте, укажите путь через системное свойство:

```powershell
mvn "-Dlocal.config=C:\secrets\local.properties" test
```

Приоритет значений: `local.properties` > `test.properties`.

## Запуск тестов

Все команды выполняются из корня проекта.

### Все тесты

```powershell
mvn test
```

### Только UI-тесты

```powershell
mvn "-Dtest=tests.ui.LoginTest,tests.ui.GamesTest,tests.ui.CreateGameTest" test
```

### Только API-тесты

```powershell
mvn "-Dtest=tests.api.GamesApiTest" test
```

### Один тестовый класс

```powershell
mvn "-Dtest=tests.ui.LoginTest" test
```

### Один тестовый метод

```powershell
mvn "-Dtest=tests.ui.LoginTest#successfulLogin" test
```

### Конкретный браузер или версия Playwright без правки `pom.xml`

```powershell
mvn "-Dplaywright.version=1.61.0" test
```

Если меняете версию Playwright — не забудьте установить браузер для новой версии (см. шаг 2).

> В PowerShell `-D`-аргументы нужно брать в кавычки, иначе Maven получает обрезанное значение (например, `.mainClass=...`).

## Как работает UI-авторизация

- Перед UI-тестами `UiAuthExtension` вызывает `UiAuthManager.ensureLoggedIn()`.
- Логин выполняется **один раз за запуск JVM**: открывается страница входа, вводятся данные из конфига, после редиректа на `/games` сохраняется `storageState` в `target/auth/storage-state.json`.
- Каждый тест получает новый `BrowserContext` с этим `storageState` — тесты изолированы, но уже авторизованы.
- `tests.ui.LoginTest` переопределяет `useAuthState() -> false` и стартует без сохранённой сессии, так как проверяет сам логин.
- `Playwright` и `Browser` переиспользуются на весь запуск (`PlaywrightManager`), на каждый тест создаётся только контекст и страница.

Чтобы принудительно перелогиниться, удалите `target/auth/storage-state.json` (или выполните `mvn clean test`).

## Отчёты

- Результаты Allure: `target/allure-results`
- Отчёты Surefire: `target/surefire-reports`

Открыть Allure-отчёт:

```powershell
mvn allure:serve
```

Или, если установлен Allure CLI:

```powershell
allure serve target/allure-results
```

При падении теста `ScreenshotOnFailure` автоматически прикрепляет полноэкранный скриншот к Allure-отчёту.

## Структура проекта

```text
src/test/java/
├── api/          Endpoints — пути API
├── auth/         UiAuthManager, UiAuthExtension — однократный UI-логин и storageState
├── base/         BaseTest (UI), ApiBaseTest (API), PlaywrightManager (общий браузер)
├── config/       TestConfig — загрузка test.properties и local.properties
├── data/         Тестовые данные: модели, фабрики, enum'ы
├── elements/     Обёртки над Locator (ButtonElement, DropdownElement и т.д.)
├── pages/        Page Object'ы: LoginPage, GamesPage, CreateNewGamePage
├── tests/
│   ├── api/      API-тесты
│   └── ui/       UI-тесты
└── utils/        ScreenshotOnFailure, DataExtractor
```

## CI (GitHub Actions)

Workflow находится в `.github/workflows/test.yml` и запускается при `push`/`pull_request` в `master`/`main`, а также вручную (`workflow_dispatch`).

Что делает workflow:
1. Ставит Java 17 и кеширует Maven.
2. Устанавливает Chromium с системными зависимостями.
3. Создаёт `local.properties` из секретов GitHub (`APP_USER`, `APP_PASSWORD`), включает headless-режим.
4. Запускает `mvn -B test`.
5. Загружает `target/allure-results` как артефакт.

Для работы CI в настройках репозитория нужно добавить secrets:
- `APP_USER` — логин тестового пользователя;
- `APP_PASSWORD` — пароль.

## Troubleshooting

- **`TimeoutError: navigating to ... waiting until "load"`** — сайт долго грузит внешние ресурсы (например, Яндекс.Метрику). В проекте навигация выполняется с `waitUntil = DOMCONTENTLOADED` и увеличенным таймаутом; при нестабильной сети проверьте доступность сайта/VPN.
- **Пустые логин/пароль** — проверьте, что создан `local.properties` или задан `-Dlocal.config=...`.
- **`Executable doesn't exist ...`** — не установлен браузер для текущей версии Playwright; выполните команду установки из шага 2.
- **PowerShell и `-D...`** — аргументы с `-D` всегда заключайте в кавычки.
