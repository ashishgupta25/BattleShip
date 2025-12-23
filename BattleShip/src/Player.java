import java.util.ArrayList;
import java.util.List;

public class Player {

    private String playerName;
    List<Ship> ships = new ArrayList<>();
    public Player(String playerName) {
        this.playerName = playerName;
    }

    public void addShips(Ship ship) {
        ships.add(ship);
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public List<Ship> getShips() {
        return ships;
    }

    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }
}
