package auth;

import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public class AuthExtension implements BeforeAllCallback {

    @Override
    public void beforeAll(ExtensionContext context) {
        AuthManager.ensureLoggedIn();
    }
}
