package Tiles;

import Game.Tourist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.*;

public class JeepTest {

    private Jeep jeep;

    @BeforeEach
    public void setUp() {
        jeep = new Jeep();  // Jeep példányosítása
        jeep.setPosition(new Point(5, 5));  // Jeep pozíció beállítása
    }

    @Test
    public void testSetPositionAndGetPosition() {
        Point newPosition = new Point(10, 10);
        jeep.setPosition(newPosition);

        // Ellenőrizzük, hogy a pozíció megfelelően lett beállítva
        assertEquals(newPosition, jeep.getPosition());
    }

    @Test
    public void testLogSeenAnimal() {
        String animalName = "Lion";
        jeep.logSeenAnimal(animalName);

        // Ellenőrizzük, hogy az állat neve bekerült a naplóba
        assertTrue(jeep.getSeenAnimals().contains(animalName));
    }

    @Test
    public void testClearSeenAnimals() {
        jeep.logSeenAnimal("Lion");
        jeep.clearSeenAnimals();

        // Ellenőrizzük, hogy a napló törlődött
        assertTrue(jeep.getSeenAnimals().isEmpty());
    }

    @Test
    public void testBoardPassenger() {
        Tourist tourist = new Tourist();  // Feltételezve, hogy létezik Tourist osztály
        jeep.board(tourist);

        // Ellenőrizzük, hogy az utas fel lett-e szállítva
        assertEquals(1, jeep.getPassengerCount());
    }

    @Test
    public void testIsFull() {
        Tourist tourist1 = new Tourist();
        Tourist tourist2 = new Tourist();
        Tourist tourist3 = new Tourist();
        Tourist tourist4 = new Tourist();
        Tourist tourist5 = new Tourist();  // Ez már túl sok utas lesz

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

        // Ellenőrizzük, hogy az irány megfelelően lett beállítva
        assertEquals(Direction.LEFT, jeep.getDirection());
    }

    @Test
    public void testOnTour() {
        // Ellenőrizzük, hogy alapértelmezés szerint nincs túra
        assertFalse(jeep.isOnTour());

        jeep.setOnTour();  // Elindítjuk a túrát

        // Ellenőrizzük, hogy a jeep túrán van-e
        assertTrue(jeep.isOnTour());

        jeep.endTour();  // Befejezzük a túrát

        // Ellenőrizzük, hogy a túra befejeződött-e
        assertFalse(jeep.isOnTour());
    }
}
