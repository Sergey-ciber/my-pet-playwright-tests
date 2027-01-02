package tests.api;

import api.Endpoints;
import base.ApiBaseTest;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("API: Игры")
public class GamesApiTest extends ApiBaseTest {

    @BeforeAll
    static void auth() {
        loginAndStoreToken();
    }

    @Test
    @DisplayName("API-GP_01: Получение всех игр")
    void getAllGAme() {
        APIResponse response = apiContext.get(Endpoints.GAMES,
                RequestOptions.create()
                        .setHeader("Authorization", "Bearer " + authToken)
        );

        assertEquals(200, response.status());
    }
}
