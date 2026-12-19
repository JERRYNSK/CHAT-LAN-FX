package org.fiction.chatlanfx;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client implements Communicator {
    private String nome;
    private String ip;
    private int port;
    private Socket host;
    private PrintWriter out = null;
    private BufferedReader reader = null;
    public Client(String ip, int port, String nome) {
        //teste
        this.ip = ip;
        this.port = port;
        this.nome = nome;
    }
    public void connect(){
        try {
                this.host = new Socket(this.ip, this.port);
                this.out = new PrintWriter(this.host.getOutputStream(), true);
                this.reader = new BufferedReader(new InputStreamReader(this.host.getInputStream()));
                sendMessage(nome+" entrou no chat");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    @Override
    public String getMessage(){
        try {
            //leitura
            String msn = reader.readLine();
            if (msn != null) {
                return msn;
            }

        } catch(IOException err){
            err.printStackTrace();
        }

        return null;
    }
    @Override
    public void sendMessage(String message){
        this.out.println(getNome() + ": "+message);
        System.out.println("ENVIADO");

    }

    public String getIP(){
        return this.ip;
    }
    public int getPort(){
        return this.port;
    }
    public void setNome(String name){
        nome = name;
    }
    @Override
    public String getNome(){
        return nome;
    }
}
