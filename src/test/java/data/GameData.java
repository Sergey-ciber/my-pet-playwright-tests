package data;

import data.enums.Visibility;

import java.time.LocalDate;

public class GameData {

    private LocalDate date;
    private String gameName;
    private String gameDescription;
    private String eventData;

    /* Сложность например 1 или 3 */
    private int difficulty;
    private String timeToComplete;

    /* Видимость PUBLIC - для всех, TEAM - для моей команды */
    private Visibility visibility;


    public GameData() {
    }

    public String getGameName() {
        return gameName;
    }

    public GameData setGameName(String gameName) {
        this.gameName = gameName;
        return this;
    }

    public String getGameDescription() {
        return gameDescription;
    }

    public GameData setGameDescription(String gameDescription) {
        this.gameDescription = gameDescription;
        return this;
    }

    public String getEventData() {
        return eventData;
    }

    public GameData setEventData(String eventData) {
        this.eventData = eventData;
        return this;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public GameData setDifficulty(int difficulty) {
        this.difficulty = difficulty;
        return this;
    }

    public String getTimeToComplete() {
        return timeToComplete;
    }

    public GameData setTimeToComplete(String timeToComplete) {
        this.timeToComplete = timeToComplete;
        return this;
    }

    public Visibility getVisibility() {
        return visibility;
    }

    public GameData setVisibility(Visibility visibility) {
        this.visibility = visibility;
        return this;
    }

    @Override
    public String toString() {
        return "GameData{" +
                "gameName='" + gameName + '\'' +
                ", gameDescription='" + gameDescription + '\'' +
                ", eventData=" + eventData +
                ", difficulty='" + difficulty + '\'' +
                ", timeToComplete='" + timeToComplete + '\'' +
                ", visibility='" + visibility + '\'' +
                '}';
    }
}
