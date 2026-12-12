# My Mod — мод для Minecraft 1.20.1 (Forge)

## Что делает
- **Звёздный кристалл** (`/give @p mymod:star_crystal`) — предмет редкости EPIC.
  При использовании (ПКМ) даёт эффект «Лунная сила II» на 30 секунд и расходуется.
- **Эффект «Лунная сила»** — лечит сущность каждые 25 тиков (как регенерация,
  но сильнее с уровнем) и каждые 5 секунд даёт короткий эффект «Сила».

## Структура
```
mod/
├── build.gradle                # конфиг Gradle + ForgeGradle
├── settings.gradle
└── src/main/
    ├── java/ru/example/mymod/
    │   ├── MyMod.java          # главный класс, реестры предметов и эффектов
    │   ├── StarCrystalItem.java
    │   └── LunarPowerEffect.java
    └── resources/
        ├── META-INF/mods.toml  # метаданные мода
        └── assets/mymod/       # модель, текстура, переводы (ru/en)
```

## Сборка
```bash
cd mod
gradle wrapper --gradle-version 8.1.1   # если нет gradle
./gradlew build                          # jar появится в build/libs/
./gradlew runClient                      # запуск клиента для теста
```

## Установка готового jar
Положите `mymod-1.20.1-1.0.0.jar` из `build/libs/` в папку `.minecraft/mods`
(нужен установленный Forge 1.20.1).
