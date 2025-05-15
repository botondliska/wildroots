package Tiles;

import java.awt.*;

public abstract class Tile {
    protected String type;
    private Point position;

    public String getType() {
        return type;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }
}
