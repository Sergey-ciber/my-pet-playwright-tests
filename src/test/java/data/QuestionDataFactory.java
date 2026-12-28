package data;

import data.enums.HintType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public final class QuestionDataFactory {

    private static final AtomicInteger SEQ = new AtomicInteger(1);

    public static QuestionData createDefault() {
        return create(l -> {
        });
    }

    /**
     * Вопрос с точечными переопределениями
     */
    public static QuestionData create(Consumer<QuestionData> customizer) {
        int n = SEQ.getAndIncrement();
        int answerCount = ThreadLocalRandom.current().nextInt(1, 6);
        int hintCount = ThreadLocalRandom.current().nextInt(1, 6);
        QuestionData question = new QuestionData()
                .setQuestionText("Сгененрированный текст вопроса №" + n + " с кодом " + System.currentTimeMillis())
                .setAnswers(generatedAnswers(answerCount, n))
                .setCountAnswerForPassing(generateCountAnswerForPassing(answerCount))
                .setHintList(generatedHintDataList(hintCount, n));
        customizer.accept(question);
        return question;
    }


    /**
     * Генерируем ответы. В параметрах указываем количество ответов
     */
    public static List<String> generatedAnswers(int answerCount, int questionNumber) {
        List<String> listAnswer = new ArrayList<>();

        for (int i = 0; i < answerCount; i++) {
            listAnswer.add("Ответ №" + (i + 1) + " для вопроса №" + questionNumber + " с кодом " + System.currentTimeMillis());
        }
        return listAnswer;
    }

    /**
     * Генерируем подсказки. В параметрах указываем количество подсказок
     */
    public static List<HintData> generatedHintDataList(int hintCount, int questionNumber) {

        List<HintData> hintDataList = new ArrayList<>();

        for (int i = 0; i < hintCount; i++) {
            int finalI = i;
            HintData hintData = HintDataFactory.create(h ->
                    h.setHintText("Сгенерированная подсказка №" + (finalI + 1) + " для вопроса №" + questionNumber + " с кодом " + System.currentTimeMillis())
            );
            hintDataList.add(hintData);
        }
        return hintDataList;
    }


    /**
     * Генерируем число для порога прохождения. Число будет не больше, чем количество ответов
     */
    public static String generateCountAnswerForPassing(int answerCount) {
        if (answerCount <= 1) {
            return "1";
        }
        // +1, чтобы верхняя граница была включительной (1..answerCount)
        return String.valueOf(ThreadLocalRandom.current().nextInt(1, answerCount + 1));
    }

}
