package data;

import data.enums.DifficultyGame;
import data.enums.Visibility;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public final class GameDataFactory {

    private static final AtomicInteger SEQ = new AtomicInteger(1);

    private GameDataFactory() {
    }

    public static GameData createDefault() {
        return create(g -> {
        });
    }

    /**
     * Игра с точечными переопределениями
     */
    public static GameData create(Consumer<GameData> customizer) {
        int n = SEQ.getAndIncrement();
        int minutes = ThreadLocalRandom.current().nextInt(600, 800);

        /* Получаем рандомное значение сложности */
        DifficultyGame[] values = DifficultyGame.values();
        DifficultyGame randomDifficulty = values[
                ThreadLocalRandom.current().nextInt(values.length)
                ];

        GameData game = new GameData()
                .setGameName("Автоигра " + n + " " + System.currentTimeMillis())
                .setGameDescription("Описание к игре №" + n)
                .setEventData("2026-01-01")
                .setDifficulty(randomDifficulty)
                .setTimeToComplete(String.valueOf(minutes))
                .setVisibility(Visibility.FOR_ALL);
        customizer.accept(game);
        return game;
    }

    /**
     * Быстрые пресеты под частые сценарии
     */
    public static GameData createEasy() {
        return create(g -> g.setDifficulty(DifficultyGame.ONE_STARS));
    }

    public static GameData createMedium() {
        return create(g -> g.setDifficulty(DifficultyGame.THREE_STARS));
    }

    public static GameData createHard() {
        return create(g -> g.setDifficulty(DifficultyGame.FIVE_STARS));
    }

    public static GameData createWithTitle(String gameName) {
        return create(g -> g.setGameName(gameName));
    }
}
