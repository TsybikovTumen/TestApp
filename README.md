# TestApp

Android-приложение на Kotlin для просмотра публикаций из [JSONPlaceholder](https://jsonplaceholder.typicode.com/posts). Главный экран показывает карточки в две колонки. Нажатие на карточку открывает полный текст, а стрелка назад или системная кнопка возвращает к прежней позиции в списке.

## Запуск в Android Studio

1. Склонируйте репозиторий и откройте каталог `TestApp` в Android Studio.

   ```bash
   git clone https://github.com/TsybikovTumen/TestApp.git
   ```

2. В **SDK Manager** установите **Android SDK Platform 37**. Для Gradle проект использует **JDK 25**.
3. Дождитесь синхронизации Gradle. Выберите эмулятор или подключённое устройство с **Android 7.0 (API 24)** или новее.
4. Запустите конфигурацию **app**. Для загрузки публикаций нужен доступ к интернету. При ошибке нажмите **«Повторить»**.

## Сборка из терминала

Из корня проекта соберите отладочный APK и запустите модульные тесты с помощью Gradle Wrapper.

```bash
./gradlew :app:assembleDebug :app:testDebugUnitTest
```

APK появится в `app/build/outputs/apk/debug/app-debug.apk`. Чтобы установить его на запущенный эмулятор или подключённое устройство, выполните `./gradlew :app:installDebug`. В Windows используйте `gradlew.bat` вместо `./gradlew`.

## Как устроено приложение

- **Интерфейс** построен на Jetpack Compose и Material 3. Переходами между списком и деталями управляет [Navigation 3](app/src/main/java/com/example/testapp/ui/AppNavigation.kt).
- **Данные** загружаются через Retrofit и Gson. [PostsApi](app/src/main/java/com/example/testapp/data/network/PostsApi.kt) запрашивает список через `GET /posts`, а выбранную публикацию через `GET /posts/{id}`.
- **Состояние экрана** хранится во ViewModel. Корутины выполняют запросы, а Compose получает состояние загрузки, результата или ошибки через `StateFlow`.
