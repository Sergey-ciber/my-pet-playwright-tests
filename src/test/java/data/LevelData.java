package data;

import data.enums.TakeTime;
import data.enums.TypeLevel;

import java.util.Objects;

public class LevelData {

    private String levelName;
    private String levelTime;
    private TypeLevel levelType;
    private TakeTime takeTime;
    private QuestionData questionData;

    public LevelData() {
    }

    public String getLevelName() {
        return levelName;
    }

    public LevelData setLevelName(String levelName) {
        this.levelName = levelName;
        return this;
    }

    public String getLevelTime() {
        return levelTime;
    }

    public LevelData setLevelTime(String levelTime) {
        this.levelTime = levelTime;
        return this;
    }

    public TypeLevel getLevelType() {
        return levelType;
    }

    public LevelData setLevelType(TypeLevel levelType) {
        this.levelType = levelType;
        return this;
    }

    public TakeTime isTakeTime() {
        return takeTime;
    }

    public LevelData setTakeTime(TakeTime takeTime) {
        this.takeTime = takeTime;
        return this;
    }

    public TakeTime getTakeTime() {
        return takeTime;
    }

    public QuestionData getQuestionData() {
        return questionData;
    }

    public LevelData setQuestionData(QuestionData questionData) {
        this.questionData = questionData;
        return this;
    }

    @Override
    public String toString() {
        return "LevelData{" +
                "levelName='" + levelName + '\'' +
                ", levelTime='" + levelTime + '\'' +
                ", levelType=" + levelType +
                ", takeTime=" + takeTime +
                ", questionData=" + questionData +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LevelData levelData = (LevelData) o;
        return Objects.equals(levelName, levelData.levelName) && Objects.equals(levelTime, levelData.levelTime) && levelType == levelData.levelType && takeTime == levelData.takeTime && Objects.equals(questionData, levelData.questionData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(levelName, levelTime, levelType, takeTime, questionData);
    }
}
