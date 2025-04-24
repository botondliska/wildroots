import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Animals.Animal;

public class GameGridPanel extends JPanel {

    private final Image background;

    public static final int CELL_SIZE = 60;
    public static final int COLS = 32;
    public static final int ROWS = 13;
    public static final int WIDTH = CELL_SIZE * COLS;
    public static final int HEIGHT = CELL_SIZE * ROWS;

    private final Animal[][] animals = new Animal[ROWS][COLS];

    public GameGridPanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        background = new ImageIcon(getClass().getResource("resources/game_field_background.png")).getImage();
        setOpaque(false);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (Game.GameEngine.selectedItem == null) return;

                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;

                animals[row][col] = Game.GameEngine.selectedItem;
                repaint();
                Game.GameEngine.selectedItem = null;
            }
        });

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
        /*
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (placedIcons[row][col] != null) {
                    g.drawImage(placedIcons[row][col].getImage(),
                            col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE, this);
                }
            }
        }
        */
    }
}
