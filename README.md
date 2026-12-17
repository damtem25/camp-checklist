# В поход

Чек-лист для прогулки к Лесному озеру на Kotlin и Jetpack Compose. Нажмите на название дела, чтобы открыть подробности, или на флажок, чтобы изменить статус. Каждая добавленная бутылка увеличивает запас воды на 500 мл. В справочнике собраны девять предметов с подсказками.

## Запуск

Клонируйте репозиторий или распакуйте ZIP из меню Code. Откройте в Android Studio папку с settings.gradle и дождитесь синхронизации. Нужны JDK 17, Android SDK Platform 35 и Build Tools 34.0.0. Для запуска выберите модуль app и устройство с API 24 или выше.

В PowerShell из корня проекта выполните `.\gradlew.bat assembleDebug testDebugUnitTest`. На Linux и macOS используйте `./gradlew assembleDebug testDebugUnitTest`. При первой сборке нужен интернет.

## Где искать решения

| № | Задание | Файлы |
|---|---|---|
| 1 | Справочник с прокруткой | [Equipment.kt](app/src/main/java/com/example/todolist/presentation/ui/screen/Equipment.kt) |
| 2 | Палитра, типографика, формы | [Тема](app/src/main/java/com/example/todolist/ui/theme) и [шрифты](app/src/main/res/font) |
| 3 | События Activity | [MainActivity.kt](app/src/main/java/com/example/todolist/MainActivity.kt), фильтр Logcat `tag:CampActivity` |
| 4 | Счётчик воды | [WaterViewModel.kt](app/src/main/java/com/example/todolist/presentation/viewmodel/WaterViewModel.kt) и [WaterPanel](app/src/main/java/com/example/todolist/presentation/ui/component/TripHeader.kt) |
| 5 | Переходы между экранами | [CampNav.kt](app/src/main/java/com/example/todolist/navigation/CampNav.kt) |
| 6 | Один или два столбца | [PackScreens.kt](app/src/main/java/com/example/todolist/presentation/ui/screen/PackScreens.kt) |
| 7 | Задачи перед выходом | [JSON](app/src/main/assets/todos.json), [Data](app/src/main/java/com/example/todolist/data), [Domain](app/src/main/java/com/example/todolist/domain), [Presentation](app/src/main/java/com/example/todolist/presentation) |
| 8 | Тестирование | [Модульные тесты](app/src/test/java/com/example/todolist/PackRulesTest.kt) и [Compose и Activity](app/src/test/java/com/example/todolist/CampUiTest.kt) |

## Проверка

Отчёт JUnit находится в app/build/reports/tests/testDebugUnitTest/index.html, снимки интерфейса в app/build/screens, APK в app/build/outputs/apk/debug. Тесты Robolectric используют API 34 и не требуют подключения телефона.

Изменения флажков хранятся в памяти репозитория. При новом запуске процесса исходные значения читаются из JSON. Количество бутылок хранится в SavedStateHandle. Шрифт Manrope распространяется по [лицензии OFL](OFL.txt).
