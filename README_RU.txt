KING ARTHUR: WINTER KINGDOM — исходный проект Forge 1.20.1

Требования:
- Minecraft Java 1.20.1
- Minecraft Forge 47.x
- Java JDK 17
- Gradle 8.5

Быстрый способ сборки:
Смотрите BUILD_ON_GITHUB_RU.txt. В проект добавлен GitHub Actions workflow,
который собирает .jar в облаке и публикует его как скачиваемый artifact.

Локальная сборка:
1. Откройте терминал в этой папке.
2. Выполните: gradle --no-daemon build
3. JAR появится в build/libs/.

В игре:
 /summon kingarthur:king_arthur

Нажмите правой кнопкой мыши по Артуру. Он попросит 3 алмаза и выдаст Экскалибур.

Важно: это первая версия. NPC пока использует стандартную модель жителя Minecraft;
зимний замок, дракон и специальная внешность ещё не добавлены.
