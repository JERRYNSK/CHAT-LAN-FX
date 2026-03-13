package org.fiction.chatlanfx;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    private int port;
    private ServerSocket server;
    private Socket client;
    public Server(int port){
        this.port = port;
    }
    void start(){
        try {
            server = new ServerSocket(this.port);
            System.out.println("SERVIDOR INICIADO NA PORTA: "+this.port);
            this.client = server.accept();
            System.out.println("CLIENTE CONECTOU-SE!");
            run();
        } catch(IOException err){
            err.printStackTrace();
        }
    }
    private void run() throws IOException {
        BufferedReader reader;
        PrintWriter writer;
        String msn;
        Scanner scan = new Scanner(System.in);
        Thread cpuBackwards;
        PrintWriter writero = new PrintWriter(client.getOutputStream(), true);
        //escrita(precisa de thread separada)

        cpuBackwards =
                new Thread(){
                    public void run() {
                        while(true) {
                            if (scan.hasNextLine()) {

                                writero.println("server: "+scan.nextLine());
                            }
                        }
                    }
                };

        cpuBackwards.start();
        while(true){
                //leitura
                reader = new BufferedReader(new InputStreamReader(this.client.getInputStream()));
                msn = reader.readLine();
                if(msn != null){
                    System.out.println(msn);
                    if(msn.equals("sair")) break;
                }
        }
    }

    public void stop() throws IOException{
        this.client.close();
        this.server.close();
    }

}
