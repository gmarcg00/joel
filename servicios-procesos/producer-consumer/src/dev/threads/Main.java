package dev.threads;


public class Main {

    public static void main(String[] args) {
        Deposit deposit = new Deposit();
        Thread producer = new Thread(new Ubisoft(deposit));
        Thread consumer1 = new Thread(new Shop(deposit));
        Thread consumer2 = new Thread(new Shop(deposit));
        producer.start();
        consumer1.start();
        consumer2.start();
    }
}