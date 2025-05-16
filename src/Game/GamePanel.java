package Game;
import Game.GameEngine;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {

    private JLabel moneyLabel;
    private Frame frame;
    private GameEngine gameEngine;

    public GamePanel(Frame f, GameEngine gameEngine) {
        frame = f;
        this.gameEngine = gameEngine;
        setLayout(new BorderLayout());

        GameGridPanel gridPanel = new GameGridPanel(gameEngine);
        gameEngine.setGridPanel(gridPanel);
        add(gridPanel, BorderLayout.CENTER);

        BottomBarPanel bottomBar = new BottomBarPanel(gameEngine);
        add(bottomBar, BorderLayout.SOUTH);

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 30));

        JButton settingsButton = createImageButton("resources/settings_button.png", 72, 72);
        topBar.add(settingsButton, BorderLayout.WEST);

        JPanel moneyPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        moneyPanel.setOpaque(false);

        JLabel coinIcon = new JLabel(new ImageIcon(
                new ImageIcon(getClass().getResource("resources/coin.png"))
                        .getImage().getScaledInstance(72, 72, Image.SCALE_SMOOTH)));

        moneyLabel = new JLabel("30000");
        moneyLabel.setFont(new Font("Arial", Font.BOLD, 72));
        moneyLabel.setForeground(Color.BLACK);

        moneyPanel.add(coinIcon);
        moneyPanel.add(moneyLabel);
        topBar.add(moneyPanel, BorderLayout.CENTER);

        MoodPanel moodPanel = new MoodPanel();
        moodPanel.setOnGameOver(() -> {
            JOptionPane.showMessageDialog(this,
                    "A látogatók elégedettsége teljesen elfogyott!\nA játék véget ért.",
                    "Játék vége",
                    JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        });

        gameEngine.setMoodPanel(moodPanel);
        topBar.add(moodPanel, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        settingsButton.addActionListener(e -> openSettings());
    }

    private void openSettings() {

        Container parent = this.getParent();
        if (parent == null) return;

        SettingsPanel settingsPanel = new SettingsPanel(gameEngine, () -> {
            parent.removeAll();
            parent.add(this, BorderLayout.CENTER);
            parent.revalidate();
            parent.repaint();
        });

        parent.removeAll();
        parent.add(settingsPanel, BorderLayout.CENTER);
        parent.revalidate();
        parent.repaint();
    }



    private JButton createImageButton(String imagePath, int width, int height) {
        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));
        Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        JButton button = new JButton(new ImageIcon(img));
        button.setPreferredSize(new Dimension(width, height));
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        return button;
    }

    public void setMoney(int amount) {
        moneyLabel.setText(String.valueOf(amount));
    }
}
