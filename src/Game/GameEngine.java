package Game;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import Animals.*;

public class GameEngine extends JPanel {

    public Object selectedItem = null;
    private ArrayList<Animal> animals = new ArrayList<>();
    private GameTimeManager timeManager;

    public GameEngine() {
        super();
        setFocusable(true);

        // Időkezelő indítása
        timeManager = new GameTimeManager(this::tick);
        timeManager.start();
    }

    private void tick() {
        for (Animal animal : animals) {
            animal.onTick();
        }
    }

    public void setSpeed(GameTimeManager.Speed speed) {
        timeManager.setSpeed(speed);
    }

    public GameTimeManager.Speed getCurrentSpeed() {
        return timeManager.getCurrentSpeed();
    }

    public void stopTime() {
        timeManager.stop();
    }

    public void setSelectedItem(Object item) {
        this.selectedItem = item;
    }

    public Object getSelectedItem() {
        return selectedItem;
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }
}
