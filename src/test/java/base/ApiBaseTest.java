package base;

import api.Endpoints;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import config.TestConfig;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

import java.util.Map;

public class ApiBaseTest {
    protected static Playwright playwright;
    protected static APIRequestContext apiContext;
    protected static String authToken;

    @BeforeAll
    static void setUpApi() {
        playwright = Playwright.create();
        apiContext = playwright.request().newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(TestConfig.getBaseUrl())
        );
    }

    protected static void loginAndStoreToken() {
        APIResponse response = apiContext.post(Endpoints.LOGIN,
                RequestOptions.create().setData(Map.of(
                        "username", TestConfig.getStandardUser(),
                        "password", TestConfig.getPassword()
                ))
        );
        assert response.ok();

        String body = response.text();
        JsonObject json = JsonParser.parseString(body).getAsJsonObject();
        authToken = json.get("token").getAsString();
    }



    @AfterAll
    static void tearDownApi() {
        if(apiContext != null) apiContext.dispose();
        if(playwright != null) playwright.close();
    }
}
