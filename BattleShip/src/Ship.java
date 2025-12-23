import java.util.HashSet;
import java.util.Set;

public class Ship {
    private String id;
    private int size;
    private int x, y;
    private Set<String> coordinates = new HashSet<>();
    public Ship(String id, int size, int x, int y) {
        this.id = id;
        this.size = size;
        this.x = x;
        this.y = y;
        for(int i=0; i<size; i++) {
            for(int j=0; j<size; j++) {
                coordinates.add((x+i) + "," + (y-i));
            }
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Set<String> getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Set<String> coordinates) {
        this.coordinates = coordinates;
    }
}
