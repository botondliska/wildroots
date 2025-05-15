package Animals;

import java.awt.*;

public abstract class Carnivore extends Animal {
    @Override
    public void onTick() {
        super.onTick(); // thirst frissítés

        if (hunger >= 50) {
            seekPrey();
        }
    }

    protected void seekPrey() {
        if (gameEngine == null || position == null) return;

        Point prey = findNearestHerbivore(position.y, position.x);
        if (prey != null) {
            System.out.println(name + " prédát keres: " + prey);
            moveTo(prey);
        }
    }

    public Point findNearestHerbivore(int row, int col) {
        Point nearest = null;
        int minDist = Integer.MAX_VALUE;
        for (Animal a : gameEngine.getAnimals()) {
            if (a instanceof Herbivore && a.getPosition() != null) {
                Point pos = a.getPosition();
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

        Animal prey = gameEngine.getAnimalAt(position);
        if (prey instanceof Herbivore) {
            gameEngine.removeAnimal(prey); // elpusztítja
            hunger = Math.max(hunger - 50, 0);
            System.out.println(name + " megevett egy prédát. Éhség: " + hunger);
        }
    }


}
