package Game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Animals.Animal;
import Tiles.*;

public class GameGridPanel extends JPanel {

    private final Image background;

    public static final int CELL_SIZE = 60;
    public static final int COLS = 32;
    public static final int ROWS = 13;
    public static final int WIDTH = CELL_SIZE * COLS;
    public static final int HEIGHT = CELL_SIZE * ROWS;
    private final GameEngine gameEngine;

    public GameGridPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        background = new ImageIcon(getClass().getResource("resources/game_field_background.png")).getImage();
        setOpaque(false);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                Object selected = gameEngine.getSelectedItem();
                if (selected == null) return;

                int col = e.getX() / CELL_SIZE;
                int row = e.getY() / CELL_SIZE;

                if (selected instanceof Jeep jeep) {
                    Object tile = gameEngine.getGrid()[row][col];
                    if (!(tile instanceof Road)) {
                        return;
                    }

                    Point p = new Point(col, row);
                    jeep.setPosition(p);
                    jeep.setDirection(Direction.RIGHT);
                    gameEngine.addJeep(jeep);

                    gameEngine.setSelectedItem(null);
                    repaint();
                    return;
                }



                if (selected instanceof Tiles.Tile tile) {
                    tile.setPosition(new Point(col, row));
                    gameEngine.getGrid()[row][col] = selected;
                }


                if (selected instanceof Animal animal) {
                    animal.setPosition(new Point(col, row));
                    animal.setEngine(gameEngine);
                    gameEngine.addAnimal(animal);
                }

                gameEngine.spendMoney(gameEngine.getSelectedItemPrice());
                gameEngine.setSelectedItem(null);
                repaint();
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

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                Object obj = gameEngine.getGrid()[row][col];
                if (obj != null) {
                    String imagePath = getImagePathForObject(obj);
                    if (imagePath != null) {
                        ImageIcon icon = ImageCache.getScaledIcon(imagePath);
                        if (icon != null) {
                            icon.paintIcon(this, g, col * CELL_SIZE, row * CELL_SIZE);
                        }
                    }
                }
            }
        }

        for (Jeep jeep : gameEngine.getJeeps()) {
            Point pos = jeep.getPosition();
            if (pos != null) {
                String imagePath = getImagePathForObject(jeep);
                if (imagePath != null) {
                    ImageIcon icon = ImageCache.getScaledIcon(imagePath);
                    icon.paintIcon(this, g, pos.x * CELL_SIZE, pos.y * CELL_SIZE);
                }
            }
        }

        for (Animal animal : gameEngine.getAnimals()) {
            Point pos = animal.getPosition();
            if (pos == null) continue;

            String imagePath = getImagePathForObject(animal);
            if (imagePath != null) {
                ImageIcon icon = ImageCache.getScaledIcon(imagePath);
                if (icon != null) {
                    icon.paintIcon(this, g, pos.x * CELL_SIZE, pos.y * CELL_SIZE);
                }
            }
        }

    }


    private String getImagePathForObject(Object obj) {
        if (obj instanceof Animals.Koala) return "resources/koala.png";
        if (obj instanceof Animals.Lion) return "resources/lion.png";
        if (obj instanceof Animals.Tiger) return "resources/tiger.png";
        if (obj instanceof Animals.Giraffe) return "resources/giraffe.png";
        if (obj instanceof Tiles.Bush) return "resources/bush.png";
        if (obj instanceof Tiles.Tree) return "resources/tree.png";
        if (obj instanceof Tiles.Water) return "resources/water.png";
        if (obj instanceof Tiles.Road) return "resources/road.png";
        if (obj instanceof Tiles.Jeep) return "resources/jeep.png";
        return null;
    }

}
