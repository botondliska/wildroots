package tiles;

import game.Tourist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;

public class JeepTest {

    private Jeep jeep;

    @BeforeEach
    public void setUp() {
        jeep = new Jeep();
        jeep.setPosition(new Point(5, 5));
    }

    @Test
    public void testSetPositionAndGetPosition() {
        Point newPosition = new Point(10, 10);
        jeep.setPosition(newPosition);

        assertEquals(newPosition, jeep.getPosition());
    }

    @Test
    public void testLogSeenAnimal() {
        String animalName = "Lion";
        jeep.logSeenAnimal(animalName);

        assertTrue(jeep.getSeenAnimals().contains(animalName));
    }

    @Test
    public void testClearSeenAnimals() {
        jeep.logSeenAnimal("Lion");
        jeep.clearSeenAnimals();

        assertTrue(jeep.getSeenAnimals().isEmpty());
    }

    @Test
    public void testBoardPassenger() {
        Tourist tourist = new Tourist();
        jeep.board(tourist);

        assertEquals(1, jeep.getPassengerCount());
    }

    @Test
    public void testIsFull() {
        Tourist tourist1 = new Tourist();
        Tourist tourist2 = new Tourist();
        Tourist tourist3 = new Tourist();
        Tourist tourist4 = new Tourist();
        Tourist tourist5 = new Tourist();

        jeep.board(tourist1);
        jeep.board(tourist2);
        jeep.board(tourist3);
        jeep.board(tourist4);

        // Ellenőrizzük, hogy a jeep tele van-e
        assertTrue(jeep.isFull());

        // Túl sok utas nem tud beszállni
        jeep.board(tourist5);
        assertEquals(4, jeep.getPassengerCount());
    }

    @Test
    public void testSetAndGetDirection() {
        jeep.setDirection(Direction.LEFT);

        assertEquals(Direction.LEFT, jeep.getDirection());
    }

    @Test
    public void testOnTour() {

        assertFalse(jeep.isOnTour());

        jeep.setOnTour();

        assertTrue(jeep.isOnTour());

        jeep.endTour();

        assertFalse(jeep.isOnTour());
    }
}
