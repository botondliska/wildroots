package Game;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import Animals.*;

public class GameEngine extends JPanel {

    public Object selectedItem = null;
    private ArrayList<Animal> animals = new ArrayList<>();
    private GameTimeManager timeManager;
    private final Object[][] grid = new Object[13][32];
    private GameGridPanel gameGridPanel;

    public GameEngine() {
        super();
        setFocusable(true);

        // Időkezelő indítása
        timeManager = new GameTimeManager(this::tick);
        timeManager.start();
    }

    public void setGridPanel(GameGridPanel panel) {
        this.gameGridPanel = panel;
    }

    private void tick() {
        System.out.println("tick");
        for (Animal animal : animals) {
            animal.onTick();
        }

        if (gameGridPanel != null) {
            gameGridPanel.repaint();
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

    public ArrayList<Animal> getAnimals() {
        return animals;
    }

    public Object[][] getGrid() {
        return grid;
    }

    public Object getGridObjectAt(int row, int col) {
        if (row < 0 || row >= 13 || col < 0 || col >= 32) return null;
        return grid[row][col];
    }

    public Animal getAnimalAt(Point p) {
        for (Animal a : animals) {
            if (a.getPosition() != null && a.getPosition().equals(p)) {
                return a;
            }
        }
        return null;
    }

    public void removeAnimal(Animal a) {
        animals.remove(a);
    }

}
