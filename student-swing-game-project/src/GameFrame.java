import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private Player currentPlayer;
    private PlayerService playerService;
    private GameLogic gameLogic;
    private JButton[] buttons;
    private JLabel lblStatus;

    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic = new GameLogic();

        // Use system look and feel for a more modern appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore
        }

        setTitle("Tic-Tac-Toe - Play Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 244, 248));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Status Label (Top)
        lblStatus = new JLabel("Your Turn (Player X)", JLabel.CENTER);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblStatus.setForeground(new Color(27, 38, 59));
        lblStatus.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        mainPanel.add(lblStatus, BorderLayout.NORTH);

        // Game Board (3x3 Grid)
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 8, 8));
        boardPanel.setBackground(new Color(240, 244, 248));

        buttons = new JButton[9];
        for (int i = 0; i < buttons.length; i++) {
            final int index = i;
            buttons[index] = new JButton("");
            buttons[index].setFont(new Font("Comic Sans MS", Font.BOLD, 48)); // Classic large bold text
            buttons[index].setFocusPainted(false);
            buttons[index].setBackground(Color.WHITE);
            buttons[index].setForeground(new Color(13, 27, 42));
            buttons[index].setBorder(BorderFactory.createLineBorder(new Color(200, 214, 229), 2));

            // Custom hover effect for empty cells
            buttons[index].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    if (buttons[index].isEnabled() && buttons[index].getText().isEmpty()) {
                        buttons[index].setBackground(new Color(248, 249, 250));
                    }
                }
                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if (buttons[index].isEnabled() && buttons[index].getText().isEmpty()) {
                        buttons[index].setBackground(Color.WHITE);
                    }
                }
            });

            buttons[index].addActionListener(e -> handlePlayerMove(index));
            boardPanel.add(buttons[index]);
        }
        mainPanel.add(boardPanel, BorderLayout.CENTER);

        // Control Panel (Bottom)
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 15));
        controlPanel.setBackground(new Color(240, 244, 248));

        JButton btnBack = new JButton("Forfeit & Back to Menu");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBack.setForeground(Color.WHITE);
        btnBack.setBackground(new Color(141, 153, 174));
        btnBack.setPreferredSize(new Dimension(380, 40));
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);

        btnBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnBack.setBackground(new Color(173, 181, 189));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnBack.setBackground(new Color(141, 153, 174));
            }
        });

        btnBack.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Forfeiting will count as a LOSE. Are you sure you want to go back to the Main Menu?",
                "Confirm Forfeit",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                finishGame("LOSE");
            }
        });

        controlPanel.add(btnBack);
        mainPanel.add(controlPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void handlePlayerMove(int index) {
        // Make player move using gameLogic
        if (gameLogic.makeMove(index, 'X')) {
            buttons[index].setText("X");
            buttons[index].setForeground(new Color(230, 57, 70)); // Red-ish for player X
            buttons[index].setEnabled(false);

            // Check if player wins
            if (gameLogic.checkWinner('X')) {
                finishGame("WIN");
                return;
            }

            // Check draw
            if (gameLogic.isDraw()) {
                finishGame("DRAW");
                return;
            }

            // Computer's Turn
            lblStatus.setText("Computer's Turn (Player O)...");
            
            // Generate computer move
            int compIndex = gameLogic.computerMove();
            if (compIndex != -1) {
                gameLogic.makeMove(compIndex, 'O');
                buttons[compIndex].setText("O");
                buttons[compIndex].setForeground(new Color(69, 123, 157)); // Blue-ish for computer O
                buttons[compIndex].setEnabled(false);

                // Check if computer wins
                if (gameLogic.checkWinner('O')) {
                    finishGame("LOSE");
                    return;
                }

                // Check draw
                if (gameLogic.isDraw()) {
                    finishGame("DRAW");
                    return;
                }
            }
            
            lblStatus.setText("Your Turn (Player X)");
        }
    }

    private void finishGame(String result) {
        // Update database statistics after game ends
        playerService.updateStatistics(currentPlayer, result);
        
        // Show result message
        String msg = "";
        if (result.equals("WIN")) {
            msg = "Congratulations! You won the game! (+10 Score)";
        } else if (result.equals("LOSE")) {
            msg = "Oops! You lost the game. (+0 Score)";
        } else {
            msg = "It's a draw! Good match! (+3 Score)";
        }
        
        JOptionPane.showMessageDialog(this, msg, "Game Over", JOptionPane.INFORMATION_MESSAGE);

        // Reload the player object to reflect the new statistics in MainMenuFrame
        Player updatedPlayer = playerService.getPlayerById(currentPlayer.getId());
        if (updatedPlayer == null) {
            updatedPlayer = currentPlayer; // fallback
        }

        MainMenuFrame menuFrame = new MainMenuFrame(updatedPlayer);
        menuFrame.setVisible(true);
        this.dispose();
    }
}
