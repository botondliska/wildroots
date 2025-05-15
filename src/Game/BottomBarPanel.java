package Game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;
import Animals.*;
import Game.GameEngine;


public class BottomBarPanel extends JPanel {

    private Image backgroundImage;
    private final GameEngine gameEngine;

    private final Map<String, Integer> itemData = new LinkedHashMap<>() {{
        put("lion", 2000);
        put("tiger", 3000);
        put("koala", 500);
        put("giraffe", 1000);
        put("water", 500);
        put("bush", 200);
        put("tree", 350);
        put("road", 100);
        put("jeep", 20000);
    }};


    public BottomBarPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setLayout(new GridLayout(1, itemData.size(), 30, 0));
        setOpaque(false);
        setPreferredSize(new Dimension(1920, 180));

        backgroundImage = new ImageIcon(getClass().getResource("resources/shop_background.png")).getImage();

        for (Map.Entry<String, Integer> entry : itemData.entrySet()) {
            add(createItemPanel(entry.getKey(), entry.getValue()));
        }
    }

    private JPanel createItemPanel(String key, int price) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setOpaque(false);

        ImageIcon icon = new ImageIcon(getClass().getResource("resources/" + key + ".png"));
        Image scaledImage = icon.getImage().getScaledInstance(96, 96, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(scaledImage));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);

        iconLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Object item = ShopItemFactory.createItem(key);
                if (item != null) {
                    gameEngine.setSelectedItem(item);
                    gameEngine.setSelectedItemPrice(price);
                }
            }
        });




        JLabel priceLabel = new JLabel(String.valueOf(price));
        priceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 36));

        panel.add(iconLabel, BorderLayout.CENTER);
        panel.add(priceLabel, BorderLayout.SOUTH);

        return panel;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
