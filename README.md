# HebrewGlot UI tests

Автотесты на регистрацию и логин для сайта https://hebrewglot.com
Java + Selenium + TestNG, сделано по примеру наших проектов с курса (ilCarro, PhoneBook).

## Как запустить

1. Скопировать `src/test/properties/base.properties.example` в `base.properties` и вписать туда свои email и пароль
2. В IntelliJ: правой кнопкой на `src/test/resources/testng.xml` и Run
3. Или из терминала: `./gradlew qa` (все тесты), `./gradlew smoke` (только smoke)

## Важно

Позитивный тест регистрации создает настоящий аккаунт, поэтому его лучше не гонять по кругу. Регистрирую только на свою почту.
