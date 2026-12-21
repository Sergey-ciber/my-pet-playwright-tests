package data;

import data.enums.TakeTime;
import data.enums.TypeLevel;
import elements.DropdownElement;

public class LevelData {

    private String levelName;
    private String levelTime;
    private TypeLevel levelType;
    private TakeTime takeTime;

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

    @Override
    public String toString() {
        return "LevelData{" +
                "levelName='" + levelName + '\'' +
                ", levelTime='" + levelTime + '\'' +
                ", levelType=" + levelType +
                ", takeTime=" + takeTime +
                '}';
    }
}
