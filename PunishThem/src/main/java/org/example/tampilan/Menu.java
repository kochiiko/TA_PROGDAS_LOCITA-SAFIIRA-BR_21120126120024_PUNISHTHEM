package org.example.tampilan;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.Main;

public class Menu {
    private final VBox layout;   // wadah isi layar

    public Menu() {
        Button play = new Button("Play");
        play.setOnAction(e -> Main.showScreen(new Nama().getLayout())); //bagian tombol play biar dilempar tampilannya ke menu nama

        ImageView judul = new ImageView(new Image(getClass().getResourceAsStream("/background/judul.png")));
        judul.setFitWidth(400);         // lebar gambar, sesuaikan
        judul.setPreserveRatio(true);   // biar tidak gepeng

        layout = new VBox(10, judul, play);
        layout.setAlignment(Pos.CENTER);

        // background, harus setelah layout dibuat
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