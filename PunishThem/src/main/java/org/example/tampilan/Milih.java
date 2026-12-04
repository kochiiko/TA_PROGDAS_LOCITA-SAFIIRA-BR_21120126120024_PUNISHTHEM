package org.example.tampilan;

import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.layout.StackPane;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import org.example.Main;
import org.example.aset.Namanya;

import java.util.function.Consumer;

public class Milih {
    private final VBox layout;

    private final String[] karakter = {
            "/karakter/makhluk1.png",
            "/karakter/makhluk2.png",
            "/karakter/makhluk3.png"
    };
    private final String[] lokasi = {
            "/background/jailroom.png",
            "/background/backroom.jpg",
            "/background/whiteroom.jpg"
    };

    public Milih(Namanya namanya) {
        Label judulWujud = new Label("Berwujud apa?");
        Label judulLokasi = new Label("Lokasi mana?");
        Label peringatan = new Label("");

        HBox barisWujud = buatBaris(karakter, i -> namanya.setGambarKarakter(karakter[i]));
        HBox barisLokasi = buatBaris(lokasi, i -> namanya.setGambarLokasi(lokasi[i]));

        Button mulai = new Button("Next");
        mulai.setOnAction(e -> {
                if (namanya.getGambarKarakter() == null || namanya.getGambarLokasi() == null) {
                    peringatan.setText("pilih dulu!!");
                } else {
                    Main.showScreen(new Gameplay(namanya).getLayout());
                }
        });

        Button kembali = new Button("Back");
        kembali.setOnAction(e -> Main.showScreen(new Nama().getLayout()));

        StackPane barisBawah = new StackPane(mulai, kembali);
        StackPane.setAlignment(kembali, Pos.CENTER_LEFT);
        StackPane.setMargin(kembali, new Insets(0, 0, 0, 30)); // jarak 30 dari kiri

        layout = new VBox(20, judulWujud, barisWujud, judulLokasi, barisLokasi, peringatan, barisBawah);
        layout.setAlignment(Pos.CENTER);

        // background
        Image bg = new Image(getClass().getResourceAsStream("/background/backlay.png"));
        BackgroundSize size = new BackgroundSize(100, 100, true, true, false, true); // cover
        layout.setBackground(new Background(new BackgroundImage(
                bg,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                size)));
    }

    // bikin satu baris 3 gambar yang bisa diklik, yang terpilih dikasih glow
    private HBox buatBaris(String[] gambar, Consumer<Integer> saatDipilih) {
        HBox baris = new HBox(60);
        baris.setAlignment(Pos.CENTER);
        for (int i = 0; i < gambar.length; i++) {
            ImageView kartu = new ImageView(new Image(getClass().getResourceAsStream(gambar[i])));
            kartu.setFitWidth(170);
            kartu.setFitHeight(170);
            int index = i;
            kartu.setOnMouseClicked(e -> {
                for (Node n : baris.getChildren()) n.setEffect(null);
                kartu.setEffect(new DropShadow(25, Color.DARKRED));
                saatDipilih.accept(index);
            });
            baris.getChildren().add(kartu);
        }
        return baris;

    }

    public VBox getLayout() {
        return layout;
    }
}