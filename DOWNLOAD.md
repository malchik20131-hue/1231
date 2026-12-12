# Pulse Mod — как скачать и установить

Готовый файл мода: **`pulsemod-1.0.0.jar`** (лежит в корне репозитория, копия — в `fabric-mod/build/libs/`).

SHA-256: `644f012256b11bbace0aa7fc651dcf8e4269c601249e0938ce86f7927639b073`

---

## Способ 1 — просто взять готовый jar

1. Открой этот репозиторий (ветка `master`) и скачай файл **`pulsemod-1.0.0.jar`**.
   - В GitHub Desktop / IDE: сделай pull и забери файл из рабочей копии.
   - Через git: `git clone <адрес репозитория>` → файл будет в корне.
2. Запусти один раз Minecraft с профилем **Fabric 1.21.11**, чтобы создалась папка `.minecraft`.
3. Положи `pulsemod-1.0.0.jar` в папку **`.minecraft/mods`**:
   - Windows: `%APPDATA%\.minecraft\mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
   - Linux: `~/.minecraft/mods`
4. Туда же положи **Fabric API** для 1.21.x (обязательно!) — это отдельный jar:
   https://modrinth.com/mod/fabric-api/downloads (выбери версию под 1.21)
5. Запусти Minecraft → в списке модов появится **Pulse Mod**.

## Способ 2 — собрать самому

```bash
cd fabric-mod
./gradlew build          # нужен JDK 21+ (loom собирался на JDK 25)
# результат: build/libs/pulsemod-1.0.0.jar
./gradlew runClient      # быстрый тест прямо из Gradle
```

---

## Что делает мод (клиентский)

| Фича | Описание |
|---|---|
| Пульсирующее кольцо здоровья | Рисуется по центру экрана; цвет зелёный→жёлтый→красный, скорость пульса растёт при низком HP |
| Вспышка при уроне | Красная виньетка на ~0.5 c после получения урона |
| Мини-HUD | FPS + координаты X/Y/Z в углу экрана |

## Настройки

Файл создаётся автоматически после первого запуска: **`.minecraft/config/pulsemod.json`**

```json
{
  "healthRing": true,
  "infoHud": true,
  "damageFlash": true,
  "ringOffsetY": 28
}
```

Поставь `false`, чтобы выключить конкретный элемент, или измени вертикальный отступ пульсирующего кольца (`ringOffsetY`).

## Частые проблемы

- **Мод не виден в списке** → не положен Fabric API или профиль не Fabric (нужен Fabric Loader ≥ 0.16).
- **Вылет при запуске на другом ядре** → проверь, что версия игры 1.21.x (`fabric.mod.json` заявляет `~1.21.11`).
- **Ничего не рисуется** → включён OptiFine/Sodium-старых версий? Убери конфликтующий HUD-мод, либо подними `hudScale`.
