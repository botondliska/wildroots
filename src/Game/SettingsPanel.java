package Game;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class SettingsPanel extends JPanel {

    private final Image background;
    private final JLabel speedLabel;
    private final JButton speedButton;
    private final JButton backButton;
    private final JButton saveButton;
    private final JButton exitButton;
    private final GameEngine gameEngine;

    public SettingsPanel(GameEngine gameEngine, Runnable onBack) {
        this.gameEngine = gameEngine;

        ImageIcon backgroundImage = new ImageIcon(getClass().getResource("resources/settings_background.png"));
        background = backgroundImage.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH);
        setPreferredSize(new Dimension(1920, 1080));
        setLayout(null);

        speedButton = new JButton("Sebesség váltása");
        speedButton.setBounds(800, 400, 300, 60);
        add(speedButton);

        speedLabel = new JLabel("", SwingConstants.CENTER);
        speedLabel.setBounds(800, 470, 300, 40);
        speedLabel.setFont(new Font("Arial", Font.BOLD, 24));
        speedLabel.setForeground(new Color(26, 51, 22));
        updateSpeedLabel();
        add(speedLabel);

        speedButton.addActionListener(e -> cycleSpeed());

        saveButton = new JButton("Játék mentése");
        saveButton.setBounds(800, 530, 300, 50);
        saveButton.addActionListener(e -> saveGame());
        add(saveButton);

        backButton = new JButton("Vissza a játékhoz");
        backButton.setBounds(800, 600, 300, 50);
        backButton.addActionListener(e -> onBack.run());
        add(backButton);

        exitButton = new JButton("Kilépés a játékból");
        exitButton.setBounds(800, 670, 300, 50);
        add(exitButton);
        exitButton.addActionListener(e -> {
            System.exit(0);
        });

    }

    private void cycleSpeed() {
        GameTimeManager.Speed current = gameEngine.getCurrentSpeed();
        GameTimeManager.Speed next = switch (current) {
            case HOUR -> GameTimeManager.Speed.DAY;
            case DAY -> GameTimeManager.Speed.WEEK;
            case WEEK -> GameTimeManager.Speed.HOUR;
        };
        gameEngine.setSpeed(next);
        updateSpeedLabel();
    }

    private void updateSpeedLabel() {
        String labelText = switch (gameEngine.getCurrentSpeed()) {
            case HOUR -> "Sebesség: ÓRA";
            case DAY -> "Sebesség: NAP";
            case WEEK -> "Sebesség: HÉT";
        };
        speedLabel.setText(labelText);
    }

    private void saveGame() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Játék mentése");

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();

            if (!selectedFile.getName().endsWith(".sav")) {
                selectedFile = new File(selectedFile.getAbsolutePath() + ".sav");
            }

            try {
                gameEngine.saveGame(selectedFile);
                JOptionPane.showMessageDialog(this, "Játék sikeresen elmentve!", "Mentés", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hiba a mentés során: " + ex.getMessage(), "Hiba", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }
}
