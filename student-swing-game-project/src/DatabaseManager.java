import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    // Configuration values for PostgreSQL (Public so DatabaseInitializer can use them)
    public static final String URL = "jdbc:postgresql://localhost:5433/game_project";
    public static final String USER = "postgres";
    public static final String PASSWORD = "Fitrah4SBD";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
