package data;

import data.enums.HintType;

import java.util.Objects;

public class HintData {

    private HintType hintType;
    private String hintTime;
    private String penaltyTime;
    private String hintText;

    public HintData() {
    }

    public HintType getHintType() {
        return hintType;
    }

    public HintData setHintType(HintType hintType) {
        this.hintType = hintType;
        return this;
    }

    public String getHintTime() {
        return hintTime;
    }

    public HintData setHintTime(String hintTime) {
        this.hintTime = hintTime;
        return this;
    }

    public String getPenaltyTime() {
        return penaltyTime;
    }

    public HintData setPenaltyTime(String penaltyTime) {
        this.penaltyTime = penaltyTime;
        return this;
    }

    public String getHintText() {
        return hintText;
    }

    public HintData setHintText(String hintText) {
        this.hintText = hintText;
        return this;
    }

    @Override
    public String toString() {
        return "HintData{" +
                "hintType=" + hintType +
                ", hintTime='" + hintTime + '\'' +
                ", penaltyTime='" + penaltyTime + '\'' +
                ", hintText='" + hintText + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        HintData hintData = (HintData) o;
        return hintType == hintData.hintType && Objects.equals(hintTime, hintData.hintTime) && Objects.equals(penaltyTime, hintData.penaltyTime) && Objects.equals(hintText, hintData.hintText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hintType, hintTime, penaltyTime, hintText);
    }
}
