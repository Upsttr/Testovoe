# TestTask

Автотесты для проверки создания и удаления пользователей через API и UI.

## Инструкция по запуску

```bash
./gradlew test
```

На Windows:

```bash
.\gradlew.bat test
```

```bash
.\gradlew.bat compileTestJava
```

## Создано

- `src/test/java/org/example/UserTest.java` - основной E2E-тест создания и удаления пользователя.
- `src/test/java/org/example/UserParameterizedTest.java` - параметризованный тест создания пользователя с разными данными.
- `src/test/java/org/example/dto/UserRequest.java` - DTO для запроса создания пользователя.
- `src/test/java/org/example/pages/AdminUsersPage.java` - Page Object страницы администрирования пользователей.
- `src/test/java/org/example/steps/UserSteps.java` - шаги по созданию пользователей.
- `ANSWERS.md` - ответы на теоретические вопросы.
- `REVIEW.md` - ревью исходного кода из задания.

## Задание 4

Выбран вариант B: параметризация теста.

В параметризованном тесте используются два набора данных:

- валидный пользователь;
- пользователь с невалидным email.
