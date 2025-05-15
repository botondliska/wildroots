package Animals;

public abstract class Animal {
    protected String name;

    protected int hunger = 0;     // 0–100
    protected int thirst = 0;
    protected int age = 0;
    protected boolean resting = false;

    public String getName() {
        return name;
    }

    public void onTick() {
        hunger += 1;
        thirst += 1;
        age += 1;

        if (hunger >= 100 || thirst >= 100) {
            System.out.println(name + " nagyon éhes vagy szomjas!");
            // TODO: halál, egészség csökkenés
        }

        if (!resting && hunger < 50 && thirst < 50) {
            resting = true;
            System.out.println(name + " heverészik.");
        } else if (resting && (hunger >= 50 || thirst >= 50)) {
            resting = false;
            System.out.println(name + " elindul élelem/víz után.");
            // TODO: célkeresés
        }
    }
}
