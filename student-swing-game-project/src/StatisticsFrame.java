import javax.swing.*;
import java.awt.*;

public class StatisticsFrame extends JFrame {
    private PlayerService playerService;

    public StatisticsFrame(Player player) {
        this.playerService = new PlayerService();

        // Use system look and feel for a more modern appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore
        }

        // Fetch up-to-date player statistics from database
        Player latestPlayer = playerService.getPlayerById(player.getId());
        if (latestPlayer == null) {
            latestPlayer = player; // Fallback to provided object if database fetch fails
        }

        setTitle("My Statistics");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setSize(380, 420);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 248));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Header Panel
        JLabel lblHeader = new JLabel("MY STATISTICS", JLabel.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblHeader.setForeground(new Color(27, 38, 59));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        mainPanel.add(lblHeader, BorderLayout.NORTH);

        // Stats Display Panel (using GridBagLayout for clean form styling)
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(218, 224, 233), 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Define stat items
        String[] labels = {"Username:", "Wins:", "Losses:", "Draws:", "Total Score:"};
        String[] values = {
            latestPlayer.getUsername(),
            String.valueOf(latestPlayer.getWins()),
            String.valueOf(latestPlayer.getLosses()),
            String.valueOf(latestPlayer.getDraws()),
            String.valueOf(latestPlayer.getScore()) + " pts"
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridy = i;
            
            // Label
            gbc.gridx = 0;
            gbc.weightx = 0.5;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
            lbl.setForeground(new Color(65, 90, 119));
            statsPanel.add(lbl, gbc);

            // Value
            gbc.gridx = 1;
            gbc.weightx = 0.5;
            JLabel val = new JLabel(values[i], JLabel.RIGHT);
            val.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            val.setForeground(new Color(13, 27, 42));
            if (i == 4) { // Highlight Score
                val.setFont(new Font("Segoe UI", Font.BOLD, 16));
                val.setForeground(new Color(230, 57, 70)); // Red accent for total score
            }
            statsPanel.add(val, gbc);
        }

        mainPanel.add(statsPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 15));
        buttonPanel.setBackground(new Color(240, 244, 248));

        JButton btnClose = new JButton("Close");
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClose.setForeground(Color.WHITE);
        btnClose.setBackground(new Color(13, 27, 42));
        btnClose.setPreferredSize(new Dimension(320, 40));
        btnClose.setFocusPainted(false);
        btnClose.setBorderPainted(false);

        btnClose.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnClose.setBackground(new Color(27, 38, 59));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnClose.setBackground(new Color(13, 27, 42));
            }
        });

        btnClose.addActionListener(e -> this.dispose());
        buttonPanel.add(btnClose);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
}
