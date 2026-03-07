package config;

import api.auth.Secrets;
import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;

public class TestConfig {
    private static final Config config;

    static {
        var env = System.getProperty("env", "local");
        var defaultConfig = ConfigFactory.load();
        var envConfig = ConfigFactory.load("application." + env);

        config = envConfig.withFallback(defaultConfig).resolve();
    }

    public static String getBaseUrl(Service service) {
        return config.getString(service + ".base.url");
    }

    public static String getApiBasePath(Service service) {
        return config.getString(service + ".base.api-base-path");
    }

    public static String getApiKey(Service service) {
        final var path = service + ".api-key";
        return config.hasPath(path)
                ? config.getString(path)
                : "";
    }

    public static Secrets getBasicAuthCredentials(Service service) {
        final var usernamePath = service + ".auth.username";
        final var passwordPath = service + ".auth.password";

        return config.hasPath(usernamePath) && config.hasPath(passwordPath)
                ? new Secrets(config.getString(usernamePath), config.getString(passwordPath))
                : null;
    }

    public static String getUserAgent(Service service) {
        return config.getString(service + ".user-agent");
    }

    public static boolean isLoggingEnabled() {
        return config.getBoolean("logging.enabled");
    }
}
