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
        Object[][] grid = gameEngine.getGrid();
        Point nearest = null;
        int minDist = Integer.MAX_VALUE;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                Object obj = grid[r][c];
                if (obj instanceof Bush || obj instanceof Tree) {
                    Point pos = ((Tile) obj).getPosition();
                    if (pos == null) continue; // biztos, ami biztos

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
