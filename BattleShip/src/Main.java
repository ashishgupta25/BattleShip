import strategy.RandomStrategy;
import strategy.Strategy;

import java.util.Random;

public class Main {
    private static final int N = 6;

    public static void main(String[] args) {
        Game game = new Game();
        game.initGame(N);
        game.addShip("SH1",2, 1, 5, 4, 4);

        Player source = game.getPlayerA();
        Player target = game.getPlayerB();
        //game.startGame();
        try {
            while(true) {
                Strategy strategy = new RandomStrategy();
                int x = strategy.getCoordinate(N);
                int y = strategy.getCoordinate(N);

                boolean hit = game.hitMissile(source, target, x, y);
                if(hit) {
                    System.out.println(source.getPlayerName() + " won");
                    break;
                }
                Player temp = source;
                source = target;
                target = temp;
            }
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
