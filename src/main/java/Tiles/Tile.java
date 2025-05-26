package Tiles;

import java.awt.*;
import java.io.Serializable;

public abstract class Tile implements Serializable {
    protected String type;
    private Point position;

    public void setPosition(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }
}
