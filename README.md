# SnakeMotion — Змейка на Java

Графическое приложение на Java Swing. Змейка движется автоматически, отражается от границ и углов, а скорость регулируется ползунком.

## Переносимая версия для Windows x64

1. Откройте [сборки](https://github.com/artemgta681-hue/snake-motion/actions/workflows/portable.yml) и выберите последний успешный запуск.
2. В разделе Artifacts скачайте `SnakeMotion-Windows-x64` (нужен вход в GitHub).
3. Распакуйте архив и запустите `SnakeMotion.exe`. Этот файл можно переносить и переименовывать. Поддерживаются пути с пробелами и кириллицей. Java встроена в EXE.

## Исходный код и сборка

`SnakeMotion.java` содержит логику приложения, `PortableLauncher.cs` — оболочку переносимой версии. На Windows с установленным JDK 21 выполните в PowerShell:

```powershell
.\build-portable.ps1
```

В каталоге `dist` будут созданы `SnakeMotion.exe` и `SnakeMotion.jar`. Обычный JAR запускается командой `java -jar SnakeMotion.jar` при наличии Java 8 или новее.

Встроенная среда Java основана на Eclipse Temurin OpenJDK 21. Исходные материалы OpenJDK доступны в [репозитории Temurin](https://github.com/adoptium/temurin21-binaries). Лицензионные уведомления входят в состав встроенной среды.
