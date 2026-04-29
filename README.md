# TestTask

Автотесты для проверки создания и удаления пользователей через API и UI.

## Инструкция по запуску

Откройте терминал в корне проекта и выполните команду.

Для Windows:

```powershell
.\gradlew.bat test
```

Для Linux/macOS:

```bash
./gradlew test
```

Для запуска нужен доступный стенд приложения. По умолчанию используется `http://localhost:8080`.

Запуск с указанием адреса стенда:

```powershell
.\gradlew.bat test -DbaseUrl=http://localhost:8080
```

Если стенд приложения не запущен, тесты с API/UI-запросами упадут с ошибкой подключения. Для проверки компиляции тестового кода можно выполнить:

```powershell
.\gradlew.bat compileTestJava
```

## Структура проекта

- `src/test/java/org/example/BaseTest.java` - базовая настройка браузера и API-клиента.
- `src/test/java/org/example/UserTest.java` - основной E2E-тест создания и удаления пользователя.
- `src/test/java/org/example/UserParameterizedTest.java` - параметризованный тест создания пользователя с разными данными.
- `src/test/java/org/example/client/UserApiClient.java` - REST-клиент для работы с пользователями.
- `src/test/java/org/example/dto/UserRequest.java` - DTO для запроса создания пользователя.
- `src/test/java/org/example/pages/AdminUsersPage.java` - Page Object страницы администрирования пользователей.
- `src/test/java/org/example/steps/UserSteps.java` - фабрика тестовых пользователей.
- `ANSWERS.md` - ответы на теоретические вопросы.
- `REVIEW.md` - ревью исходного кода из задания.

## Задание 4

Выбран вариант B: параметризация теста.

Результат находится в:

- `src/test/java/org/example/UserParameterizedTest.java` - параметризованный тест создания пользователя;
- `src/test/java/org/example/steps/UserSteps.java` - фабрика тестовых пользователей;
- `ANSWERS.md` - ответ о том, как получать тестовые данные в реальном проекте.

В параметризованном тесте используются два набора данных:

- валидный пользователь;
- пользователь с невалидным email.
