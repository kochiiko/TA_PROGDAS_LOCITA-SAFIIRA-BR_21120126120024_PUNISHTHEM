package org.example.tampilan;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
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
import javafx.util.Duration;
import org.example.aset.Namanya;
import org.example.aset.Senjata;
import org.example.aset.*;

public class Gameplay {
    private final Pane layar = new Pane();
    private final Senjata[] daftarSenjata = {
            new Tomat(),
    };
    private Senjata senjataTerpilih = daftarSenjata[0];   // default: paling kiri
    private final int hpMax = 100;
    private int hp = hpMax;

    // gambar senjata yang mengikuti kursor
    private final ImageView kursorSenjata = new ImageView();

    private Image muat(String path) {
        return new Image(getClass().getResourceAsStream(path));
    }

    private void pakaiSenjata(Senjata s) {
        senjataTerpilih = s;
        kursorSenjata.setImage(muat(s.getGambarUtuh()));
    }

    public Gameplay(Namanya namanya) {
        layar.setPrefSize(800, 600);

        // background
        ImageView bg = new ImageView(muat(namanya.getGambarLokasi()));
        bg.setFitWidth(800);
        bg.setFitHeight(600);

        // karakter di tengah
        ImageView karakter = new ImageView(muat(namanya.getGambarKarakter()));
        karakter.setFitHeight(300);
        karakter.setPreserveRatio(true);
        karakter.setLayoutX((800 - karakter.getLayoutBounds().getWidth()) / 2);
        karakter.setLayoutY(150);

        // hp bar
        ProgressBar hpBar = new ProgressBar(1.0);
        hpBar.setPrefWidth(300);
        hpBar.setLayoutX(250);
        hpBar.setLayoutY(20);

        // bar senjata di bawah
        HBox barSenjata = new HBox(20);
        barSenjata.setAlignment(Pos.CENTER);
        barSenjata.setPrefWidth(800);
        barSenjata.setLayoutY(500);
        for (Senjata s : daftarSenjata) {
            ImageView ikon = new ImageView(muat(s.getGambarUtuh()));
            ikon.setFitWidth(60);
            ikon.setFitHeight(60);
            ikon.setOnMouseClicked(e -> {
                pakaiSenjata(s);
                for (Node n : barSenjata.getChildren()) n.setEffect(null);
                ikon.setEffect(new DropShadow(20, Color.GOLD));
            });
            barSenjata.getChildren().add(ikon);
        }
        barSenjata.getChildren().get(0).setEffect(new DropShadow(20, Color.GOLD)); // highlight default

        // senjata ikut kursor
        kursorSenjata.setFitWidth(80);
        kursorSenjata.setPreserveRatio(true);
        kursorSenjata.setMouseTransparent(true);   // supaya klik tembus ke karakter
        pakaiSenjata(senjataTerpilih);

        layar.setCursor(Cursor.NONE);
        layar.setOnMouseMoved(e -> {
            kursorSenjata.setLayoutX(e.getX() - 40);
            kursorSenjata.setLayoutY(e.getY() - 40);
        });

        // klik karakter = serang
        karakter.setOnMouseClicked(e -> {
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
                // nanti: Main.showScreen(new End(namanya).getLayout());
                System.out.println("KO!");
            }
        });

        // kursorSenjata paling akhir supaya tampil paling atas
        layar.getChildren().addAll(bg, karakter, hpBar, barSenjata, kursorSenjata);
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
        goyang.setByX(10);
        goyang.setCycleCount(6);
        goyang.setAutoReverse(true);
        goyang.play();
    }

    public Pane getLayout() {
        return layar;
    }
}