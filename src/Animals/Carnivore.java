package Animals;

import java.awt.*;

public abstract class Carnivore extends Animal {

    @Override
    public void onTick() {
        super.onTick();

        if (hunger >= 50 && target == null) {
            seekPrey();
        }
    }

    protected void seekPrey() {
        if (gameEngine == null || position == null) return;

        Point nearestPrey = findNearestPrey(position.y, position.x);
        if (nearestPrey != null) {
            System.out.println(name + " vadászni indul: " + nearestPrey);
            moveTo(nearestPrey);
        }
    }

    protected Point findNearestPrey(int row, int col) {
        Point nearest = null;
        int minDist = Integer.MAX_VALUE;

        for (Animal animal : gameEngine.getAnimals()) {
            if (animal instanceof Herbivore && animal.getPosition() != null) {
                int dist = Math.abs(row - animal.getPosition().y) + Math.abs(col - animal.getPosition().x);
                if (dist < minDist) {
                    minDist = dist;
                    nearest = animal.getPosition();
                }
            }
        }

        return nearest;
    }

    @Override
    protected void handleArrival() {
        super.handleArrival(); // víz logika

        // Ellenőrizd, van-e növényevő ezen a mezőn
        Animal prey = gameEngine.getAnimalAt(position);
        if (prey instanceof Herbivore) {
            gameEngine.removeAnimal(prey);
            hunger = Math.max(hunger - 60, 0);
            System.out.println(name + " megevett egy " + prey.getName() + "-t. Éhség: " + hunger);
        }
    }
}
