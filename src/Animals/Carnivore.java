package Animals;

import java.awt.*;

public abstract class Carnivore {
    private Point position;
    private int id;
    private int age;
    private int price;
    private int health;
    private int hunger;
    private int thirst;
    public Carnivore(int id,int price){
        this.id = id;
        this.age = 0;
        this.price= price;
        this.health = 100;
        this.hunger = 0;
        this.thirst = 0;
    }
    public abstract void interact();
    public abstract void update();
    public abstract void move();
    //public void Eat(Tree t){}
    //public void Eat(Bush b){}
    public abstract void searchForFood();
}
