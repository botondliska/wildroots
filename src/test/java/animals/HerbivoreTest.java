package animals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;
import game.GameEngine;
import tiles.Bush;

public class HerbivoreTest {

    private Herbivore koala;
    private GameEngine gameEngine;

    @BeforeEach
    public void setUp() {
        gameEngine = new GameEngine();
        koala = new Koala();
        koala.setEngine(gameEngine);
        koala.setPosition(new Point(5, 5));

        gameEngine.getGrid()[6][6] = new Bush();
    }

    @Test
    public void testHungerAndSeekPlant() {
        koala.setThirst(0);
        koala.setHunger(60);

        koala.onTick();

        assertEquals(koala.findNearestPlant(koala.getPosition().x,koala.getPosition().y), koala.getTarget());
    }

    @Test
    public void testHandleArrivalAtPlant() {
        koala.setPosition(new Point(6, 6));
        koala.handleArrival();

        assertTrue(koala.getHunger() < 60);
    }

    @Test
    public void testOnTickHunger() {
        int initialHunger = koala.getHunger();

        koala.onTick();

        assertTrue(koala.getHunger() > initialHunger);
    }
}
