package game;

import animals.*;
import save.AnimalData;
import save.JeepData;
import save.SaveData;
import save.TileData;
import tiles.*;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class LoadGameManager {

    public static GameEngine loadGame() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Válaszd ki a mentett játék fájlt");
        int result = fileChooser.showOpenDialog(null);

        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("❌ Betöltés megszakítva.");
            return null;
        }

        File selectedFile = fileChooser.getSelectedFile();
        SaveData saveData = null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(selectedFile))) {
            saveData = (SaveData) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Nem sikerült betölteni a fájlt.", "Hiba", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if (saveData == null) return null;

        GameEngine engine = new GameEngine();

        // Pénz
        engine.addMoney(saveData.money - engine.getMoney());

        // Sebesség
        try {
            GameTimeManager.Speed speed = GameTimeManager.Speed.valueOf(saveData.speed);
            engine.setSpeed(speed);
        } catch (IllegalArgumentException e) {
            engine.setSpeed(GameTimeManager.Speed.HOUR);
        }

        // TILE-ok betöltése
        for (TileData td : saveData.tiles) {
            Tile tile = switch (td.type) {
                case "water" -> new Water();
                case "bush" -> new Bush();
                case "tree" -> new Tree();
                case "road" -> new Road();
                default -> null;
            };
            if (tile != null) {
                tile.setPosition(new Point(td.col, td.row));
                engine.getGrid()[td.row][td.col] = tile;
            }
        }

        // Állatok betöltése
        for (AnimalData ad : saveData.animals) {
            Animal animal = switch (ad.type) {
                case "lion" -> new Lion();
                case "tiger" -> new Tiger();
                case "koala" -> new Koala();
                case "giraffe" -> new Giraffe();
                default -> null;
            };
            if (animal != null) {
                animal.setPosition(new Point(ad.col, ad.row));
                animal.setEngine(engine);
                animal.setHunger(ad.hunger);
                animal.setThirst(ad.thirst);
                animal.setAge(ad.age);
                engine.addAnimal(animal);
            }
        }

        // Jeepek betöltése
        for (JeepData jd : saveData.jeeps) {
            Jeep jeep = new Jeep();
            jeep.setPosition(new Point(jd.col, jd.row));
            jeep.setDirection(Direction.valueOf(jd.direction));
            if (jd.onTour) jeep.setOnTour();
            for (int i = 0; i < jd.passengerCount; i++) {
                jeep.board(new Tourist());
            }
            engine.addJeep(jeep);
        }

        System.out.println("✅ Játékállás betöltve: " + selectedFile.getName());
        return engine;
    }
}
