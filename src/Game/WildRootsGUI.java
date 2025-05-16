package Game;

import Save.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class WildRootsGUI {
    private JFrame frame;
    private Game.GameEngine gameEngine;
    private JPanel menuPanel;

    public WildRootsGUI() {
        frame = new JFrame("WildRoots");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);

        frame.getContentPane().setBackground(new Color(0,0,0,0));
        setCustomCursor();
        setBackground();
        createMenu();
        frame.setVisible(true);
    }

    private void setCustomCursor() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Image cursorImage = new ImageIcon(getClass().getResource("resources/cursor.png")).getImage();
        Point hotspot = new Point(0, 0);
        Cursor customCursor = toolkit.createCustomCursor(cursorImage, hotspot, "Custom Cursor");

        frame.setCursor(customCursor);
    }

    private void setBackground() {
        ImageIcon backgroundIcon = new ImageIcon(getClass().getResource("resources/background.png"));
        Image scaledImage = backgroundIcon.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        Image backgroundImage = scaledImage;

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        };

        backgroundPanel.setLayout(new BorderLayout());
        frame.setContentPane(backgroundPanel);
    }


    private void createMenu() {
        menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel,BoxLayout.Y_AXIS));
        menuPanel.setBackground(new Color(0,0,0,0));
        menuPanel.setOpaque(false);

        JButton newGameButton = createImageButton("resources/start_game.png");
        JButton continueButton = createImageButton("resources/continue.png");
        JButton settingsButton = createImageButton("resources/settings.png");
        JButton exitButton = createImageButton("resources/exit.png");

        newGameButton.addActionListener(e -> startNewGame());
        continueButton.addActionListener(e -> continueGame());
        settingsButton.addActionListener(e -> settings());
        exitButton.addActionListener(e -> System.exit(0));

        menuPanel.add(newGameButton);
        menuPanel.add(continueButton);
        menuPanel.add(settingsButton);
        menuPanel.add(exitButton);

        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.setOpaque(false);
        wrapperPanel.add(menuPanel);

        frame.getContentPane().add(wrapperPanel, BorderLayout.CENTER);
    }



    private JButton createImageButton(String imagePath) {
        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));
        Image img = icon.getImage().getScaledInstance(360, 110, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JButton button = new JButton(scaledIcon);
        button.setPreferredSize(new Dimension(360, 110));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(new Color(0, 0, 0, 0));

        return button;
    }

    private void startNewGame() {
        frame.getContentPane().removeAll();

        gameEngine = new GameEngine();

        GamePanel gamePanel = new GamePanel(frame,gameEngine);
        gameEngine.setGamePanel(gamePanel);
        frame.getContentPane().add(gamePanel);

        frame.revalidate();
        frame.repaint();
    }


    private void continueGame() {
        GameEngine loadedEngine = LoadGameManager.loadGame();

        if (loadedEngine != null) {
            GamePanel gamePanel = new GamePanel(frame, loadedEngine);
            loadedEngine.setGamePanel(gamePanel);

            // MoodPanel beállítása, ha van ilyen a GamePanelen belül
            for (Component c : gamePanel.getComponents()) {
                if (c instanceof JPanel panel) {
                    for (Component inner : panel.getComponents()) {
                        if (inner instanceof MoodPanel moodPanel) {
                            loadedEngine.setMoodPanel(moodPanel);
                        }
                    }
                }
            }

            frame.getContentPane().removeAll();
            frame.getContentPane().add(gamePanel);
            frame.revalidate();
            frame.repaint();

            System.out.println("✅ Játék betöltve és elindítva.");
        } else {
            JOptionPane.showMessageDialog(frame, "Nem sikerült betölteni a mentést.", "Hiba", JOptionPane.ERROR_MESSAGE);
        }
    }




    private void settings() {
        JPanel settingsPanel = new JPanel();
        settingsPanel.setLayout(null);
        settingsPanel.setOpaque(false);
        settingsPanel.setPreferredSize(new Dimension(1920, 1080));

        JButton difficultyButton = new JButton("Nehézség váltása");
        difficultyButton.setBounds(800, 400, 300, 50);
        settingsPanel.add(difficultyButton);

        JLabel difficultyLabel = new JLabel("", SwingConstants.CENTER);
        difficultyLabel.setBounds(800, 470, 300, 30);
        difficultyLabel.setFont(new Font("Arial", Font.BOLD, 24));
        difficultyLabel.setForeground(new Color(26, 51, 22));
        updateDifficultyLabel(difficultyLabel);
        settingsPanel.add(difficultyLabel);

        difficultyButton.addActionListener(e -> {
            GameDifficulty.currentDifficulty = switch (GameDifficulty.currentDifficulty) {
                case EASY -> Difficulty.NORMAL;
                case NORMAL -> Difficulty.HARD;
                case HARD -> Difficulty.EASY;
            };
            updateDifficultyLabel(difficultyLabel);
        });

        JButton backButton = new JButton("Vissza a főmenübe");
        backButton.setBounds(800, 530, 300, 50);
        backButton.addActionListener(e -> {
            frame.getContentPane().removeAll();
            setBackground();
            createMenu();
            frame.revalidate();
            frame.repaint();
        });
        settingsPanel.add(backButton);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(settingsPanel);
        frame.revalidate();
        frame.repaint();
    }

    private void updateDifficultyLabel(JLabel label) {
        String text = switch (GameDifficulty.currentDifficulty) {
            case EASY -> "Nehézség: KÖNNYŰ";
            case NORMAL -> "Nehézség: NORMÁL";
            case HARD -> "Nehézség: NEHÉZ";
        };
        label.setText(text);
    }

}
