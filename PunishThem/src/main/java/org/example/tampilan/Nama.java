package org.example.tampilan;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import org.example.Main;
import org.example.aset.Namanya;

import static java.awt.SystemColor.text;

public class Nama {
    private final VBox layout;

    public Nama() {
        Label judul = new Label("What's bothering u?");

        TextField input = new TextField();
        input.setPromptText("uhm..");
        input.setMaxWidth(250);          // maks lebar isi kotak text itu

        Label peringatan = new Label("");  //isi nama, kosong dulu

        Button lanjut = new Button("Next");
        lanjut.setOnAction(e -> {
            String nama = input.getText().trim();
            if (nama.isEmpty()) {
                peringatan.setText("You sure..? (come on, there should be D:)");
            } else {
                Namanya namanya = new Namanya(nama);
                System.out.println("Nama: " + namanya.getNama());
                Main.showScreen(new Milih(namanya).getLayout());
            }

        });

        layout = new VBox(20, judul, input, peringatan, lanjut);
        layout.setAlignment(Pos.CENTER);   // buat semuany tengah
        Image bg = new Image(getClass().getResourceAsStream("/background/backlay.png"));
        BackgroundSize size = new BackgroundSize(100, 100, true, true, false, true);
        layout.setBackground(new Background(new BackgroundImage(
                bg,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                size)));
    }

    public VBox getLayout() {
        return layout;
    }
}
