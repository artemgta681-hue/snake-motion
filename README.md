# SnakeMotion — Змейка на Java

Учебная программа на Java Swing. Змейка автоматически движется, отражается от стенок и углов, а скорость меняется ползунком.

## Быстрый запуск

1. Установите [Eclipse Temurin JDK 17 или 21](https://adoptium.net/temurin/releases/). В Windows при установке добавьте Java в PATH.
2. Нажмите **Code → Download ZIP** и распакуйте архив.
3. Откройте терминал в папке проекта и выполните:

```sh
java SnakeMotion.java
```

## Сборка JAR (в том числе для Java 8)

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
