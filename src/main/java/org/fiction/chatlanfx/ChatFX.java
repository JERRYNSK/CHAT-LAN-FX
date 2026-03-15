package org.fiction.chatlanfx;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatFX {
    private Communicator user;

    public ChatFX(Communicator usuario){
        this.user = usuario;
    }


    void startScene(Stage primaryStage) {
        StackPane root = new StackPane();
        TextField field = new TextField("chat");
        Button btnConfirm = new Button("send");
        Label text = new Label("teste");
        root.getChildren().add(field);
        root.getChildren().add(btnConfirm);
        root.getChildren().add(text);
        root.getChildren().get(1).setTranslateY(50);
        root.getChildren().get(2).setTranslateY(100);

        Scene sceneChat = new Scene(root, 400, 300);
        primaryStage.setScene(sceneChat);
        btnConfirm.setOnAction(e ->{
            this.user.sendMessage(field.getText());
            //eita
        });
        getMessage(this.user, text);

    }
    void getMessage(final Communicator com, final Label text){
        new Thread() {
            @Override
            public void run(){
                System.out.println("THREAD CHAMADA");
                while(true) {
                    final String msn = com.getMessage();
                    Platform.runLater( () -> {
                        text.setText(msn);
                    });

                }
            }
        }.start();
    }



}
