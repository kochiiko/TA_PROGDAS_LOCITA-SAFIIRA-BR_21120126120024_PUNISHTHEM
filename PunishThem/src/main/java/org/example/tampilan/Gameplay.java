package org.example.tampilan;

import javafx.geometry.Pos;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Point2D;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.effect.Blend;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorInput;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;
import javafx.scene.layout.*;
import org.example.Main;
import org.example.aset.Namanya;
import org.example.aset.Senjata;
import org.example.aset.*;


public class Gameplay {
    private final Pane layar = new Pane();
    private final Senjata[] daftarSenjata = {
            new Tomat(),
            new Pisau(),
            new Panci(),
            new Kursi(),
            new Pipa(),
    };
    private Senjata senjataTerpilih = daftarSenjata[0];   // default: paling kiri
    private final int hpMax = 200;
    private int hp = hpMax;
    private boolean selesai = false;   // supaya layar End cuma dipanggil sekali

    // ukuran maksimal gambar senjata (kotak, rasio asli tetap dijaga)
    private static final double UKURAN_KURSOR = 100;
    private static final double UKURAN_IKON = 75;

    // gambar senjata yang mengikuti kursor
    private final ImageView kursorSenjata = new ImageView();

    private Image muat(String path) {
        return new Image(getClass().getResourceAsStream(path));
    }

    private void pakaiSenjata(Senjata s) {
        senjataTerpilih = s;
        kursorSenjata.setImage(muat(s.getGambarUtuh()));
    }

    // taruh gambar senjata tepat di tengah kursor
    private void posisiKursor(double x, double y) {
        kursorSenjata.setLayoutX(x - kursorSenjata.getLayoutBounds().getWidth() / 2);
        kursorSenjata.setLayoutY(y - kursorSenjata.getLayoutBounds().getHeight() / 2);
    }

    public Gameplay(Namanya namanya) {
        layar.setPrefSize(800, 600);

        // background
        ImageView bg = new ImageView(muat(namanya.getGambarLokasi()));
        bg.setFitWidth(800);
        bg.setFitHeight(600);

        // karakter di tengah
        ImageView karakter = new ImageView(muat(namanya.getGambarKarakter()));
        karakter.setFitHeight(400);
        karakter.setPreserveRatio(true);
        karakter.setLayoutX((800 - karakter.getLayoutBounds().getWidth()) / 2);
        karakter.setLayoutY(70);

        // hp bar
        ProgressBar hpBar = new ProgressBar(1.0);
        hpBar.setPrefWidth(300);
        hpBar.setLayoutX(250);
        hpBar.setLayoutY(20);

        // nama target di atas hp bar
        Label labelNama = new Label(namanya.getNama());
        labelNama.setPrefWidth(300);                 // sama dengan lebar hpBar
        labelNama.setAlignment(Pos.CENTER);
        labelNama.setLayoutX(250);                   // sama dengan hpBar
        labelNama.setLayoutY(8);
        labelNama.setFont(Font.font("System", FontWeight.BOLD, 20));
        labelNama.setTextFill(Color.WHITE);
        labelNama.setEffect(new DropShadow(4, Color.BLACK));   // supaya terbaca di background terang

        hpBar.setLayoutY(40);                        // turunkan bar (tadinya 20)

        // bar senjata di bawah
        HBox barSenjata = new HBox(20);
        barSenjata.setAlignment(Pos.CENTER);
        barSenjata.setPrefWidth(800);
        barSenjata.setLayoutY(500);
        for (Senjata s : daftarSenjata) {
            ImageView ikon = new ImageView(muat(s.getGambarUtuh()));
            ikon.setFitWidth(UKURAN_IKON);
            ikon.setFitHeight(UKURAN_IKON);
            ikon.setPreserveRatio(true);
            ikon.setPickOnBounds(true);   // seluruh kotak gambar bisa diklik
            ikon.setPreserveRatio(true);   // muat dalam kotak 60x60 tanpa gepeng
            ikon.setOnMouseClicked(e -> {
                pakaiSenjata(s);
                for (Node n : barSenjata.getChildren()) n.setEffect(null);
                ikon.setEffect(new DropShadow(20, Color.GOLD));
            });
            barSenjata.getChildren().add(ikon);
        }
        barSenjata.getChildren().get(0).setEffect(new DropShadow(20, Color.GOLD)); // highlight default

        // senjata ikut kursor
        kursorSenjata.setFitWidth(UKURAN_KURSOR);
        kursorSenjata.setFitHeight(UKURAN_KURSOR);
        kursorSenjata.setPreserveRatio(true);
        kursorSenjata.setMouseTransparent(true);   // supaya klik tembus ke karakter
        pakaiSenjata(senjataTerpilih);

        layar.setCursor(Cursor.NONE);
        layar.setOnMouseMoved(e -> posisiKursor(e.getX(), e.getY()));

        // klik karakter = serang
        karakter.setOnMouseClicked(e -> {
            if (selesai) return;

            Point2D p = layar.sceneToLocal(e.getSceneX(), e.getSceneY());
            senjataTerpilih.efek(layar, p.getX(), p.getY());
            kenaHit(karakter);

            // ganti ke gambar hancur, lalu balik ke utuh
            kursorSenjata.setImage(muat(senjataTerpilih.getGambarHancur()));
            PauseTransition jeda = new PauseTransition(Duration.millis(150));
            jeda.setOnFinished(ev -> kursorSenjata.setImage(muat(senjataTerpilih.getGambarUtuh())));
            jeda.play();

            hp -= senjataTerpilih.getDamage();
            hpBar.setProgress(Math.max(hp, 0) / (double) hpMax);

            if (hp <= 0) {
                selesai = true;
                // kasih jeda sebentar supaya pukulan terakhir kelihatan dulu
                PauseTransition keEnd = new PauseTransition(Duration.millis(700));
                keEnd.setOnFinished(ev -> Main.showScreen(new End(namanya).getLayout()));
                keEnd.play();
            }
        });

        Button kembali = new Button("Back");
        kembali.setOnAction(e -> Main.showScreen(new Milih(namanya).getLayout()));

        kembali.setLayoutX(30);    // jarak dari kiri
        kembali.setLayoutY(517);   // sejajar dengan senjata

// kursorSenjata paling akhir supaya tampil paling atas
        layar.getChildren().addAll(bg, karakter, labelNama, hpBar, barSenjata, kembali, kursorSenjata);
    }

    // kedip merah + goyang
    private void kenaHit(ImageView karakter) {
        Blend merah = new Blend(BlendMode.SRC_ATOP, null,
                new ColorInput(0, 0, karakter.getLayoutBounds().getWidth(),
                        karakter.getLayoutBounds().getHeight(), Color.rgb(255, 0, 0, 0.5)));
        Timeline kedip = new Timeline(
                new KeyFrame(Duration.ZERO, ev -> karakter.setEffect(merah)),
                new KeyFrame(Duration.millis(120), ev -> karakter.setEffect(null))
        );
        kedip.play();

        TranslateTransition goyang = new TranslateTransition(Duration.millis(50), karakter);
        goyang.setFromX(0);
        goyang.setToX(10);
        goyang.setCycleCount(6);
        goyang.setAutoReverse(true);
        goyang.play();
    }

    public Pane getLayout() {
        return layar;
    }
}
