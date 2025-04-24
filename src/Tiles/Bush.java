package Tiles;
import java.awt.*;

public class Bush extends Tile{
    private TreeType treeType;
    public Bush(Point pos, TreeType tp){
        super(pos,30);
        int price = 0;
        switch(tp){
            case TreeType.Acacia -> price = 30;
            case TreeType.Fever -> price = 50;
            case TreeType.Leopard -> price = 80;
        }
        this.treeType = tp;
    }
    public void interact(Animals.Animal a){

    }
}
enum BushType {
    Acacia,
    Fever,
    Leopard
}
