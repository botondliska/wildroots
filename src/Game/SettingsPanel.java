package Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SettingsPanel extends JPanel {

    private final Image background;
    private final JLabel speedLabel;
    private final JButton speedButton;
    private final JButton backButton;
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
        speedLabel.setForeground(new Color(26,51,22));
        updateSpeedLabel();
        add(speedLabel);

        speedButton.addActionListener(e -> cycleSpeed());

        backButton = new JButton("Vissza a játékhoz");
        backButton.setBounds(800, 550, 300, 50);
        add(backButton);

        // 💡 Meghívjuk a külső callbacket
        backButton.addActionListener(e -> onBack.run());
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }
}
