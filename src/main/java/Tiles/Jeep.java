package tiles;

import game.*;
import java.awt.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Jeep extends Tile implements Serializable {

    private final List<Tourist> passengers = new ArrayList<>();
    private boolean onTour = false;
    private Direction direction = Direction.RIGHT;
    private Point position;
    private HashSet<String> seenAnimals = new HashSet<>();

    public Jeep() {
        this.type = "Jeep";
    }

    public void logSeenAnimal(String animalName) {
        seenAnimals.add(animalName);
    }

    public HashSet<String> getSeenAnimals() {
        return seenAnimals;
    }

    public void clearSeenAnimals() {
        seenAnimals.clear();
    }

    public void setPosition(Point p) {
        this.position = p;
    }

    public Point getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction dir) {
        this.direction = dir;
    }

    public boolean isFull() {
        return passengers.size() >= 4;
    }

    public void board(Tourist t) {
        if (!isFull()) {
            passengers.add(t);
        }
    }

    public int getPassengerCount() {
        return passengers.size();
    }

    public void endTour() {
        passengers.clear();
        onTour = false;
    }

    public void setOnTour() {
        onTour = true;
    }

    public boolean isOnTour() {
        return onTour;
    }
}
