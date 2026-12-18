package utils;

import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DataExtractor {

    private static final Pattern DATE_PATTERN =
            Pattern.compile("(\\d{4}-\\d{2}-\\d{2})");

    public static LocalDate extractDate(String text) {
        Matcher matcher = DATE_PATTERN.matcher(text);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Не удалось найти дату в тексте: " + text);
        }
        return LocalDate.parse(matcher.group(1)); // формат yyyy-MM-dd
    }
}
