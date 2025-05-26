package Animals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.*;
import Game.GameEngine;
import Tiles.Water;

public class AnimalTest {

    private Animal koala;
    private GameEngine gameEngine;

    @BeforeEach
    public void setUp() {
        gameEngine = new GameEngine();  // Mivel a GameEngine nem volt mockolva, itt feltételezhetjük, hogy az alapértelmezett inicializálást végzi
        koala = new Koala();  // Koala példányosítása
        koala.setEngine(gameEngine);
        koala.setPosition(new Point(5, 5)); // Pozíció beállítása
    }

    @Test
    public void testMoveTo() {
        Point target = new Point(10, 10);
        koala.moveTo(target);
        assertEquals(target, koala.target);
    }

    @Test
    public void testStepTowardTarget() {
        koala.setPosition(new Point(0, 0));
        koala.moveTo(new Point(3, 3));

        // A moveTo után a target koordináták a (3, 3)
        koala.stepTowardTarget();

        // Ellenőrizzük, hogy az állat pozíciója a cél felé mozdult
        assertTrue(koala.getPosition().x > 0 && koala.getPosition().y > 0);
    }

    @Test
    public void testHandleArrivalAtWater() {
        koala.setPosition(new Point(5, 5));

        // Hozzunk létre egy víz objektumot a gameEngine-ben
        gameEngine.getGrid()[5][5] = new Water(); // A megfelelő pozícióban víz objektumot állítunk

        koala.handleArrival();

        // Ellenőrizzük, hogy a thirst csökkent
        assertTrue(koala.getThirst() < 60); // A thirst értéke csökkenni fog
    }

    @Test
    public void testHungerAndThirstIncrease() {
        int initialHunger = koala.getHunger();
        int initialThirst = koala.getThirst();

        koala.onTick(); // Egy ticket léptetünk

        // Ellenőrizzük, hogy az éhség és a szomjúság nőtt
        assertTrue(koala.getHunger() > initialHunger);
        assertTrue(koala.getThirst() > initialThirst);
    }

    @Test
    public void testFindNearestSameSpecies() {
        // Hozzunk létre egy másik Koala példányt a gameEngine-ben
        Animal anotherKoala = new Koala();
        anotherKoala.setPosition(new Point(10, 10));
        gameEngine.addAnimal(anotherKoala); // Feltételezzük, hogy az addAnimal() metódus hozzáadja az állatot a játékhoz

        koala.setPosition(new Point(5, 5));

        Animal nearestBuddy = koala.findNearestSameSpecies();

        // Ellenőrizzük, hogy a nearestBuddy nem null és az állat pozíciója megfelelő
        assertNotNull(nearestBuddy);
        assertEquals(new Point(10, 10), nearestBuddy.getPosition());
    }
}
