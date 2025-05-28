package animals;

import tiles.Water;
import java.awt.Point;
import java.io.Serializable;

public abstract class Animal implements Serializable {
    private String name;
    private int hunger = 60;
    private int thirst = 60;
    private int age = 0;
    private Point position;
    private Point target = null;

    protected game.GameEngine gameEngine;

    protected void moveTo(Point target) {
        this.target = target;
    }


    protected void stepTowardTarget() {
        if (position == null || target == null) return;

        int dx = Integer.compare(target.x, position.x);
        int dy = Integer.compare(target.y, position.y);

        int newX = position.x + dx;
        int newY = position.y + dy;

        position = new Point(newX, newY);

        if (position.equals(target)) {
            handleArrival();
            target = null;
        }
    }

    protected void handleArrival() {
        if (gameEngine == null || position == null) return;

        Object obj = gameEngine.getGridObjectAt(position.y, position.x);

        if (obj instanceof Water) {
            thirst = Math.max(thirst - 50, 0);
        }
    }


    public void setPosition(Point position) {
        this.position = position;
    }

    public void setEngine(game.GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public Point getPosition() {
        return position;
    }

    public void setName(String name) {this.name = name;}
    public String getName() {
        return name;
    }

    public void onTick() {
        hunger++;
        thirst++;
        age++;

        if (thirst >= 50) {
            seekWater();
        }

        if (target != null) {
            stepTowardTarget();
            return;
        }

        if (hunger < 50 && thirst < 50) {
            Animal nearestBuddy = findNearestSameSpecies();
            if (nearestBuddy != null) {
                Point target = findAdjacentFreeCell(nearestBuddy);
                if(target != null) {
                    moveTo(target);
                }
            } else {
                moveRandomly();
            }
        }
    }


    protected void seekWater() {
        if (gameEngine == null || position == null) return;

        Point water = findNearestWater(position.y, position.x);
        if (water != null) {
            moveTo(water);
        }
    }

    public Point findNearestWater(int row, int col) {
        Point nearest = null;
        int minDist = Integer.MAX_VALUE;
        Object[][] grid = gameEngine.getGrid();

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                Object obj = grid[r][c];
                if (obj instanceof Water) {
                    int dist = Math.abs(row - r) + Math.abs(col - c);
                    if (dist < minDist) {
                        minDist = dist;
                        nearest = new Point(c, r);
                    }
                }
            }
        }
        return nearest;
    }

    protected void moveRandomly() {
        if (gameEngine == null) return;

        int row = (int)(Math.random() * 13);
        int col = (int)(Math.random() * 32);

        Point roamTarget = new Point(col, row);
        moveTo(roamTarget);
    }

    protected Animal findNearestSameSpecies() {
        if (gameEngine == null || position == null) return null;

        Animal nearest = null;
        int minDist = Integer.MAX_VALUE;

        for (Animal other : gameEngine.getAnimals()) {
            if (other == this) continue;
            if (!other.getClass().equals(this.getClass())) continue;

            Point otherPos = other.getPosition();
            if (otherPos == null) continue;

            int dist = Math.abs(position.x - otherPos.x) + Math.abs(position.y - otherPos.y);
            if (dist < minDist) {
                minDist = dist;
                nearest = other;
            }
        }
        return nearest;
    }

    protected Point findAdjacentFreeCell(Animal buddy) {
        Point center = buddy.getPosition();
        if (center == null || gameEngine == null) return null;

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;

                int newX = center.x + dx;
                int newY = center.y + dy;

                if (newX < 0 || newY < 0 || newX >= 32 || newY >= 13) continue;

                boolean occupied = false;
                for (Animal a : gameEngine.getAnimals()) {
                    Point pos = a.getPosition();
                    if (pos != null && pos.x == newX && pos.y == newY) {
                        occupied = true;
                        break;
                    }
                }

                if (!occupied && gameEngine.getGridObjectAt(newY, newX) == null) {
                    return new Point(newX, newY);
                }
            }
        }

        return null;
    }

    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    public void setThirst(int thirst) {
        this.thirst = thirst;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHunger() {
        return hunger;
    }
    public int getThirst() {
        return thirst;
    }
    public int getAge() {
        return age;
    }
    public Point getTarget() {return target;}
}
