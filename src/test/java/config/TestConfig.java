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

    public static String getBaseUrl() {
        return config.getString("reqres.base.url");
    }

    public static String getApiBasePath() {
        return config.getString("reqres.base.api-base-path");
    }

    public static String getApiKey() {
        return config.getString("reqres.api-key");
    }

    public static String getUserAgent() {
        return config.getString("reqres.user-agent");
    }

    public static boolean isLoggingEnabled() {
        return config.getBoolean("reqres.logging.enabled");
    }
}
