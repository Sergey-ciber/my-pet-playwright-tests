package data;

import data.enums.Visibility;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public final class GameDataFactory {

    private static final AtomicInteger SEQ = new AtomicInteger(1);

    private GameDataFactory() {}

    static int minutes = ThreadLocalRandom.current().nextInt(600, 800);

    public static GameData createDefault() {
        return create(g -> {});
    }

    /** Игра с точечными переопределениями */
    public static GameData create(Consumer<GameData> customizer) {
        int n = SEQ.getAndIncrement();
        GameData game = new GameData()
                .setGameName("Автоигра " + n + " " + System.currentTimeMillis())
                .setGameDescription("Описание к игре №" + n)
                .setEventData("2026-01-01")
                .setDifficulty(4)
                        .setTimeToComplete(String.valueOf(minutes))
                .setVisibility(Visibility.FOR_ALL);
        customizer.accept(game);
        return game;
    }

    /** Быстрые пресеты под частые сценарии */
    public static GameData createEasy() {
        return create(g -> g.setDifficulty(1));
    }

    public static GameData createMedium() {
        return create(g -> g.setDifficulty(3));
    }

    public static GameData createHard() {
        return create(g -> g.setDifficulty(5));
    }

    public static GameData createWithTitle(String gameName) {
        return create(g -> g.setGameName(gameName));
    }
}
