# Киногид

Учебное Android-приложение для знакомства с фильмами: три экрана с нижним меню, анимации и тесты.

<img src="docs/screenshots/filters.png" width="220"> <img src="docs/screenshots/movies.png" width="220"> <img src="docs/screenshots/details.png" width="220">

## Возможности

- Нижнее меню с тремя экранами: «Подборки», «Фильмы», «О фильме»
- Навигация между экранами через Navigation Component
- Экран «О фильме» на MotionLayout: по нажатию постер увеличивается, а описание плавно появляется
- Экран «Фильмы» с эффектом Shimmer: до появления содержимого показываются мерцающие заглушки карточек
- Модель фильма и фильтрация списка по рейтингу и жанру, покрытая Unit-тестами

## Технологии

- Kotlin
- Android SDK: minSdk 29, targetSdk 35, compileSdk 36
- ViewBinding
- Navigation Component
- Material Components (BottomNavigationView)
- MotionLayout (ConstraintLayout)
- Shimmer (Facebook)
- JUnit 4 и Espresso

## Запуск

1. Склонируйте репозиторий: `git clone https://github.com/WorldOfBatle/Homework-17-Kotlin-Panchenko-ES.git`
2. Откройте папку проекта в Android Studio и дождитесь синхронизации Gradle.
3. Выберите эмулятор или устройство и нажмите Run.

API-ключи приложению не нужны: внешние сервисы не используются, поэтому `local.properties` настраивать не требуется.

## Структура проекта
 - app/src/main — код и ресурсы приложения
 - app/src/test — Unit-тесты (JUnit)
 - app/src/androidTest — инструментальные тесты (Espresso)
 - docs/screenshots — скриншоты для README

## Тесты
 - Unit - `MovieFilterTest` - Фильтрация и сортировка по рейтингу, пустой результат, ошибка при неверном рейтинге, фильтр по жанру без учёта регистра (4 теста)
 - Espresso - `NavigationTest` - Открытие экранов «О фильме» и «Подборки» через нижнее меню (2 теста)

Запуск Unit-тестов: `./gradlew test`. Запуск Espresso-тестов (нужен эмулятор или устройство): `./gradlew connectedAndroidTest`.

## Ограничения

- Данные на экранах являются заглушками, реальных фильмов и сетевых запросов в приложении нет.
- Shimmer только имитирует загрузку: содержимое появляется по таймеру, а не после получения данных.
- Фильтрация `MovieFilter` реализована и протестирована, но пока не подключена к интерфейсу.