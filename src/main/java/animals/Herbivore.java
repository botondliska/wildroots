package animals;

import tiles.*;

import java.awt.*;

public abstract class Herbivore extends Animal {
    @Override
    public void onTick() {
        super.onTick();

        if (this.getHunger() >= 50) {
            seekPlant();
        }
    }

    protected void seekPlant() {
        if (gameEngine == null || this.getPosition() == null) return;

        Point plant = findNearestPlant(this.getPosition().y, this.getPosition().x);
        if (plant != null) {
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
                    if (pos == null) continue;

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
        super.handleArrival();

        Object obj = gameEngine.getGridObjectAt(this.getPosition().y, this.getPosition().x);
        if (obj instanceof tiles.Bush || obj instanceof tiles.Tree) {
            this.setHunger(Math.max(this.getHunger() - 50, 0));
        }
    }


}
