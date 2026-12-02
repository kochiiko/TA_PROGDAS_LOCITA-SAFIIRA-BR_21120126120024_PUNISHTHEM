package org.example;
import org.example.tampilan.Menu;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    private static Stage stage;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("PunishThem");
        stage.setResizable(false);
        showScreen(new Menu().getLayout());
        stage.show();
    }

    // dipanggil dari layar mana pun untuk pindah layar
    public static void showScreen(Parent layout) {
        stage.setScene(new Scene(layout, 800, 600));
    }

    public static void Main(String[] args) {
        launch(args);
    }
}