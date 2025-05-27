package game;
import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ImageCache {
    private static final Map<String, ImageIcon> cache = new HashMap<>();
    private static final int TARGET_WIDTH = 60;
    private static final int TARGET_HEIGHT = 60;

    public static ImageIcon getScaledIcon(String path) {
        if (cache.containsKey(path)) {
            return cache.get(path);
        }

        URL url = ImageCache.class.getResource(path);
        if (url == null) {
            System.err.println("Nem található kép: " + path);
            return null;
        }

        ImageIcon original = new ImageIcon(url);
        Image scaled = original.getImage().getScaledInstance(TARGET_WIDTH, TARGET_HEIGHT, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaled);
        cache.put(path, scaledIcon);

        return scaledIcon;
    }
}
