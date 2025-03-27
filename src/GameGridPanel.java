import javax.swing.*;
import java.awt.*;

public class GameGridPanel extends JPanel {

    private final Image background;

    public static final int CELL_SIZE = 60;
    public static final int COLS = 32;
    public static final int ROWS = 13;
    public static final int WIDTH = CELL_SIZE * COLS;
    public static final int HEIGHT = CELL_SIZE * ROWS;

    public GameGridPanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        background = new ImageIcon(getClass().getResource("resources/game_field_background.png")).getImage();
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);

        g.setColor(Color.LIGHT_GRAY);

        for (int i = 0; i <= COLS; i++) {
            g.drawLine(i * CELL_SIZE, 0, i * CELL_SIZE, ROWS * CELL_SIZE);
        }
        for (int j = 0; j <= ROWS; j++) {
            g.drawLine(0, j * CELL_SIZE, COLS * CELL_SIZE, j * CELL_SIZE);
        }
    }
}
