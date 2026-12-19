package org.fiction.chatlanfx;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server implements Communicator {
    private String nome;
    private int port;
    private ServerSocket server;
    private Socket client;
    private BufferedReader reader;
    private PrintWriter writer;

    public Server(int port, String name){
        this.port = port;
        nome = name;
    }
    void connect() {
            Thread clientsConnection = null;
            if (client == null){
                clientsConnection = new Thread(() -> {
                    try {
                        server = new ServerSocket(this.port);
                        client = server.accept();
                        writer = new PrintWriter(this.client.getOutputStream(), true);
                        reader = new BufferedReader(new InputStreamReader(this.client.getInputStream()));

                        sendMessage("server criado!");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                });
                clientsConnection.run();
            }


    }



    @Override
    public void sendMessage(String message) {
        this.writer.println(getNome() + ": "+message);
        System.out.println("ENVIADO");
    }

    @Override
    public String getMessage(){
        try {
            String msn = reader.readLine();
            if (msn != null) {
               return msn;
            }
        } catch (IOException err){
            err.printStackTrace();
        }
        return null;
    }
    @Override
    public String getNome(){
        return nome;
    }

}
