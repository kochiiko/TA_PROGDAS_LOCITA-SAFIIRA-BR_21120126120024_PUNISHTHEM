package org.example.tampilan;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import org.example.Main;
import org.example.aset.Namanya;

public class End {
    private final StackPane layout;

    public End(Namanya namanya) {
        // background lokasi yang sama dengan gameplay
        ImageView bg = new ImageView(new Image(getClass().getResourceAsStream(namanya.getGambarLokasi())));
        bg.setFitWidth(800);
        bg.setFitHeight(600);

        // lapisan gelap
        Rectangle gelap = new Rectangle(800, 600, Color.BLACK);
        gelap.setOpacity(0.75);

        Label teks = new Label("Puas?");
        teks.setFont(Font.font(40));
        teks.setTextFill(Color.WHITE);

        Button ulang = new Button("Main lagi");
        ulang.setOnAction(e -> Main.showScreen(new Gameplay(namanya).getLayout()));

        Button home = new Button("Home");
        home.setOnAction(e -> Main.showScreen(new Menu().getLayout()));

        VBox isi = new VBox(20, teks, ulang, home);
        isi.setAlignment(Pos.CENTER);

        layout = new StackPane(bg, gelap, isi);
    }

    public StackPane getLayout() {
        return layout;
    }
}