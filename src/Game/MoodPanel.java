package Game;
import javax.swing.*;
import java.awt.*;

public class MoodPanel extends JPanel {

    private JProgressBar moodBar;
    private JLabel moodIcon;
    private Runnable onGameOver;

    private final ImageIcon happyIcon = new ImageIcon(
            new ImageIcon(getClass().getResource("resources/happy.png"))
                    .getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH));
    private final ImageIcon casualIcon = new ImageIcon(
            new ImageIcon(getClass().getResource("resources/casual.png"))
                    .getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH));
    private final ImageIcon angryIcon = new ImageIcon(
            new ImageIcon(getClass().getResource("resources/angry.png"))
                    .getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH));

    public MoodPanel() {
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setOpaque(false);

        moodBar = new JProgressBar(0, 100) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int width = getWidth();
                int height = getHeight();
                int arc = 15;

                g2.setColor(Color.LIGHT_GRAY);
                g2.fillRoundRect(0, 0, width, height, arc, arc);

                int fillWidth = (int)(width * getPercentComplete());
                g2.setColor(new Color(173, 216, 230));
                g2.fillRoundRect(0, 0, fillWidth, height, arc, arc);

                g2.setColor(new Color(139, 69, 19));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(0, 0, width - 1, height - 1, arc, arc);
            }
        };
        moodBar.setOpaque(false);
        moodBar.setBorderPainted(false);
        moodBar.setStringPainted(false);
        moodBar.setValue(50);
        moodBar.setPreferredSize(new Dimension(150, 80));

        moodIcon = new JLabel(casualIcon);

        add(moodBar);
        add(Box.createHorizontalStrut(30));
        add(moodIcon);
    }

    public void changeMood(int value) {
        int newMood = moodBar.getValue() + value;
        newMood = Math.max(0, Math.min(100, newMood));
        moodBar.setValue(newMood);

        if (newMood < 30) {
            moodIcon.setIcon(angryIcon);
        } else if (newMood < 70) {
            moodIcon.setIcon(casualIcon);
        } else {
            moodIcon.setIcon(happyIcon);
        }

        if (newMood == 0 && onGameOver != null) {
            onGameOver.run();
        }
    }


    public int getMood() {
        return moodBar.getValue();
    }

    public void setOnGameOver(Runnable onGameOver) {
        this.onGameOver = onGameOver;
    }
}
