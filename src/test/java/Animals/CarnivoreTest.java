package Animals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.*;
import Game.GameEngine;

public class CarnivoreTest {

    private Carnivore lion;
    private GameEngine gameEngine;
    private Animal herbivore;

    @BeforeEach
    public void setUp() {
        gameEngine = new GameEngine();  // GameEngine példányosítása
        lion = new Lion();  // Lion példányosítása, amely a Carnivore leszármazottja
        lion.setEngine(gameEngine);
        lion.setPosition(new Point(5, 5)); // Pozíció beállítása

        // Létrehozunk egy Herbivore típusú állatot (pl. Koala), amit a Lion prédaként kereshet
        herbivore = new Koala(); // Herbivore példányosítása
        herbivore.setPosition(new Point(6, 6)); // Pozíció beállítása

        // A Herbivore-t hozzáadjuk a játékhoz
        gameEngine.addAnimal(herbivore);
    }

    @Test
    public void testHungerAndSeekPrey() {
        lion.setHunger(60); // Az éhség elérte a küszöböt, így a lion-nak vadásznia kell

        lion.seekPrey();  // Egy tick előre léptetése

        // Ellenőrizzük, hogy a Lion elindult-e a prédára (herbivore-ra)
        assertEquals(new Point(6, 6), lion.target);  // A célpontnak a Herbivore pozíciójának kell lennie
    }

    @Test
    public void testHandleArrivalAtPrey() {
        lion.setPosition(new Point(6, 6)); // A Lion ugyanoda kerül, ahol a prey (Herbivore)
        lion.handleArrival();  // Az állat megérkezik a prédához

        // Ellenőrizzük, hogy a prey el lett-e távolítva, és hogy a Lion éhsége csökkent-e
        assertNull(gameEngine.getAnimalAt(new Point(6, 6)));  // A prey-t el kell távolítani
        assertTrue(lion.getHunger() < 60);  // Az éhség csökkent (60-nál kevesebb)
    }

    @Test
    public void testFindNearestPrey() {
        lion.setPosition(new Point(5, 5));

        // A lion a legközelebbi Herbivore-t (Koala) kell hogy megtalálja
        Point nearestPrey = lion.findNearestPrey(5, 5);

        // Ellenőrizzük, hogy a legközelebbi prey a koala
        assertEquals(new Point(6, 6), nearestPrey);
    }

    @Test
    public void testOnTickHunger() {
        int initialHunger = lion.getHunger();

        lion.onTick();  // Tick előre léptetése

        // Ellenőrizzük, hogy az éhség növekedett-e
        assertTrue(lion.getHunger() > initialHunger);
    }
}
