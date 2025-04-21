package Tiles;

import java.awt.*;

public abstract class Tile {
    private Point Position;
    private int Age;
    private int Price;

    public Tile(Point Position, int Price) {
        this.Position = Position;
        this.Price = Price;
        this.Age = 0;
    }
    public Point getPosition(){return Position;}
    abstract void interact(Animals.Animal a);
}
