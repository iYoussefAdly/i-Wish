package com.mycompany.iwishserver.db;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Connection and pool settings loaded from {@code db.properties}.
 *
 * <p>The file lives on the classpath at
 * {@code /com/mycompany/iwishserver/db.properties}. The connection values can
 * be overridden with environment variables so a real password never has to
 * be committed: {@code IWISH_DB_URL}, {@code IWISH_DB_USER} and
 * {@code IWISH_DB_PASSWORD}.</p>
 */
public record DatabaseConfig(
        String url,
        String username,
        String password,
        int maximumPoolSize,
        int minimumIdle,
        long connectionTimeoutMs,
        long idleTimeoutMs,
        long maxLifetimeMs
) {

    private static final String RESOURCE = "/com/mycompany/iwishserver/db.properties";

    /** Reads {@code db.properties} and applies environment overrides. */
    public static DatabaseConfig load() {
        Properties properties = new Properties();
        try (InputStream in = DatabaseConfig.class.getResourceAsStream(RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException("Missing database configuration: " + RESOURCE);
            }
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read database configuration: " + RESOURCE, e);
        }

        String url = value(properties, "db.url", "IWISH_DB_URL");
        String username = value(properties, "db.username", "IWISH_DB_USER");
        String password = value(properties, "db.password", "IWISH_DB_PASSWORD");

        if (url.isBlank()) {
            throw new IllegalStateException("db.url must not be empty");
        }

        return new DatabaseConfig(
                url,
                username,
                password,
                intValue(properties, "db.pool.maximumPoolSize", 10),
                intValue(properties, "db.pool.minimumIdle", 2),
                longValue(properties, "db.pool.connectionTimeoutMs", 10_000L),
                longValue(properties, "db.pool.idleTimeoutMs", 300_000L),
                longValue(properties, "db.pool.maxLifetimeMs", 1_800_000L)
        );
    }

    /** Environment variable wins when it is set; otherwise the properties file value is used. */
    private static String value(Properties properties, String propertyKey, String envKey) {
        String fromEnv = System.getenv(envKey);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv.trim();
        }
        return properties.getProperty(propertyKey, "").trim();
    }

    private static int intValue(Properties properties, String key, int fallback) {
        String raw = properties.getProperty(key);
        return raw == null || raw.isBlank() ? fallback : Integer.parseInt(raw.trim());
    }

    private static long longValue(Properties properties, String key, long fallback) {
        String raw = properties.getProperty(key);
        return raw == null || raw.isBlank() ? fallback : Long.parseLong(raw.trim());
    }
}
