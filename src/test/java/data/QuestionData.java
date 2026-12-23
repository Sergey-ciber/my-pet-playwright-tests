package data;

import java.util.Arrays;
import java.util.List;

public class QuestionData {

    private String questionText;
    private List<String> answers;
    private String countAnswerForPassing;
    private List<HintData> hintList;

    public QuestionData() {
    }

    public String getQuestionText() {
        return questionText;
    }

    public QuestionData setQuestionText(String questionText) {
        this.questionText = questionText;
        return this;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public QuestionData setAnswers(List<String> answers) {
        this.answers = answers;
        return this;
    }

    public String getCountAnswerForPassing() {
        return countAnswerForPassing;
    }

    public QuestionData setCountAnswerForPassing(String countAnswerForPassing) {
        this.countAnswerForPassing = countAnswerForPassing;
        return this;
    }

    public List<HintData> getHintList() {
        return hintList;
    }

    public QuestionData setHintList(List<HintData> hintList) {
        this.hintList = hintList;
        return this;
    }

    @Override
    public String toString() {
        return "QuestionData{" +
                "questionText='" + questionText + '\'' +
                ", answers=" + answers +
                ", countAnswerForPassing='" + countAnswerForPassing + '\'' +
                ", hintList=" + hintList +
                '}';
    }
}
