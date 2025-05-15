package Tiles;

import Game.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Jeep extends Tile {

    private final List<Tourist> passengers = new ArrayList<>();
    private boolean onTour = false;
    private boolean returning = false;
    private Direction direction = Direction.RIGHT;
    private Point position;
    private GameEngine gameEngine;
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

    public boolean isEmpty() {
        return passengers.isEmpty();
    }

    public void board(Tourist t) {
        if (!isFull()) {
            passengers.add(t);
        }
    }

    public int getPassengerCount() {
        return passengers.size();
    }

    public List<Tourist> getPassengers() {
        return passengers;
    }

    public void endTour() {
        passengers.clear();
        onTour = false;
    }

    public void startTour() {
        onTour = true;
    }

    public boolean isOnTour() {
        return onTour;
    }

    public boolean isReturning() {
        return returning;
    }

    public void setReturning(boolean returning) {
        this.returning = returning;
    }

    public void setGameEngine(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }
}
