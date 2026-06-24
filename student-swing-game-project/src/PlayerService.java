import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlayerService {
    
    public Player login(String username, String password) {
        String sql = "SELECT * FROM players WHERE username = ? AND password = ?";
        // Pakai try-with-resources biar koneksi otomatis ditutup
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Player(
                        rs.getInt("id"), rs.getString("username"), rs.getInt("wins"),
                        rs.getInt("losses"), rs.getInt("draws"), rs.getInt("score")
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }

    public void updateStatistics(Player player, String result) {
        int additionalScore = 0;
        String sql = "";

        if (result.equalsIgnoreCase("WIN")) {
            additionalScore = 10;
            sql = "UPDATE players SET wins = wins + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("LOSE")) {
            additionalScore = 0;
            sql = "UPDATE players SET losses = losses + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("DRAW")) {
            additionalScore = 3;
            sql = "UPDATE players SET draws = draws + 1, score = score + ? WHERE id = ?";
        }

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, additionalScore);
            stmt.setInt(2, player.getId());
            
            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                // Pesan ini bakal muncul di Terminal VS Code kalau sukses!
                System.out.println("✅ SUKSES: Skor " + player.getUsername() + " berhasil di-update ke database!");
            }
        } catch (Exception e) {
            System.out.println("Update statistics error: " + e.getMessage());
        }
    }

    public List<Player> getTopFiveScorers() {
        List<Player> topPlayers = new ArrayList<>();
        String sql = "SELECT * FROM players ORDER BY score DESC, wins DESC LIMIT 5";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                topPlayers.add(new Player(
                    rs.getInt("id"), rs.getString("username"), rs.getInt("wins"),
                    rs.getInt("losses"), rs.getInt("draws"), rs.getInt("score")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error getting top scorers: " + e.getMessage());
        }
        return topPlayers;
    }

    public Player getPlayerById(int id) {
        String sql = "SELECT * FROM players WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Player(
                        id, rs.getString("username"), rs.getInt("wins"),
                        rs.getInt("losses"), rs.getInt("draws"), rs.getInt("score")
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Error getting player by id: " + e.getMessage());
        }
        return null;
    }
}