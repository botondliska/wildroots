package Save;

import Game.GameEngine;
import Animals.Animal;
import Tiles.*;

import java.awt.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SaveGameManager {

    public static void saveGame(GameEngine engine) {
        SaveData saveData = new SaveData();

        // Pénz és sebesség
        saveData.money = engine.getMoney();
        saveData.speed = engine.getCurrentSpeed().name();

        // TILE-ok mentése (Field nem kell)
        Object[][] grid = engine.getGrid();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                Object obj = grid[row][col];
                if (obj instanceof Tile tile) {
                    String type = tile.getClass().getSimpleName().toLowerCase();
                    if (!type.equals("field")) {
                        TileData td = new TileData();
                        td.type = type;
                        td.row = row;
                        td.col = col;
                        saveData.tiles.add(td);
                    }
                }
            }
        }

        // Állatok mentése
        for (Animal animal : engine.getAnimals()) {
            AnimalData ad = new AnimalData();
            Point p = animal.getPosition();
            ad.type = animal.getClass().getSimpleName().toLowerCase();
            ad.row = p.y;
            ad.col = p.x;
            ad.hunger = animal.getHunger();
            ad.thirst = animal.getThirst();
            ad.age = animal.getAge();
            saveData.animals.add(ad);
        }

        // Jeepek mentése
        for (Jeep jeep : engine.getJeeps()) {
            Point p = jeep.getPosition();
            JeepData jd = new JeepData();
            jd.row = p.y;
            jd.col = p.x;
            jd.direction = jeep.getDirection().name();
            jd.passengerCount = jeep.getPassengerCount();
            jd.onTour = jeep.isOnTour();
            saveData.jeeps.add(jd);
        }

        // Fájlba írás
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("savegame.dat"))) {
            oos.writeObject(saveData);
            System.out.println("✅ Játékállás elmentve.");
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("❌ Hiba történt a mentés során.");
        }
    }
}
