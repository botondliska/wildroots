import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;
import Animals.*;


public class BottomBarPanel extends JPanel {

    private Image backgroundImage;

    private final Map<String, Integer> itemData = new LinkedHashMap<>() {{
        put("resources/lion.png", 2000);
        put("resources/tiger.png", 3000);
        put("resources/koala.png", 500);
        put("resources/giraffe.png", 1000);
        put("resources/lake.png", 500);
        put("resources/bush.png", 200);
        put("resources/tree.png", 350);
        put("resources/road.png", 100);
        put("resources/jeep.png", 20000);
    }};

    public BottomBarPanel() {
        setLayout(new GridLayout(1, itemData.size(), 30, 0));
        setOpaque(false);
        setPreferredSize(new Dimension(1920, 180));

        backgroundImage = new ImageIcon(getClass().getResource("resources/shop_background.png")).getImage();

        for (Map.Entry<String, Integer> entry : itemData.entrySet()) {
            add(createItemPanel(entry.getKey(), entry.getValue()));
        }
    }

    private JPanel createItemPanel(String imagePath, int price) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setOpaque(false);

        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));
        Image scaledImage = icon.getImage().getScaledInstance(96, 96, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(scaledImage));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);

        iconLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Game.GameEngine.selectedItem = new Gazelle(0,);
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
