package animals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Point;
import game.GameEngine;
import tiles.Water;

import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {

    private Animal koala;
    private GameEngine gameEngine;

    @BeforeEach
    public void setUp() {
        gameEngine = new GameEngine();
        koala = new Koala();
        koala.setEngine(gameEngine);
        koala.setPosition(new Point(5, 5));
    }

    @Test
    public void testMoveTo() {
        Point target = new Point(10, 10);
        koala.moveTo(target);
        assertEquals(target, koala.getTarget());
    }

    @Test
    public void testStepTowardTarget() {
        koala.setPosition(new Point(0, 0));
        koala.moveTo(new Point(3, 3));

        koala.stepTowardTarget();

        assertTrue(koala.getPosition().x > 0 && koala.getPosition().y > 0);
    }

    @Test
    public void testHandleArrivalAtWater() {
        koala.setPosition(new Point(5, 5));

        gameEngine.getGrid()[5][5] = new Water();

        koala.handleArrival();

        assertTrue(koala.getThirst() < 60);
    }

    @Test
    public void testHungerAndThirstIncrease() {
        int initialHunger = koala.getHunger();
        int initialThirst = koala.getThirst();

        koala.onTick();

        assertTrue(koala.getHunger() > initialHunger);
        assertTrue(koala.getThirst() > initialThirst);
    }

    @Test
    public void testFindNearestSameSpecies() {
        Animal anotherKoala = new Koala();
        anotherKoala.setPosition(new Point(10, 10));
        gameEngine.addAnimal(anotherKoala);

        koala.setPosition(new Point(5, 5));

        Animal nearestBuddy = koala.findNearestSameSpecies();

        assertNotNull(nearestBuddy);
        assertEquals(new Point(10, 10), nearestBuddy.getPosition());
    }
}
