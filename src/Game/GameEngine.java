package Game;
import javax.swing.*;
import java.awt.*;
import Animals.Animal;
import Tiles.Water;

public class GameEngine extends JPanel{

    public static Animal selectedItem = null;
    private Tiles.Tile[][] tiles;

    public GameEngine() {
        super();
        setFocusable(true);
    }

    public void generateMap(){
        tiles = new Tiles.Tile[13][32];
        for(int i=0;i<13;++i){
            for(int j=0;j<32;++j){
                int x = (int)(Math.random()*100);
                if(x<4){
                    tiles[i][j] = new Water(new Point(i,j));
                }
            }
        }
    }

    public Tiles.Tile[] getTiles() {
        Tiles.Tile[] temp = new Tiles.Tile[32*13];
        for(int i=0;i<13;++i){
            for(int j=0;j<32;++j){
                temp[i*32+j]=tiles[i][j];
            }
        }
        return temp;
    }
}