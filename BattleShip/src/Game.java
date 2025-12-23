import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Game {
    Ship ship;
    Player playerA, playerB;
    char[][] board;
    boolean started = false;
    Set<String> usedCord = new HashSet<>();
    private int N;

    public void initGame(int N) {
        board = new char[N][N];
        playerA = new Player("PlayerA");
        playerB = new Player("PlayerB");
        for(char[] board : board) {
            Arrays.fill(board,'.');
        }
        this.N = N;
        started = true;
    }
    public void addShip(String id, int size, int xA, int yA, int xB, int yB) {
        playerA.addShips(new Ship(id, size, xA, xB));
        playerB.addShips(new Ship(id, size, yA, yB));
    }
    public void startGame() {
        started = true;
    }
    public boolean hitMissile(Player source, Player target, int x, int y) throws Exception{
        if(!started) {
            throw new Exception("Game is not running currently.");
        }
        if(usedCord.contains(x+"," +y)) {
            System.out.println(x + "," + y + "cord are used");
            return false;
        }
        if((source.getPlayerName().equals("PlayerA") && x<N/2)
             || (source.getPlayerName().equals("PlayerB") && x>=N/2)) {
            System.out.println("You can't fire at your area");
            return false;
        }
        usedCord.add(x+"," +y);

        for(int i=0; i<board.length; i++) {
            for(int j=0; j< board.length; j++) {
                for(Ship ship : target.getShips()) {
                    if(ship.getX() == i && ship.getY() == j) {
                        System.out.println(source.getPlayerName() + "turn: Missile fired at " + x + "," + y + " : Hit : Ships Remaining");
                        //+ "PlayerA:1, PlayerB:1");
                        return true; //true= Hit;
                    }
                }
            }
        }
        return false;//no hit
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }

    public Player getPlayerA() {
        return playerA;
    }

    public void setPlayerA(Player playerA) {
        this.playerA = playerA;
    }

    public Player getPlayerB() {
        return playerB;
    }

    public void setPlayerB(Player playerB) {
        this.playerB = playerB;
    }

    public char[][] getBoard() {
        return board;
    }

    public void setBoard(char[][] board) {
        this.board = board;
    }
}
