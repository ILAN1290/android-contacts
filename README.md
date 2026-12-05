# Contacts

Учебное Android-приложение на Kotlin. В проекте реализованы главный экран, навигация между экранами, поиск музыкальных треков и экран настроек.

## Технологии и архитектура

- **Язык:** Kotlin 2.2.0.
- **UI:** Jetpack Compose, Material 3.
- **Архитектура:** разделение на слои UI, Domain и Data; MVVM.
- **Навигация:** Navigation Compose 2.7.7.
- **Асинхронная работа:** Kotlin Coroutines, `ViewModel`, `viewModelScope`, `StateFlow`.
- **Сборка:** Gradle Wrapper.

Поиск организован через `SearchViewModel`, которая вызывает `TrackSearchInteractor`. Интерактор обращается к контракту репозитория, а реализация репозитория выполняет поиск по тестовым данным.

## Требования к окружению

| Компонент | Версия |
|---|---|
| Android Studio | Narwhal 2025.1.1 Patch 1 или новее |
| JDK | 21 |
| Android Gradle Plugin | 8.11.1 |
| Gradle Wrapper | 8.13 |
| Kotlin | 2.2.0 |
| compileSdk | 36 |
| targetSdk | 34 |
| minSdk | 24 (Android 7.0) |

Также необходимо установить Android SDK Platform 36 через SDK Manager в Android Studio.

## Как получить проект

Клонируйте репозиторий и переключитесь на ветку `sprint-06`:

```bash
git clone https://github.com/ILAN1290/android-contacts.git
cd android-contacts
git switch sprint-06
```

## Открытие проекта в Android Studio

1. Запустите Android Studio.
2. Выберите **File → Open**.
3. Укажите корневую папку проекта `android-contacts` — в ней находятся `settings.gradle` и `gradlew`.
4. Дождитесь завершения Gradle Sync.
5. Проверьте, что для Gradle используется JDK 21: **File → Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK**. При необходимости выберите установленный JDK 21.
6. Убедитесь, что установлен Android SDK Platform 36.

## Сборка проекта

Сборку можно выполнить из терминала в корневой папке проекта.

**Windows (PowerShell или CMD):**

```bat
gradlew.bat clean
gradlew.bat assembleDebug
```

**macOS / Linux:**

```bash
./gradlew clean
./gradlew assembleDebug
```

После успешной сборки Debug APK будет находиться по пути:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Запуск приложения

### Через Android Studio

1. Создайте или запустите эмулятор Android с API 24 или выше либо подключите Android-устройство с включённой отладкой по USB.
2. В списке конфигураций запуска выберите `app`.
3. Выберите нужный эмулятор или подключённое устройство.
4. Нажмите **Run** (зелёная кнопка с треугольником).

После запуска откроется главный экран приложения. Перейти к поиску и настройкам можно с главного экрана.

### Установка APK из терминала

Если APK уже собран и устройство или эмулятор подключены, выполните:

**Windows:**

```bat
gradlew.bat installDebug
```

**macOS / Linux:**

```bash
./gradlew installDebug
```

## Запуск тестов

Для запуска локальных unit-тестов используйте:

**Windows:**

```bat
gradlew.bat testDebugUnitTest
```

**macOS / Linux:**

```bash
./gradlew testDebugUnitTest
```

## Основные параметры приложения

- `applicationId`: `ru.yandex.practicum.contacts`
- `namespace`: `ru.yandex.practicum.contacts`
- `minSdk`: `24`
- `targetSdk`: `34`
- `compileSdk`: `36`
