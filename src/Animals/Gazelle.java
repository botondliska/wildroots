package Animals;

import Game.GameEngine;

import java.awt.*;

public class Gazelle extends Herbivore{
    public Gazelle(int id, GameEngine ge){
        super(id,50, ge);
    }
    public void interact(Gazelle g){

    }
    //public void interact(Tile t){}
    public void eat(){

    }
    public void update(){}
    public void move(){
        if(this.thirst > 60){
            Point waterPos = searchForWater();
            this.direction = (this.position.x - waterPos.x) / (this.position.y - waterPos.y);
        }else if(this.hunger > 60){
            Point foodPos = searchForWater();
        }
    }
    private Point searchForWater(){
        Tiles.Tile[] tiles = this.gameEngine.getTiles();
        float minDistance = Float.MAX_VALUE;
        Tiles.Tile waterTile = tiles[0];
        for(int i = 0; i < tiles.length; i++){
            int tilex = tiles[i].getPosition().x;
            int tiley = tiles[i].getPosition().y;
            float distance = (float)Math.sqrt((float)Math.pow(this.position.x - tilex,2)+(float)Math.pow(this.position.y - tiley,2));
            if(distance < minDistance){
                minDistance = distance;
                waterTile = tiles[i];
            }
        }
        return waterTile.getPosition();

    }
    public Point searchForFood(){

    }
}
