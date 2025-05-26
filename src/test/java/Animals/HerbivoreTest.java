package Animals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.*;
import Game.GameEngine;
import Tiles.Bush;
import Tiles.Tree;

public class HerbivoreTest {

    private Herbivore koala;
    private GameEngine gameEngine;

    @BeforeEach
    public void setUp() {
        gameEngine = new GameEngine();  // GameEngine példányosítása
        koala = new Koala();  // Koala példányosítása, amely a Herbivore leszármazottja
        koala.setEngine(gameEngine);
        koala.setPosition(new Point(5, 5)); // Pozíció beállítása

        // Bokor vagy fa elhelyezése a grid-en, amit a koala enni tud
        gameEngine.getGrid()[6][6] = new Bush(); // Bokor létrehozása
        // gameEngine.getGrid()[7][7] = new Tree(new Point(7, 7)); // Fa létrehozása (opcionális, ha szükséges)
    }

    @Test
    public void testHungerAndSeekPlant() {
        koala.setThirst(0);
        koala.setHunger(60); // Az éhség elérte a küszöböt, így a koalának növényre kell vadásznia

        koala.onTick();  // Egy tick előre léptetése

        // Ellenőrizzük, hogy a Koala a legközelebbi növény felé mozdult
        assertEquals(koala.findNearestPlant(koala.getPosition().x,koala.getPosition().y), koala.target);  // A célpontnak a Bush pozíciójának kell lennie
    }

    @Test
    public void testHandleArrivalAtPlant() {
        koala.setPosition(new Point(6, 6)); // A Koala ugyanoda kerül, ahol a növény (Bush)
        koala.handleArrival();  // A Koala megérkezik a növényhez

        // Ellenőrizzük, hogy az éhség csökkent
        assertTrue(koala.getHunger() < 60);  // Az éhség csökkent (50 alá)
    }

    @Test
    public void testOnTickHunger() {
        int initialHunger = koala.getHunger();

        koala.onTick();  // Tick előre léptetése

        // Ellenőrizzük, hogy az éhség növekedett-e
        assertTrue(koala.getHunger() > initialHunger);
    }
}
