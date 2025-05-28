package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import animals.Koala;
import tiles.Road;
import tiles.Jeep;
import java.awt.Point;

public class GameEngineTest {

    private GameEngine engine;

    @BeforeEach
    void setUp() {
        engine = new GameEngine();
    }

    @Test
    void testInitialMoney() {
        assertEquals(30000, engine.getMoney());
    }

    @Test
    void testAddMoney() {
        engine.addMoney(5000);
        assertEquals(35000, engine.getMoney());
    }

    @Test
    void testSpendMoney() {
        engine.spendMoney(1000);
        assertEquals(29000, engine.getMoney());
    }

    @Test
    void testAddAnimal() {
        Koala koala = new Koala();
        koala.setPosition(new Point(5, 5));
        engine.addAnimal(koala);
        assertTrue(engine.getAnimals().contains(koala));
    }

    @Test
    void testAddJeep() {
        Jeep jeep = new Jeep();
        jeep.setPosition(new Point(2, 2));
        engine.addJeep(jeep);
        assertTrue(engine.getJeeps().contains(jeep));
    }

    @Test
    void testGridPlacement() {
        Road road = new Road();
        road.setPosition(new Point(3, 3));
        engine.getGrid()[3][3] = road;
        assertTrue(engine.getGrid()[3][3] instanceof Road);
    }

    @Test
    void testGetAnimalAt() {
        Koala koala = new Koala();
        Point position = new Point(10, 10);
        koala.setPosition(position);
        engine.addAnimal(koala);
        assertEquals(koala, engine.getAnimalAt(position));
    }
}
