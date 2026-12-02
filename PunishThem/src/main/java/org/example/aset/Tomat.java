package org.example.aset;

import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Tomat extends Senjata {

    public Tomat() {
        super("Tomat", 10, "/senjata/tomat1.png","/senjata/tomat2.png"); // nama, damage, gambar utuh (ikon)
    }

    @Override
    public void efek(Pane layar, double x, double y) {
        Image img = new Image(getClass().getResourceAsStream("/senjata/tomat2.png"));
        ImageView splat = new ImageView(img);
        splat.setFitWidth(120);
        splat.setPreserveRatio(true);
        splat.setMouseTransparent(true);

        splat.setLayoutX(x - splat.getFitWidth() / 2);
        splat.setLayoutY(y - splat.getBoundsInLocal().getHeight() / 2);

        layar.getChildren().add(splat);

        PauseTransition jeda = new PauseTransition(Duration.seconds(0.6));
        jeda.setOnFinished(e -> layar.getChildren().remove(splat));
        jeda.play();
    }
}