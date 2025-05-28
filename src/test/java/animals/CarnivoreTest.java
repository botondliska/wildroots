package animals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;
import game.GameEngine;

public class CarnivoreTest {

    private Carnivore lion;
    private GameEngine gameEngine;
    private Animal herbivore;

    @BeforeEach
    public void setUp() {
        gameEngine = new GameEngine();
        lion = new Lion();
        lion.setEngine(gameEngine);
        lion.setPosition(new Point(5, 5));

        herbivore = new Koala();
        herbivore.setPosition(new Point(6, 6));

        gameEngine.addAnimal(herbivore);
    }

    @Test
    public void testHungerAndSeekPrey() {
        lion.setHunger(60);

        lion.seekPrey();

        assertEquals(new Point(6, 6), lion.getTarget());
    }

    @Test
    public void testHandleArrivalAtPrey() {
        lion.setPosition(new Point(6, 6));
        lion.handleArrival();

        assertNull(gameEngine.getAnimalAt(new Point(6, 6)));
        assertTrue(lion.getHunger() < 60);
    }

    @Test
    public void testFindNearestPrey() {
        lion.setPosition(new Point(5, 5));

        Point nearestPrey = lion.findNearestPrey(5, 5);

        assertEquals(new Point(6, 6), nearestPrey);
    }

    @Test
    public void testOnTickHunger() {
        int initialHunger = lion.getHunger();

        lion.onTick();

        assertTrue(lion.getHunger() > initialHunger);
    }
}
