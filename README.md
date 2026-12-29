# AutoAdPlugin

Плагин для Paper 1.21.11, который каждые 7 минут отправляет в чат один целый
рекламный блок (по очереди: Telegram → Discord → Донат → повтор).

## Сборка

JAR собирается автоматически через GitHub Actions при пуше в `main`.
Готовый файл: **Actions → последний запуск → Artifacts → AutoAdPlugin**.

## Установка

1. Скачайте `AutoAdPlugin-1.0.0.jar` из артефактов.
2. Положите в `plugins/` сервера.
3. Запустите сервер, при необходимости отредактируйте `plugins/AutoAdPlugin/config.yml`.
4. Примените изменения командой `/autoad reload`.

## Команды

- `/autoad reload` — перезагрузить конфиг (право `autoad.admin`)
