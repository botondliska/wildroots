package Animals;

import java.awt.*;

public interface Animal {
    //public void interact(Animal a);
    //public void interact(Tile t);
    public void eat();
    public Point searchForFood();
    public void move();
}