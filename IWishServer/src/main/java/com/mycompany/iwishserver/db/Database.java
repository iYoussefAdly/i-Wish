package com.mycompany.iwishserver.db;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

/**
 * Process-wide MySQL connection pool built on HikariCP.
 *
 * <p>Call {@link #start()} once when the server starts and {@link #stop()}
 * when it shuts down. Code that needs a JDBC connection calls
 * {@link #getConnection()} and closes the returned connection (try-with-resources);
 * closing a pooled connection returns it to the pool instead of closing the
 * physical MySQL socket.</p>
 */
public final class Database {

    private static final String POOL_NAME = "iwish-pool";

    private static HikariDataSource dataSource;

    private Database() {
    }

    /** Creates the pool and opens the initial connections (fails fast if the DB is unreachable). */
    public static synchronized void start() {
        if (dataSource != null && !dataSource.isClosed()) {
            return;
        }
        DatabaseConfig config = DatabaseConfig.load();

        HikariConfig hikari = new HikariConfig();
        hikari.setPoolName(POOL_NAME);
        hikari.setJdbcUrl(config.url());
        hikari.setUsername(config.username());
        hikari.setPassword(config.password());
        hikari.setMaximumPoolSize(config.maximumPoolSize());
        hikari.setMinimumIdle(config.minimumIdle());
        hikari.setConnectionTimeout(config.connectionTimeoutMs());
        hikari.setIdleTimeout(config.idleTimeoutMs());
        hikari.setMaxLifetime(config.maxLifetimeMs());

        dataSource = new HikariDataSource(hikari);
    }

    /** Closes every pooled connection. Safe to call more than once. */
    public static synchronized void stop() {
        if (dataSource != null) {
            dataSource.close();
            dataSource = null;
        }
    }

    /** Returns the pool; throws if {@link #start()} has not been called. */
    public static synchronized HikariDataSource getDataSource() {
        if (dataSource == null || dataSource.isClosed()) {
            throw new IllegalStateException("Database is not started. Call Database.start() first.");
        }
        return dataSource;
    }

    /** Borrows a connection from the pool. Close it with try-with-resources. */
    public static Connection getConnection() throws SQLException {
        return getDataSource().getConnection();
    }

    public static synchronized boolean isStarted() {
        return dataSource != null && !dataSource.isClosed();
    }
}
