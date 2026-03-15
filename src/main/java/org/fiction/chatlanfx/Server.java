package org.fiction.chatlanfx;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server implements Communicator {
    private int port;
    private ServerSocket server;
    private Socket client;
    private BufferedReader reader;
    private PrintWriter writer;
    public Server(int port){
        this.port = port;
    }
    void connect() {
        try {
            this.server = new ServerSocket(this.port);
            System.out.println("server criado");
            this.client = server.accept();
            this.writer = new PrintWriter(this.client.getOutputStream(), true);
            this.reader = new BufferedReader(new InputStreamReader(this.client.getInputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    @Override
    public void sendMessage(String message) {
        this.writer.println(message);
        System.out.println("ENVIADO");
    }

    @Override
    public String getMessage(){
        try {
            //leitura
            BufferedReader reader;
            String msn = this.reader.readLine();
            if (msn != null) {
               return msn;
            }
        } catch (IOException err){
            err.printStackTrace();
        }
        return null;
    }

}
