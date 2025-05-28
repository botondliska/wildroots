package animals;

import java.awt.*;

public abstract class Carnivore extends Animal {

    @Override
    public void onTick() {
        super.onTick();

        if (this.getHunger() >= 50 && this.getTarget() == null) {
            seekPrey();
        }
    }

    protected void seekPrey() {
        if (gameEngine == null || this.getPosition() == null) return;

        Point nearestPrey = findNearestPrey(this.getPosition().y, this.getPosition().x);
        if (nearestPrey != null) {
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
        super.handleArrival();

        Animal prey = gameEngine.getAnimalAt(this.getPosition());
        if (prey instanceof Herbivore) {
            gameEngine.removeAnimal(prey);
            this.setHunger(Math.max(this.getHunger() - 60, 0));
        }
    }
}
