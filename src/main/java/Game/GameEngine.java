package game;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import animals.*;
import tiles.*;
import save.*;

public class GameEngine extends JPanel {

    private int tickcounter=0;
    private Object selectedItem = null;
    private int selectedItemPrice = 0;
    private ArrayList<Animal> animals = new ArrayList<>();
    private ArrayList<Jeep> jeeps = new ArrayList<>();
    private GameTimeManager timeManager;
    private final Object[][] grid = new Object[13][32];
    private GameGridPanel gameGridPanel;
    private int money = 30000;
    private GamePanel gamePanel;
    private MoodPanel moodPanel;

    public GameEngine() {
        super();
        setFocusable(true);
        generateMap();

        timeManager = new GameTimeManager(this::tick);
        timeManager.start();
    }

    public void generateMap() {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                double rand = Math.random();

                Tile tile = null;

                if (rand < 0.01) {
                    tile = new Water();
                } else if (rand < 0.03) {
                    tile = new Bush();
                } else if (rand < 0.05) {
                    tile = new Tree();
                }

                if (tile != null) {
                    tile.setPosition(new Point(col, row));
                    grid[row][col] = tile;
                }
            }
        }
    }


    public int getMoney() {
        return money;
    }

    public void addMoney(int amount) {
        money += amount;
        if (gamePanel != null) gamePanel.setMoney(money);
    }

    public void spendMoney(int amount) {
        money -= amount;
        if (gamePanel != null) gamePanel.setMoney(money);
    }

    public void setGamePanel(GamePanel panel) {
        this.gamePanel = panel;
    }

    public void setGridPanel(GameGridPanel panel) {
        this.gameGridPanel = panel;
    }

    private void tick() {
        tickcounter++;

        ArrayList<Animal> copy = new ArrayList<>(animals);
        for (Animal animal : copy) {
            animal.onTick();
        }

        if(tickcounter%10==0){
            startJeepTour();
        }

        for (Jeep jeep : new ArrayList<>(jeeps)) {
            if (jeep.isOnTour()) {
                moveJeep(jeep);
            }
        }

        if (gameGridPanel != null) {
            gameGridPanel.repaint();
        }

        checkWinCondition();
    }

    private void startJeepTour() {
        for (Jeep jeep : jeeps) {
            if (!jeep.isOnTour()) {

                int mood = moodPanel.getMood();
                int count = ((int)(Math.random() * mood) % 4) + 1;

                for (int i = 0; i < count; i++) {
                    jeep.board(new Tourist());
                }

                jeep.setOnTour();
                addMoney(count * 500);

                return;
            }
        }
    }


    private void moveJeep(Jeep jeep) {
        if (!jeep.isOnTour()) return;


        Point pos = jeep.getPosition();
        Direction dir = jeep.getDirection();

        logNearbyAnimals(jeep);

        Point forward = nextPoint(pos, dir);
        if (isRoad(forward)) {
            jeep.setPosition(forward);
            return;
        }

        for (Direction turn : getSideDirections(dir)) {
            Point side = nextPoint(pos, turn);
            if (isRoad(side)) {
                jeep.setDirection(turn);
                jeep.setPosition(side);
                return;
            }
        }

        Direction back = dir.opposite();
        Point backPos = nextPoint(pos, back);
        if (isRoad(backPos)) {
            jeep.setDirection(back);
            jeep.setPosition(backPos);

            HashSet<String> seen = jeep.getSeenAnimals();
            int reward = seen.size() * 1000;
            if (reward > 0) {
                addMoney(reward);
            }
            if(moodPanel != null) {
                moodPanel.changeMood((seen.size()-1)*jeep.getPassengerCount());
            }
            jeep.clearSeenAnimals();
            jeep.endTour();
        }
    }


    private void logNearbyAnimals(Jeep jeep) {
        Point pos = jeep.getPosition();
        int radius = 3;

        for (int dy = -radius; dy <= radius; dy++) {
            for (int dx = -radius; dx <= radius; dx++) {
                int nx = pos.x + dx;
                int ny = pos.y + dy;

                if (nx >= 0 && ny >= 0 && ny < grid.length && nx < grid[0].length) {
                    Animal a = getAnimalAt(new Point(nx, ny));
                    if (a != null) {
                        jeep.logSeenAnimal(a.getName());
                    }
                }
            }
        }
    }



    private Point nextPoint(Point pos, Direction dir) {
        return switch (dir) {
            case UP -> new Point(pos.x, pos.y - 1);
            case DOWN -> new Point(pos.x, pos.y + 1);
            case LEFT -> new Point(pos.x - 1, pos.y);
            case RIGHT -> new Point(pos.x + 1, pos.y);
        };
    }

    private boolean isRoad(Point p) {
        if (p.x < 0 || p.y < 0 || p.y >= grid.length || p.x >= grid[0].length) return false;
        return grid[p.y][p.x] instanceof Road;
    }

    private Direction[] getSideDirections(Direction dir) {
        return switch (dir) {
            case UP, DOWN -> new Direction[]{Direction.LEFT, Direction.RIGHT};
            case LEFT, RIGHT -> new Direction[]{Direction.UP, Direction.DOWN};
        };
    }


    public void setSpeed(GameTimeManager.Speed speed) {
        timeManager.setSpeed(speed);
    }

    public GameTimeManager.Speed getCurrentSpeed() {
        return timeManager.getCurrentSpeed();
    }

    public void setSelectedItem(Object item) {
        this.selectedItem = item;
    }

    public void setSelectedItemPrice(int price) {
        this.selectedItemPrice = price;
    }

    public void setMoodPanel(MoodPanel moodPanel) {
        this.moodPanel = moodPanel;
    }

    public Object getSelectedItem() {
        return selectedItem;
    }

    public int getSelectedItemPrice() {
        return selectedItemPrice;
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void addJeep(Jeep jeep) {
        jeeps.add(jeep);
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }

    public ArrayList<Jeep> getJeeps() {
        return jeeps;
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

    public void saveGame(File file) {
        SaveData save = new SaveData();

        save.money = this.money;
        save.speed = getCurrentSpeed().name();

        for (int row = 0; row < 13; row++) {
            for (int col = 0; col < 32; col++) {
                Object obj = grid[row][col];
                if (obj instanceof Tile tile) {
                    TileData td = new TileData();
                    td.type = tile.getClass().getSimpleName().toLowerCase();
                    td.row = row;
                    td.col = col;
                    save.tiles.add(td);
                }
            }
        }

        for (Animal a : animals) {
            AnimalData ad = new AnimalData();
            ad.type = a.getClass().getSimpleName().toLowerCase();
            ad.row = a.getPosition().y;
            ad.col = a.getPosition().x;
            ad.hunger = a.getHunger();
            ad.thirst = a.getThirst();
            ad.age = a.getAge();
            save.animals.add(ad);
        }

        for (Jeep jeep : jeeps) {
            JeepData jd = new JeepData();
            jd.row = jeep.getPosition().y;
            jd.col = jeep.getPosition().x;
            jd.direction = jeep.getDirection().name();
            jd.passengerCount = jeep.getPassengerCount();
            jd.onTour = jeep.isOnTour();
            save.jeeps.add(jd);
        }

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(save);
            System.out.println("Játék elmentve: " + file.getName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void checkWinCondition() {
        int goal = switch (GameDifficulty.currentDifficulty) {
            case EASY -> 100_000;
            case NORMAL -> 500_000;
            case HARD -> 10_000_000;
        };

        if (money >= goal) {
            timeManager.stop();
            JOptionPane.showMessageDialog(this,
                    "🎉 Gratulálunk, megnyerted a játékot!\nElért vagyon: " + money + " Ft",
                    "Győzelem!",
                    JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }


}
