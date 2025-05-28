package save;

import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

public class SaveData implements Serializable {
    public List<TileData> tiles = new ArrayList<>();
    public List<AnimalData> animals = new ArrayList<>();
    public List<JeepData> jeeps = new ArrayList<>();
    public int money;
    public String speed;
}
