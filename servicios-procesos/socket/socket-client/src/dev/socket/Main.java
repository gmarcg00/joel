package dev.socket;

public class Main {
    public static void main(String[] args) {
        BlackjackClient client = new BlackjackClient("localhost",5000);
        client.start();
    }
}