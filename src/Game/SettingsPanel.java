package Game;
import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {
    private final Image background;
    public SettingsPanel() {
        ImageIcon backgroundImage = new ImageIcon(getClass().getResource("resources/mockup/settings_mockup.png"));
        background = backgroundImage.getImage().getScaledInstance(1920,1080,Image.SCALE_SMOOTH);
        setPreferredSize(new Dimension(1920, 1080));
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }
}
