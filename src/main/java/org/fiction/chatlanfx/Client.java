package org.fiction.chatlanfx;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private String ip;
    private int port;
    private Socket host;
    public Client(String ip, int port) {
        //teste
        this.ip = ip;
        this.port = port;
    }
    void run() throws IOException {
        Scanner scan = new Scanner(System.in);
        this.host = new Socket(ip, port);
        System.out.println("SERVIDOR ENCONTRADO!");
        final PrintWriter out = new PrintWriter(this.host.getOutputStream(), true);
        String msn = null;

        //escrita
        new Thread(){
            public void run() {
                while (true) {

                    if (scan.hasNextLine()) {
                        out.println("cliente: "+scan.nextLine());
                    }
                }
            }
        }.start();

        while(true){

            //leitura
            BufferedReader reader = new BufferedReader(new InputStreamReader(this.host.getInputStream()));
            msn = reader.readLine();
            if(msn != null) {
                System.out.println(msn);
                if("sair".equals(msn)) break;
            }
        }
        out.close();
        this.host.close();
    }
    public String getIP(){
        return this.ip;
    }
    public int getPort(){
        return this.port;
    }
}
