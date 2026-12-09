package dev.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

import static java.util.Objects.isNull;

public class BlackjackServer {

    private int port;
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private BufferedReader input;
    private PrintWriter writer;

    public BlackjackServer(int port){
        this.port = port;
    }

    public void start(){
        try {
            initConnection();
            System.out.println("CLIENTE CONTECTADO");
            play();
        }catch (IOException e){
            System.out.println("ERROR EN EL SERVIDOR: " + e.getMessage());
        }
    }

    private void initConnection() throws IOException {
        this.serverSocket = new ServerSocket(this.port);
        this.clientSocket = serverSocket.accept();
        this.input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        this.writer = new PrintWriter(clientSocket.getOutputStream(),true);
        System.out.println("SERVIDOR ESCUCHANDO EN EL PUERTO:  " + this.port);
    }

    private void play() throws IOException{
        Random random = new Random();
        int clientScore = 0;
        int bankScore = 0;
        boolean gameOver = false;

        writer.println("INICIO: Cliente=0, Banca=0");

        while(!gameOver){
            writer.println("TURNO_CLIENTE");
            String action = input.readLine();

            if (isNull(action)) {
                System.out.println("EL CLIENTE CERRÓ LA CONEXIÓN");
                break;
            }

            action = action.trim().toUpperCase();

            switch (action){
                case "PEDIR": {
                    int card = random.nextInt(10) + 1;
                    clientScore += card;

                    writer.println("CARTA_CLIENTE: " + card);
                    writer.println("PUNTUACION_CLIENTE: " + clientScore);

                    if (clientScore > 21) {
                        writer.println("FIN: Has perdido. Te pasaste de 21. Cliente="
                                + clientScore + ", Banca=" + bankScore);
                        gameOver = true;
                    }
                }
                break;
                case "PLANTARSE": {
                    writer.println("La banca comienza su turno...");

                    while (bankScore < clientScore && bankScore <= 21) {
                        int card = random.nextInt(10) + 1;
                        bankScore += card;
                        writer.println("CARTA_BANCA: " + card);
                        writer.println("PUNTUACION_BANCA: " + bankScore);
                    }

                    String result = getResult(clientScore, bankScore);
                    writer.println("FIN: " + result + " Cliente=" + clientScore + ", Banca=" + bankScore);
                    gameOver = true;
                }
                break;
                default: {
                    writer.println("Acción no válida. Debes escribir PEDIR o PLANTARSE.");
                }
            }
        }
        System.out.println("PARTIDA FINALIZADA");
    }

    private String getResult(int clientScore, int bankScore) {
        if (clientScore > 21) {
            return "Gana la banca.";
        }

        if (bankScore > 21) {
            return "Gana el cliente.";
        }

        if (bankScore >= clientScore) {
            return "Gana la banca.";
        }

        return "Gana el cliente.";
    }

}
