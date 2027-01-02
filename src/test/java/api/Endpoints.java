package api;

public class Endpoints {
    public Endpoints() {
    }

    public static final String LOGIN = "/api/auth/login";
    public static final String GAMES = "/games";
    public static final String GAME_BY_ID = "/api/games/{id}";
    public static final String GAME_LEVELS = "/api/games/{id}/levels";
    public static final String GAME_QUESTIONS = "/api/games/{id}/questions";
}
