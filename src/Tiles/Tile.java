package Tiles;

import java.awt.*;

public abstract class Tile {
    protected String type;
    private Point position;

    public String getType() {
        return type;
    }

    public Point getPosition() {
        return position;
    }
}
