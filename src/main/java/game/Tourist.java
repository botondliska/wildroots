package game;

import java.io.Serializable;

public class Tourist implements Serializable {
    private static int idCounter = 1;
    private int id;

    public Tourist() {
        this.id = idCounter++;
    }

    @Override
    public String toString() {
        return "Tourist#" + id;
    }
}
