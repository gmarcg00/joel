package dev.threads;


import java.util.LinkedList;
import java.util.Queue;

public class Deposit{

    private static final int MAXIMUM_CAPACITY = 10;

    private Queue<String> games;

    public Deposit() {
        this.games = new LinkedList<>();
    }

    public synchronized void produceGame(String game) throws InterruptedException {
        while (games.size() == MAXIMUM_CAPACITY){
            wait();
        }
        games.add(game);
        System.out.println(Thread.currentThread().getName() + ": Juego añadido al depósito: " + game +
                " | Copias actuales: " + games.size());
        notifyAll();
    }

    public synchronized String removeGame() throws InterruptedException {
        while (games.isEmpty()){
            wait();
        }
        String game = games.poll();
        System.out.println(Thread.currentThread().getName() + ": Juego retirado del depósito: " + game +
                " | Copias actuales: " + games.size());

        notifyAll();
        return game;
    }
}
