package org.fiction.chatlanfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class Launcher extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    //tela inicio
    @Override
    public void start(Stage primaryStage) {
        // 1. Criar o layout/conteiner
        StackPane root = new StackPane();
        root.getChildren().add(new Label("Olá, JavaFX!"));
        root.getChildren().add(new Button("HOST"));

        // 2. Criar a cena
        Scene sceneStart = new Scene(root, 400, 300);

        // 3. Configurar a janela (Stage)
        primaryStage.setTitle("Minha Primeira Janela");
        primaryStage.setScene(sceneStart);

        // 4. Exibir a janela
        primaryStage.show();
    }
}
