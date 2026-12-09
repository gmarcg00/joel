package dev.socket;


public class Main {

    public static void main(String[] args) {
        BlackjackServer server = new BlackjackServer(5000);
        server.start();
    }
}