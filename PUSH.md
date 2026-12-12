# Как закинуть мод в GitHub-репозиторий

Репозиторий: https://github.com/malchik20131-hue/1231

## Вариант 1 — через токен (если дашь токен, я запушу сам)

1. Создай fine-grained token: https://github.com/settings/personal-access-tokens/new
   - Repository access: **Only select repositories** → выбери `1231`
   - Permissions: **Contents → Read and write**
   - Сохрани, скопируй токен (начинается с `github_pat_...`)
2. Пришли токен мне в чат — я выполню push и сразу скину ссылку на jar.

## Вариант 2 — сам в терминале (одна команда после склонирования)

```bash
git clone https://github.com/malchik20131-hue/1231.git
cd 1231
# скопируй сюда файлы из рабочей среды, затем:
git add .
git commit -m "Pulse Mod 1.0.0 (Fabric 1.21.11)"
git push origin master
```

## Вариант 3 — через веб-интерфейс (без терминала вообще)

1. Открой https://github.com/malchik20131-hue/1231
2. Кнопка **Add file → Upload files**
3. Перетащи туда `pulsemod-1.0.0.jar` (он в корне рабочей среды)
4. Commit changes

## Скачать jar после пуша

```
https://github.com/malchik20131-hue/1231/raw/master/pulsemod-1.0.0.jar
```

## Установка в игру

1. Поставь Fabric Loader для Minecraft 1.21.x: https://fabricmc.net/use/installer/
2. Скачай Fabric API: https://modrinth.com/mod/fabric-api/downloads
3. Оба файла (Fabric API + pulsemod-1.0.0.jar) положи в `.minecraft/mods`
4. Запусти Minecraft — мод появится в списке
