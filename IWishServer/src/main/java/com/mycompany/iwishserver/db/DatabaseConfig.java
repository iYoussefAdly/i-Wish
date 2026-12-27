package com.mycompany.iwishserver.db;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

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
    private static final String CONFIG_FILE_PROPERTY = "iwish.db.config";
    private static final String DEFAULT_CONFIG_FILE = "db.properties";

    /**
     * Loads the database settings in this order:
     * <ol>
     *   <li>the file given with {@code -Diwish.db.config=/path/to/db.properties}, if set;</li>
     *   <li>{@code ./db.properties} in the working directory, if present;</li>
     *   <li>{@code db.properties} on the classpath, if present;</li>
     *   <li>the built-in defaults.</li>
     * </ol>
     * Environment variables ({@code IWISH_DB_URL}, {@code IWISH_DB_USER},
     * {@code IWISH_DB_PASSWORD}) override the url, username and password from
     * any of these sources.
     */
    public static DatabaseConfig load() {
        Properties properties = new Properties();
        String configuredPath = System.getProperty(CONFIG_FILE_PROPERTY);
        if (configuredPath != null && !configuredPath.isBlank()) {
            Path path = Path.of(configuredPath.trim());
            if (!Files.isRegularFile(path)) {
                throw new IllegalStateException(
                        "Database configuration file not found: " + path.toAbsolutePath());
            }
            loadFile(path, properties);
        } else {
            Path workingDirectoryFile = Path.of(DEFAULT_CONFIG_FILE);
            if (Files.isRegularFile(workingDirectoryFile)) {
                loadFile(workingDirectoryFile, properties);
            } else {
                loadClasspath(properties);
            }
        }

        return new DatabaseConfig(
                value(properties, "db.url", "IWISH_DB_URL", "jdbc:mysql://localhost:3306/iwish"),
                value(properties, "db.username", "IWISH_DB_USER", "iwish"),
                value(properties, "db.password", "IWISH_DB_PASSWORD", "iwish123"),
                intValue(properties, "db.pool.maximumPoolSize", 10),
                intValue(properties, "db.pool.minimumIdle", 2),
                longValue(properties, "db.pool.connectionTimeoutMs", 10_000L),
                longValue(properties, "db.pool.idleTimeoutMs", 300_000L),
                longValue(properties, "db.pool.maxLifetimeMs", 1_800_000L)
        );
    }

    private static void loadFile(Path path, Properties properties) {
        try (InputStream in = Files.newInputStream(path)) {
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not read database configuration: " + path.toAbsolutePath(), e);
        }
    }

    private static void loadClasspath(Properties properties) {
        try (InputStream in = DatabaseConfig.class.getResourceAsStream(RESOURCE)) {
            if (in != null) {
                properties.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read database configuration: " + RESOURCE, e);
        }
    }

    private static String value(Properties properties, String propertyKey, String envKey, String fallback) {
        String fromEnv = System.getenv(envKey);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv.trim();
        }
        String fromFile = properties.getProperty(propertyKey);
        if (fromFile != null && !fromFile.isBlank()) {
            return fromFile.trim();
        }
        return fallback;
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
