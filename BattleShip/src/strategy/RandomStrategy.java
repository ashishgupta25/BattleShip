package strategy;

import java.util.Random;

public class RandomStrategy implements Strategy {

    @Override
    public int getCoordinate(int N) {
        Random random = new Random();
        return random.nextInt(N);
    }
}
