package data;

import data.enums.TakeTime;
import data.enums.TypeLevel;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public final class LevelDataFactory {

    private static final AtomicInteger SEQ = new AtomicInteger(1);

    public static LevelData createDefault() {
        return create(l -> {
        });
    }


    /**
     * Уровень с точечными переопределениями
     */
    public static LevelData create(Consumer<LevelData> customizer) {
        int n = SEQ.getAndIncrement();
        int minutes = ThreadLocalRandom.current().nextInt(1, 61);
        LevelData level = new LevelData()
                .setLevelName("Автоуровень №" + n + " с кодом " + System.currentTimeMillis())
                .setLevelTime(String.valueOf(minutes))
                .setLevelType(TypeLevel.NORMAL)
                .setTakeTime(TakeTime.YES)
                .setQuestionData(QuestionDataFactory.createDefault());
        customizer.accept(level);
        return level;
    }

    /**
     * Тип уровня - обычный
     */
    public static LevelData createLevelTypeNormal() {
        return create(l -> l.setLevelType(TypeLevel.NORMAL));
    }

    /**
     * Тип уровня - игра в ассоциации
     */
    public static LevelData createLevelTypeAssociations() {
        return create(l -> l.setLevelType(TypeLevel.ASSOCIATIONS));
    }
}
