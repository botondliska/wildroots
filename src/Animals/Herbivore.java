package Animals;

import Tiles.*;

import java.awt.*;

public abstract class Herbivore extends Animal {
    @Override
    public void onTick() {
        super.onTick(); // thirst frissítés

        if (hunger >= 50) {
            seekPlant();
        }
    }

    protected void seekPlant() {
        if (gameEngine == null || position == null) return;

        Point plant = findNearestPlant(position.y, position.x);
        if (plant != null) {
            System.out.println(name + " növényt keres: " + plant);
            moveTo(plant);
        }
    }

    public Point findNearestPlant(int row, int col) {
        Point nearest = null;
        int minDist = Integer.MAX_VALUE;
        for (Object a : gameEngine.getGrid()) {
            if (a instanceof Bush || a instanceof Tree) {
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

    @Override
    protected void handleArrival() {
        super.handleArrival(); // víz ellenőrzés

        Object obj = gameEngine.getGridObjectAt(position.y, position.x);
        if (obj instanceof Tiles.Bush || obj instanceof Tiles.Tree) {
            hunger = Math.max(hunger - 50, 0);
            System.out.println(name + " evett. Éhség: " + hunger);
        }
    }


}
