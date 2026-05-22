package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Botón para cambiar texto");
        Label texto = new Label("Hola gente");
        Button boton = new Button("Cambiar texto");
        boton.setOnAction(e -> {
            texto.setText("Adios gente"); //Nuevo texto al presionar el botón
        });
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(texto, 0, 0);
        grid.add(boton, 1, 0);
        Scene scene = new Scene(grid,200,100);
        stage.setScene(scene);
        stage.show();
    }
}
