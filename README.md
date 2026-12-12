# Astra Visuals

Визуальный клиент для Minecraft 1.21.11 (Fabric).

## Сборка
1. Загрузите проект на GitHub — Actions соберёт jar автоматически.
2. Или локально: `gradle build` (нужен JDK 21).

## Установка
1. Fabric Loader 0.18.4+ под 1.21.11
2. Fabric API из папки mods
3. jar из `build/libs` -> в папку `mods`
4. Меню — правый Shift

## Статус
- Готово: каркас, FullBright, Crosshair, Watermark, Keystrokes, Target HUD, ClickGUI
- Заглушки (рендер на следующем шаге): Hitboxes, Tracers, Trajectories, Damage Numbers
