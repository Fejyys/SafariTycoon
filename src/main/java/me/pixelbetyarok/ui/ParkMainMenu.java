package me.pixelbetyarok.ui;

import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.dsl.FXGL;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

public class ParkMainMenu extends FXGLMenu {

    private Pane mainMenu,startMenu, tutorialMenu,loadMenu;
    public ParkMainMenu(MenuType type) {
        super(MenuType.MAIN_MENU);

        Pane mainMenu = createMainMenu();
        //Pane startMenu = createStartMenu();
        //Pane loadMenu = createLoadMenu();
        //Pane tutorialMenu = createTutorialMenu();
        getContentRoot().getChildren().addAll(mainMenu);
    }
    private Pane createMainMenu()
    {
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE,CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Szafari");
        title.setFont(Font.font(32));
        Label credits = new Label("Created by: Pixelbetyárok");
        credits.setFont(Font.font(18));

        Button btnStart = new Button("Start Game");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(550,55);
        btnStart.setOnAction(e -> showStartMenu());

        Button btnLoad = new Button("Load Game");
        btnLoad.setPrefSize(550,55);
        btnLoad.setOnAction(e -> showLoadMenu());
        btnLoad.setFont(Font.font(24));

        Button btnTutorial = new Button("How To Play");
        btnTutorial.setOnAction(e -> showTutorialMenu());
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
        return vBox;
    }
    private void showStartMenu() {
        startMenu.setVisible(true);
        mainMenu.setVisible(false);
        tutorialMenu.setVisible(false);
        loadMenu.setVisible(false);
    }
    private void showLoadMenu() {
        loadMenu.setVisible(true);
        mainMenu.setVisible(false);
        tutorialMenu.setVisible(false);
        startMenu.setVisible(false);
    }
    private void showTutorialMenu() {
        tutorialMenu.setVisible(true);
        mainMenu.setVisible(false);
        loadMenu.setVisible(false);
        startMenu.setVisible(false);
    }
    private void showMainMenu() {
        mainMenu.setVisible(true);
        startMenu.setVisible(false);
        tutorialMenu.setVisible(false);
        loadMenu.setVisible(false);
    }
}
