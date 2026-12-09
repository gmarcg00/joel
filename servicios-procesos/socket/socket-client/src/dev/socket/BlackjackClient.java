package dev.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

import static java.util.Objects.nonNull;


public class BlackjackClient {

    private String host;
    private int port;

    private Socket socket;
    private BufferedReader buffer;
    private PrintWriter output;
    private Scanner scanner;

    public BlackjackClient(String host, int port){
        this.host = host;
        this.port = port;
    }

    public void start(){
        try {
            initConnection();
            String serverMessage;
            while(nonNull((serverMessage = buffer.readLine()))){
                System.out.println("SERVIDOR: " + serverMessage);
                switch (serverMessage){
                    case "TURNO_CLIENTE":{
                        String action;
                        do{
                            System.out.println("ESCRIBE PEDIR O PLANTARSE");
                            action = this.scanner.nextLine().trim().toUpperCase();
                        }while (!action.equals("PEDIR") && !action.equals("PLANTARSE"));
                        output.println(action);
                    }
                    break;
                    case "FIN":{
                        System.out.println("La partida ha terminado");
                        return;
                    }
                }
            }
        }catch (Exception e){
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }

    private void initConnection() throws IOException {
        this.socket = new Socket(this.host,this.port);
        this.buffer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.output = new PrintWriter(socket.getOutputStream(),true);
        this.scanner = new Scanner(System.in);
        System.out.println("Conectado al servidor de Blackjack");
    }

}
