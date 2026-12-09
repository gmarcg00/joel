package dev.threads;

import java.util.Random;

public class Ubisoft implements Runnable{

    private Deposit deposit;
    private Random random;

    private static final String[] GAMES = {
            "Assassins Creed Shadows",
            "Uncharted IV",
            "The Last Of Us"
    };

    public Ubisoft(Deposit deposit){
        this.deposit = deposit;
        this.random = new Random();
    }

    @Override
    public void run() {
        try {
            for(int i = 0; i < 10; i++){
                int time = random.nextInt(3) + 1;
                Thread.sleep(time * 1000);
                String game = GAMES[random.nextInt(GAMES.length)];
                deposit.produceGame(game);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
