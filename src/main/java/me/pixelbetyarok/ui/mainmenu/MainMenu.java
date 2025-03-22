package me.pixelbetyarok.ui.mainmenu;

import com.almasb.fxgl.dsl.FXGL;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import me.pixelbetyarok.ui.ParkMainMenu;


public class MainMenu extends Pane {
    public MainMenu(ParkMainMenu root) {
        super();
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Szafari");
        title.setFont(Font.font(32));
        Label credits = new Label("Created by: Pixelbetyárok");
        credits.setFont(Font.font(18));

        Button btnStart = new Button("Start Game");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(550,55);
        btnStart.setOnAction(e -> root.showStartMenu());

        Button btnLoad = new Button("Load Game");
        btnLoad.setPrefSize(550,55);
        btnLoad.setOnAction(e -> root.showLoadMenu());
        btnLoad.setFont(Font.font(24));

        Button btnTutorial = new Button("How To Play");
        btnTutorial.setOnAction(e -> root.showTutorialMenu());
        btnTutorial.setPrefSize(265,55);
        btnTutorial.setFont(Font.font(24));

        Button btnExit = new Button("Exit Game");
        btnExit.setOnAction(e -> FXGL.getGameController().exit());
        btnExit.setPrefSize(265,55);
        btnExit.setFont(Font.font(24));

        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        hBox.getChildren().addAll(btnTutorial,btnExit);
        vBox.getChildren().addAll(title, credits,btnStart, btnLoad, hBox);
        this.getChildren().addAll(vBox);
        this.setVisible(true);
    }
}
