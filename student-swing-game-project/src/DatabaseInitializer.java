import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseInitializer {
    private static final String DB_NAME = "game_project";
    
    public static boolean initialize() {
        String password = DatabaseManager.PASSWORD;
        String user = DatabaseManager.USER;
        String url = DatabaseManager.URL;
        
        // Extract port from URL (default to 5432 if parsing fails)
        String port = "5432";
        try {
            if (url.contains("localhost:")) {
                int startIndex = url.indexOf("localhost:") + "localhost:".length();
                int endIndex = url.indexOf("/", startIndex);
                if (endIndex != -1) {
                    port = url.substring(startIndex, endIndex);
                }
            } else if (url.contains("127.0.0.1:")) {
                int startIndex = url.indexOf("127.0.0.1:") + "127.0.0.1:".length();
                int endIndex = url.indexOf("/", startIndex);
                if (endIndex != -1) {
                    port = url.substring(startIndex, endIndex);
                }
            }
        } catch (Exception e) {
            // Fallback to 5432
        }

        String serverUrl = "jdbc:postgresql://localhost:" + port + "/";
        String databaseUrl = url;
        
        System.out.println("[INFO] Memulai otomatisasi setup database PostgreSQL...");
        
        try {
            // Load PostgreSQL driver class explicitly to be safe
            Class.forName("org.postgresql.Driver");

            // 1. Koneksi ke server default postgres untuk mengecek/membuat database game_project
            try (Connection conn = DriverManager.getConnection(serverUrl + "postgres", user, password);
                 Statement stmt = conn.createStatement()) {
                
                // Cek apakah database game_project sudah ada
                ResultSet rs = stmt.executeQuery("SELECT 1 FROM pg_database WHERE datname = '" + DB_NAME + "'");
                if (!rs.next()) {
                    System.out.println("[INFO] Database '" + DB_NAME + "' belum ada. Membuat database baru...");
                    stmt.executeUpdate("CREATE DATABASE " + DB_NAME);
                    System.out.println("[INFO] Database '" + DB_NAME + "' berhasil dibuat.");
                } else {
                    System.out.println("[INFO] Database '" + DB_NAME + "' sudah tersedia.");
                }
            }
            
            // 2. Koneksi ke database game_project untuk mengecek/membuat tabel dan mengisi data
            try (Connection conn = DriverManager.getConnection(databaseUrl, user, password);
                 Statement stmt = conn.createStatement()) {
                
                // Cek apakah tabel players sudah ada
                ResultSet rs = stmt.executeQuery(
                    "SELECT EXISTS (SELECT FROM pg_tables WHERE schemaname = 'public' AND tablename = 'players')"
                );
                
                boolean tableExists = false;
                if (rs.next()) {
                    tableExists = rs.getBoolean(1);
                }
                
                if (!tableExists) {
                    System.out.println("[INFO] Tabel 'players' belum ada. Membuat tabel dan mengisi data default...");
                    
                    // Membuat tabel
                    String createTableSql = "CREATE TABLE players (" +
                                            "id SERIAL PRIMARY KEY, " +
                                            "username VARCHAR(50) NOT NULL UNIQUE, " +
                                            "password VARCHAR(100) NOT NULL, " +
                                            "wins INT DEFAULT 0, " +
                                            "losses INT DEFAULT 0, " +
                                            "draws INT DEFAULT 0, " +
                                            "score INT DEFAULT 0" +
                                            ")";
                    stmt.executeUpdate(createTableSql);
                    
                    // Mengisi data default
                    String insertDataSql = "INSERT INTO players (username, password, wins, losses, draws, score) VALUES " +
                                           "('student1', '12345', 0, 0, 0, 0), " +
                                           "('student2', '12345', 0, 0, 0, 0), " +
                                           "('student3', '12345', 0, 0, 0, 0), " +
                                           "('student4', '12345', 0, 0, 0, 0), " +
                                           "('student5', '12345', 0, 0, 0, 0)";
                    stmt.executeUpdate(insertDataSql);
                    System.out.println("[INFO] Tabel 'players' dan data default berhasil dibuat!");
                } else {
                    System.out.println("[INFO] Tabel 'players' sudah tersedia.");
                }
            }
            System.out.println("[INFO] Inisialisasi database sukses!");
            return true;
            
        } catch (Exception e) {
            System.err.println("[ERROR] Gagal melakukan inisialisasi database secara otomatis: " + e.getMessage());
            System.err.println("[HINT] Pastikan layanan PostgreSQL Anda berjalan dan password di DatabaseManager.java sudah benar.");
            return false;
        }
    }
}
