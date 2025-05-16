package Game;

public class Tourist {
    private static int idCounter = 1;
    private int id;

    public Tourist() {
        this.id = idCounter++;
    }

    @Override
    public String toString() {
        return "Tourist#" + id;
    }
}
