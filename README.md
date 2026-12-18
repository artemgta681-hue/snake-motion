# SnakeMotion — Змейка на Java

Учебная программа на Java Swing. Змейка автоматически движется, отражается от стенок и углов, а скорость меняется ползунком.

## Готовая сборка

Откройте [Actions → Build SnakeMotion JAR](https://github.com/artemgta681-hue/snake-motion/actions/workflows/build.yml) и выберите успешный запуск. В разделе Artifacts скачайте архив **SnakeMotion** (требуется вход в GitHub). Распакуйте его и запустите `SnakeMotion.jar` двойным щелчком или командой `java -jar SnakeMotion.jar`. Требуется Java 8 или новее.

## Быстрый запуск на Windows

1. Установите [Eclipse Temurin JDK 17 или 21](https://adoptium.net/temurin/releases/). При установке добавьте Java в PATH.
2. Нажмите **Code → Download ZIP** и распакуйте архив.
3. Дважды щёлкните файл **RunSnake.bat**. Он автоматически скомпилирует и запустит программу.

## Запуск на другой ОС

Откройте терминал в распакованной папке проекта (с JDK 11 или новее):

```sh
java SnakeMotion.java
```

## Самостоятельная сборка JAR

```sh
javac -encoding UTF-8 --release 8 SnakeMotion.java
jar cfe SnakeMotion.jar SnakeMotion SnakeMotion.class
java -jar SnakeMotion.jar
```

Программа не требует сторонних библиотек. Проверено на Java 8 и Java 21.

## Управление

- Змейка начинает движение автоматически.
- Ползунок регулирует скорость от 30 до 480 пикселей в секунду.
- Закройте окно, чтобы выйти.
