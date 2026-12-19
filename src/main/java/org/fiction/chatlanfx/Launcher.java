package org.fiction.chatlanfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.text.ParseException;

import static javafx.application.Application.launch;

public class Launcher extends Application {
    private Server server = null;
    private Client client = null;
    public static void main(String[] args) {
        launch(args);
    }

    //tela inicio
    @Override
    public void start(Stage primaryStage) {
        // 1. Criar o layout/conteiner
        StackPane root = new StackPane();
        Button btnHost = new Button("HOST SERVER");
        Button btnJoin = new Button("JOIN SERVER");


        root.getChildren().add(btnHost);
        root.getChildren().add(btnJoin);

        root.getChildren().get(1).setTranslateY(50);

        // 2. Criar a cena
        Scene sceneStart = new Scene(root, 400, 300);
        // 3. Configurar a janela (Stage)
        primaryStage.setTitle("CHAT LAN FX");
        primaryStage.setScene(sceneStart);
        // 4. Exibir a janela
        primaryStage.show();

        btnHost.setOnAction(e -> {
            sceneServer(primaryStage);
        });
        btnJoin.setOnAction(e -> {
            sceneClient(primaryStage);
        });
    }
    void sceneServer(Stage primaryStage){
        StackPane root = new StackPane();
        Text msn = new Text("SERVIDOR CRIADO NO SEU IP. ESCOLHA UMA PORTA");
        TextField fieldPORT = new TextField("12000");
        Button btnConfirm = new Button("CONFIRM");
        root.getChildren().add(fieldPORT);
        root.getChildren().add(btnConfirm);
        root.getChildren().add(msn);

        //location
        root.getChildren().get(1).setTranslateY(50);
        root.getChildren().get(2).setTranslateY(-30);
        Scene sceneServer = new Scene(root, 400, 300);
        primaryStage.setScene(sceneServer);

        btnConfirm.setOnAction(e -> {
            setServer(Integer.parseInt(fieldPORT.getText()) );

            if(server != null) {
                server.connect();
                Text mscCharge = new Text("CARREGANDO");
                root.getChildren().add(mscCharge);
                startSceneChat(primaryStage, (Communicator) server);
            }
        });

    }
    void sceneClient(Stage primaryStage){
        StackPane root = new StackPane();
        TextField fieldIP = new TextField("localhost");
        TextField fieldPORT = new TextField("12000");
        Button btnConfirm = new Button("CONFIRM");
        root.getChildren().add(fieldIP);
        root.getChildren().add(fieldPORT);
        root.getChildren().add(btnConfirm);

        //positions
        root.getChildren().get(1).setTranslateY(50);
        root.getChildren().get(2).setTranslateY(root.getChildren().get(1).getTranslateY() + 30);

        System.out.println("NOVA CENA");
        Scene sceneServer = new Scene(root, 400, 300);
        primaryStage.setScene(sceneServer);

        //manda as informacoes pro cliente
        btnConfirm.setOnAction(e -> {
            setClient(fieldIP.getText(), Integer.parseInt((fieldPORT.getText())));
            if(client != null) {
                client.connect();
                startSceneChat(primaryStage, (Communicator) client);
            }
        });
    }
    void startSceneChat(Stage stage, Communicator user){
        ChatFX chat = new ChatFX(user);
        chat.startScene(stage);
    }
    void setClient(String ip, int port){
        client = new Client(ip, port, "Jerry");
    }
    void setServer(int port){
        server = new Server(port, "cucabeludo");
    }
}
