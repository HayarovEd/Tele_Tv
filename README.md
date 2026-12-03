# Tele_Tv

**Tele_Tv** — это современное многомодульное Android-приложение, разработанное для работы как на **смартфонах и планшетах (Mobile)**, так и на **Android TV**. Проект построен с использованием **Jetpack Compose**, **Kotlin** и чистой модульной архитектуры для обеспечения высокой масштабируемости и удобства поддержки.

---

## 🏗️ Архитектура и структура модулей

Проект разделен на логические и платформо-специфичные модули:

### Базовые и доменные модули
* **`[:domain]`**: Чистый Kotlin-модуль, содержащий бизнес-логику, сценарии использования (Use Cases), доменные модели и интерфейсы репозиториев.
* **`[:data]`**: Слой данных, реализующий репозитории, локальное хранилище (Room, DataStore) и сетевые запросы (Ktor).
* **`[:resources]`**: Общие дизайнерские ресурсы, темы, палитра цветов и строковые ресурсы.
* **`[:base_module]`**: Вспомогательные утилиты, расширения и базовые архитектурные компоненты.

### Модули фич (Features)
* **`[:channels]` / `[:channels_mobile]`**: Управление и просмотр каналов для TV и мобильных устройств.
* **`[:login]` / `[:login_mobile]`**: Авторизация и аутентификация пользователей.
* **`[:player]`**: Продвинутый модуль воспроизведения медиа на базе **AndroidX Media3 (ExoPlayer)** и расширений Nextlib.
* **`[:radio]`**: Прослушивание радиостанций.
* **`[:splash_screen]`**: Экран-заставка при запуске приложения.

### Точки входа (Приложения)
* **`[:app]`**: Основной модуль приложения.
* **`[:app_mobile]`**: Вариант приложения, оптимизированный под мобильные устройства.
* **`[:app_tv]`**: Вариант приложения, оптимизированный под Android TV (с использованием AndroidX TV Compose).
* **`[:ptk]` / `[:ptk_tv]`**: Дополнительные специализированные варианты приложений для мобильных устройств и ТВ.

---

## 🛠️ Технологический стек

* **Язык**: [Kotlin](https://kotlinlang.org/) (`v2.3.10`)
* **UI-фреймворки**: 
  * [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3 для мобильных)
  * [AndroidX TV Compose](https://developer.android.com/jetpack/androidx/releases/tv) (`androidx.tv:tv-material`, `androidx.tv:tv-foundation`) для Android TV.
* **Внедрение зависимостей (DI)**: [Koin](https://insert-koin.io/) (`v4.1.1`)
* **Сеть**: [Ktor Client](https://ktor.io/) (`v3.4.1`) с поддержкой content negotiation и kotlinx-serialization.
* **Локальное хранилище**: 
  * [Room Database](https://developer.android.com/jetpack/androidx/releases/room) (`v2.8.4`)
  * [Jetpack DataStore Preferences](https://developer.android.com/jetpack/androidx/releases/datastore) (`v1.2.0`)
* **Медиаплеер**: [AndroidX Media3 ExoPlayer](https://developer.android.com/media/media3) (`v1.9.2`) + расширения Nextlib (`v1.9.1`) и визуализатор аудио.
* **Загрузка изображений**: [Coil](https://coil-kt.github.io/coil/) (`v2.7.0`) с поддержкой SVG.
* **Навигация**: [Jetpack Navigation Compose](https://developer.android.com/guide/navigation/navigation-getting-started) (`v2.9.7`)
* **Асинхронность**: Kotlin Coroutines & Flow (`v1.10.2`)

---

## 📱 Системные требования

* **Android Studio**: Рекомендуется версия Jellyfish или новее.
* **Gradle**: `v8.13.1` (AGP `8.13.1`)
* **Минимальная версия SDK**: 24 (Android 7.0+)
* **Целевая версия SDK**: 36 (Android 15/16+)
* **JDK**: Java 11 / 17

---

## 🚀 Начало работы

1. **Клонируйте репозиторий**:
   ```bash
   git clone <repository-url>
   ```
2. **Откройте проект в Android Studio**:
   Откройте корневую папку проекта `Tele_Tv`.
3. **Выполните синхронизацию Gradle**:
   Дождитесь окончания загрузки зависимостей и индексации проекта.
4. **Запуск приложения**:
   Выберите нужную конфигурацию запуска (например, `:app_mobile` или `:app_tv`) в Android Studio и запустите проект на эмуляторе или реальном устройстве.

---

## 📄 Лицензия

Проект является частным / проприетарным.
