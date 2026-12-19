package com.mycompany.iwishserver.db;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;

/**
 * Manual check for the database connection (task: "Test DB connectivity").
 *
 * <p>Run it from NetBeans with Run File, or from the command line with the
 * server's runtime classpath. Exit code 0 means the pool opened, MySQL
 * answered and the {@code contribution} table is reachable; exit code 1 means
 * something failed (message and cause are printed).</p>
 */
public final class DbConnectivityCheck {

    private DbConnectivityCheck() {
    }

    public static void main(String[] args) {
        System.out.println("i-Wish database connectivity check");
        DatabaseConfig config = DatabaseConfig.load();
        System.out.println("  JDBC URL : " + config.url());
        System.out.println("  Username : " + config.username());
        System.out.println("  Password : " + (config.password().isEmpty() ? "(empty)" : "******"));

        try {
            Database.start();

            try (Connection connection = Database.getConnection()) {
                DatabaseMetaData meta = connection.getMetaData();
                System.out.println("  Driver   : " + meta.getDriverName() + " " + meta.getDriverVersion());
                System.out.println("  Server   : " + meta.getDatabaseProductName() + " "
                        + meta.getDatabaseProductVersion());
                System.out.println("  Database : " + connection.getCatalog());
                System.out.println("  Valid    : " + connection.isValid(2));

                try (PreparedStatement statement = connection.prepareStatement("SELECT 1");
                     ResultSet result = statement.executeQuery()) {
                    result.next();
                    System.out.println("  SELECT 1 : " + result.getInt(1));
                }

                try (PreparedStatement statement = connection.prepareStatement(
                        "SELECT COUNT(*) FROM contribution");
                     ResultSet result = statement.executeQuery()) {
                    result.next();
                    System.out.println("  contribution rows : " + result.getLong(1));
                }
            }

            HikariDataSource dataSource = Database.getDataSource();
            HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();
            if (pool != null) {
                System.out.println("  Pool     : " + dataSource.getPoolName()
                        + " (active=" + pool.getActiveConnections()
                        + ", idle=" + pool.getIdleConnections()
                        + ", total=" + pool.getTotalConnections() + ")");
            }
            System.out.println("DB connectivity OK");
        } catch (Exception e) {
            System.err.println("DB connectivity FAILED: " + rootMessage(e));
            System.exit(1);
        } finally {
            Database.stop();
        }
    }

    private static String rootMessage(Throwable error) {
        Throwable current = error;
        while (current.getCause() != null) {
            current = current.getCause();
        }
        return current.getMessage() != null ? current.getMessage() : current.toString();
    }
}
