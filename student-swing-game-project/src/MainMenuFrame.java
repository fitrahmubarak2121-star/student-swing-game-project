import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {
    private Player currentPlayer;
    private JButton btnStartGame;
    private JButton btnStatistics;
    private JButton btnTopScorers;
    private JButton btnExit;

    public MainMenuFrame(Player player) {
        this.currentPlayer = player;

        // Use system look and feel for a more modern appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore
        }

        setTitle("Tic-Tac-Toe - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 248));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Header Panel (Welcome Message)
        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headerPanel.setBackground(new Color(240, 244, 248));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel lblTitle = new JLabel("TIC-TAC-TOE", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(new Color(27, 38, 59));

        JLabel lblWelcome = new JLabel("Welcome, " + currentPlayer.getUsername() + "!", JLabel.CENTER);
        lblWelcome.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        lblWelcome.setForeground(new Color(65, 90, 119));

        headerPanel.add(lblTitle);
        headerPanel.add(lblWelcome);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Menu Buttons Panel (GridLayout with vertical spacing)
        JPanel menuPanel = new JPanel(new GridLayout(4, 1, 0, 15));
        menuPanel.setBackground(new Color(240, 244, 248));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Helper method to create styled buttons
        btnStartGame = createMenuButton("Start Game", new Color(13, 27, 42));
        btnStatistics = createMenuButton("View My Statistics", new Color(65, 90, 119));
        btnTopScorers = createMenuButton("View Top 5 Scorers", new Color(65, 90, 119));
        btnExit = createMenuButton("Exit Game", new Color(141, 153, 174));

        menuPanel.add(btnStartGame);
        menuPanel.add(btnStatistics);
        menuPanel.add(btnTopScorers);
        menuPanel.add(btnExit);

        mainPanel.add(menuPanel, BorderLayout.CENTER);

        // Action Listeners
        btnStartGame.addActionListener(e -> {
            GameFrame gameFrame = new GameFrame(currentPlayer);
            gameFrame.setVisible(true);
            this.dispose();
        });

        btnStatistics.addActionListener(e -> {
            StatisticsFrame statisticsFrame = new StatisticsFrame(currentPlayer);
            statisticsFrame.setVisible(true);
        });

        btnTopScorers.addActionListener(e -> {
            TopScorersFrame topFrame = new TopScorersFrame();
            topFrame.setVisible(true);
        });

        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to exit the application?", 
                "Exit", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(mainPanel);
    }

    private JButton createMenuButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(baseColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(200, 45));

        // Hover effect
        Color hoverColor = baseColor.brighter();
        if (baseColor.equals(new Color(13, 27, 42))) {
            hoverColor = new Color(27, 38, 59);
        } else if (baseColor.equals(new Color(65, 90, 119))) {
            hoverColor = new Color(119, 141, 169);
        } else if (baseColor.equals(new Color(141, 153, 174))) {
            hoverColor = new Color(173, 181, 189);
        }
        
        final Color finalHover = hoverColor;
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(finalHover);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });

        return button;
    }
}
