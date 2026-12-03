package org.example.aset;

import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Panci extends Senjata {

    public Panci() {
        super("panci", 15, "/senjata/panci1.png", "/senjata/panci2.png"); // nama, damage, gambar utuh (ikon)
    }

    @Override
    public void efek(Pane layar, double x, double y) {
        Image img = new Image(getClass().getResourceAsStream("/senjata/panci2.png"));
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