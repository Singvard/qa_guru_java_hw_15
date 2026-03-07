package api.auth;

import config.Service;
import config.TestConfig;

public class AuthStrategyFactory {

    public static AuthStrategy createFor(Service service) {
        return switch (service) {
            case REQRES -> {
                var apiKey = TestConfig.getApiKey(service);
                yield apiKey.isBlank()
                        ? new NoAuthStrategy()
                        : new ApiKeyAuthStrategy(apiKey);
            }

            case SELENOID -> {
                var secrets = TestConfig.getBasicAuthCredentials(service);
                yield new BasicAuthStrategy(secrets);
            }
        };
    }
}
