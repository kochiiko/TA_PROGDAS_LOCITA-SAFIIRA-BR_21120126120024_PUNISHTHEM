package org.example.tampilan;

import javafx.animation.FadeTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import org.example.Main;
import org.example.aset.Namanya;

public class End {
    private final StackPane layout;

    public End(Namanya namanya) {
        // background lokasi yang sama dengan gameplay
        ImageView bg = new ImageView(new Image(getClass().getResourceAsStream(namanya.getGambarLokasi())));
        bg.setFitWidth(800);
        bg.setFitHeight(600);

        // lapisan gelap, mulai transparan lalu menggelap pelan-pelan
        Rectangle gelap = new Rectangle(800, 600, Color.BLACK);
        gelap.setOpacity(0);

        Button retry = tombolTeks("Retry", () -> Main.showScreen(new Gameplay(namanya).getLayout()));
        Button back = tombolTeks("Return", () -> Main.showScreen(new Menu().getLayout()));

        VBox isi = new VBox(15, retry, back);
        isi.setAlignment(Pos.CENTER);
        isi.setOpacity(0);

        layout = new StackPane(bg, gelap, isi);

        // animasi: layar menggelap dulu, baru tombol muncul
        FadeTransition menggelap = new FadeTransition(Duration.millis(900), gelap);
        menggelap.setToValue(0.8);

        FadeTransition munculTombol = new FadeTransition(Duration.millis(500), isi);
        munculTombol.setDelay(Duration.millis(600));
        munculTombol.setToValue(1);

        menggelap.play();
        munculTombol.play();
    }

    // tombol cuma teks: tanpa kotak/background, berubah warna saat di-hover
    private Button tombolTeks(String teks, Runnable aksi) {
        String dasar = "-fx-background-color: transparent; -fx-font-size: 34px; "
                + "-fx-cursor: hand; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; ";
        String normal = dasar + "-fx-text-fill: white;";
        String hover = dasar + "-fx-text-fill: pink;";

        Button b = new Button(teks);
        b.setStyle(normal);
        b.setFocusTraversable(false);
        b.setOnMouseEntered(e -> b.setStyle(hover));
        b.setOnMouseExited(e -> b.setStyle(normal));
        b.setOnAction(e -> aksi.run());
        return b;
    }

    public StackPane getLayout() {
        return layout;
    }
}