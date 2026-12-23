package data;

import data.enums.HintType;
import data.enums.TakeTime;
import data.enums.TypeLevel;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public final class HintDataFactory {

    private static final AtomicInteger SEQ = new AtomicInteger(1);

    public static HintData createDefault() {
        return create(l -> {});
    }


    /** Уровень с точечными переопределениями */
    public static HintData create(Consumer<HintData> customizer) {
        int n = SEQ.getAndIncrement();
        int hintMinutes = ThreadLocalRandom.current().nextInt(1, 15);
        int penaltyMinutes = ThreadLocalRandom.current().nextInt(1, 15);

        HintData hint = new HintData()
                .setHintType(HintType.GENERAL)
                .setHintTime(String.valueOf(hintMinutes))
                .setPenaltyTime(String.valueOf(penaltyMinutes))
                .setHintText("Сгененрированный текст подсказки " + n + " " + System.currentTimeMillis());
        customizer.accept(hint);
        return hint;
    }

    /** Тип подсказки - общая подсказка*/
    public static HintData createLevelTypeNormal() {
        return create(h -> h.setHintType(HintType.GENERAL));
    }

    /** Тип подсказки - первая буква*/
    public static HintData createLevelTypeAssociations() {
        return create(h -> h.setHintType(HintType.FIRST_LETTER));
    }

}
