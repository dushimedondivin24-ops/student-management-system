package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {
    public static final String DEFAULT_HOST = "localhost";
    public static final String DEFAULT_PORT = "3306";
    public static final String DEFAULT_DATABASE = "student_management_system";
    public static final String DEFAULT_USERNAME = "root";
    public static final String DEFAULT_PASSWORD = "";

    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    private static String lastError = "";

    private DatabaseConnection() {
    }

    public static String getHost() {
        return AppConfig.get("db.host", DEFAULT_HOST);
    }

    public static String getPort() {
        return AppConfig.get("db.port", DEFAULT_PORT);
    }

    public static String getDatabase() {
        return AppConfig.get("db.name", DEFAULT_DATABASE);
    }

    public static String getUsername() {
        return AppConfig.get("db.user", DEFAULT_USERNAME);
    }

    public static String getPassword() {
        return AppConfig.get("db.password", DEFAULT_PASSWORD);
    }

    private static String buildUrl(String host, String port, String database) {
        return "jdbc:mysql://" + host + ":" + port + "/" + database
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    }

    public static Connection getConnection() throws SQLException {
        return getConnection(getHost(), getPort(), getDatabase(), getUsername(), getPassword());
    }

    public static Connection getConnection(String host, String port, String database,
            String username, String password) throws SQLException {
        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException ex) {
            throw new SQLException("MySQL JDBC driver not found. Add mysql-connector-j to the project Libraries.", ex);
        }
        return DriverManager.getConnection(buildUrl(host, port, database), username, password);
    }

    public static boolean testConnection() {
        return testConnection(getHost(), getPort(), getDatabase(), getUsername(), getPassword());
    }

    public static boolean testConnection(String host, String port, String database, String username, String password) {
        try (Connection connection = getConnection(host, port, database, username, password)) {
            lastError = "";
            return connection.isValid(5);
        } catch (SQLException ex) {
            lastError = ex.getMessage();
            return false;
        }
    }

    public static String getLastError() {
        return lastError;
    }

    public static void main(String[] args) {
        if (testConnection()) {
            System.out.println("Connected successfully to " + buildUrl(getHost(), getPort(), getDatabase()));
        } else {
            System.out.println("Connection failed: " + lastError);
        }
    }
}
