package Animals;

import Tiles.*;

import java.awt.*;

public abstract class Animal {
    protected String name;
    protected int hunger = 60;
    protected int thirst = 60;
    protected int age = 0;
    protected boolean resting = false;
    protected Point position; // (col, row)
    protected Point target = null;

    protected Game.GameEngine gameEngine; // referenciát kap a GameEngine példányra

    protected void moveTo(Point target) {
        this.target = target;
    }

    protected void stepTowardTarget() {
        if (position == null || target == null) return;

        int dx = Integer.compare(target.x, position.x);
        int dy = Integer.compare(target.y, position.y);

        // Mozgás egy lépést a cél felé
        int newX = position.x + dx;
        int newY = position.y + dy;

        // Frissítés
        position = new Point(newX, newY);
        System.out.println(name + " lépett: (" + newX + ", " + newY + ")");

        // Ha elérte a célt
        if (position.equals(target)) {
            System.out.println(name + " elérte a célját!");
            handleArrival();
            target = null;
            // Itt: enni / inni stb.
        }
    }

    protected void handleArrival() {
        if (gameEngine == null || position == null) return;

        Object obj = gameEngine.getGridObjectAt(position.y, position.x); // fontos: y=row, x=col

        if (obj instanceof Tiles.Water) {
            thirst = Math.max(thirst - 50, 0);
            System.out.println(name + " ivott. Szomjúság: " + thirst);
        }
    }


    public void setPosition(Point position) {
        this.position = position;
    }

    public void setEngine(Game.GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public Point getPosition() {
        return position;
    }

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

        if(target != null) {
            stepTowardTarget();
        }
    }

    protected void seekWater() {
        if (gameEngine == null || position == null) return;

        Point water = findNearestWater(position.y, position.x);
        if (water != null) {
            System.out.println(name + " vízhez tart: " + water);
            moveTo(water);
        }
    }

    public Point findNearestWater(int row, int col) {
        Point nearest = null;
        int minDist = Integer.MAX_VALUE;
        for (Object a : gameEngine.getGrid()) {
            if (a instanceof Water) {
                Point pos = ((Tile) a).getPosition();
                int dist = Math.abs(row - pos.y) + Math.abs(col - pos.x);
                if (dist < minDist) {
                    minDist = dist;
                    nearest = pos;
                }
            }
        }
        return nearest;
    }
}
