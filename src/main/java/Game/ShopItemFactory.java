package game;
import animals.*;
import tiles.*;

public class ShopItemFactory {
    public static Object createItem(String key) {
        return switch (key) {
            case "lion" -> new Lion();
            case "tiger" -> new Tiger();
            case "koala" -> new Koala();
            case "giraffe" -> new Giraffe();
            case "water" -> new Water();
            case "bush" -> new Bush();
            case "tree" -> new Tree();
            case "road" -> new Road();
            case "jeep" -> new Jeep();
            default -> null;
        };
    }
}
