package dev.threads;


import java.util.HashMap;
import java.util.Map;

public class Shop implements Runnable {

    private static final int MAXIMUM_CAPACITY = 5;
    private Map<String,Integer> games;
    private Deposit deposit;

    public Shop(Deposit deposit){
        this.deposit = deposit;
        this.games = new HashMap<>();
    }

    @Override
    public void run() {
        try {
            Thread.sleep(10000);
            int totalCopies = 0;
            while(totalCopies < MAXIMUM_CAPACITY){
                String game = deposit.removeGame();
                games.merge(game,1,Integer::sum);
                totalCopies = games.values().stream()
                        .reduce(Integer::sum)
                        .orElse(0);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        printGames();
    }

    private void printGames(){
        for (Map.Entry<String,Integer> entry : games.entrySet()){
            System.out.println(Thread.currentThread().getName() + ": "+  entry.getKey() + " - " + entry.getValue());
        }
    }
}
