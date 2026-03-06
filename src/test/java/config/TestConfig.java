package config;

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

    public static String getBaseUrl(String service) {
        return config.getString(service + ".base.url");
    }

    public static String getApiBasePath(String service) {
        return config.getString(service + ".base.api-base-path");
    }

    public static String getApiKey(String service) {
        final var path = service + ".api-key";
        return config.hasPath(path)
                ? config.getString(path)
                : "";
    }

    public static String getUserAgent(String service) {
        return config.getString(service + ".user-agent");
    }

    public static boolean isLoggingEnabled() {
        return config.getBoolean("logging.enabled");
    }
}
