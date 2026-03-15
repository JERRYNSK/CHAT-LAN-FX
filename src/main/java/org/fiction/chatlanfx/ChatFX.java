package org.fiction.chatlanfx;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.stage.Stage;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatFX {
    private Communicator user;

    public ChatFX(Communicator usuario){
        this.user = usuario;
    }


    void startScene(Stage primaryStage) {
        //botoes e user things
        TextField field = new TextField("chat");
        Button btnConfirm = new Button("send");

        //layouts

        BorderPane root = new BorderPane();
        AnchorPane chatPaneAnchor = new AnchorPane();
        ListView chatMessages = new ListView();



        //configs layout


        chatPaneAnchor.getChildren().add(field);
        chatPaneAnchor.getChildren().add(btnConfirm);

        AnchorPane.setRightAnchor(chatPaneAnchor.getChildren().get(1), 0.0);


        root.setBottom(chatPaneAnchor);
        root.setTop(chatMessages);


        chatMessages.getItems().add(new Label("OLA"));
        chatMessages.getItems().add(new Label("MUNDO"));







        //start view
        Scene sceneChat = new Scene(root, 400, 300);

        primaryStage.setScene(sceneChat);
        btnConfirm.setOnAction(e ->{
            this.user.sendMessage(field.getText());
            chatMessages.getItems().add(new Label(field.getText()));
            chatMessages.scrollTo(chatMessages.getItems().size());

            //eita
        });
        getMessage(this.user, chatMessages);

    }

    void getMessage(final Communicator com, ListView chat){
        new Thread() {
            @Override
            public void run(){
                System.out.println("THREAD CHAMADA");
                while(true) {
                    final String msn = com.getMessage();
                    if(msn != null) {
                        Platform.runLater(() -> {
                            chat.getItems().add(new Label(msn));
                            chat.scrollTo(chat.getItems().size());
                        });
                    }

                }
            }
        }.start();
    }



}
