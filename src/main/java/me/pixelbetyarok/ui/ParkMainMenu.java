package me.pixelbetyarok.ui;
import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.dsl.FXGL;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class ParkMainMenu extends FXGLMenu {

    private Pane mainMenu,startMenu, tutorialMenu,loadMenu;

    public ParkMainMenu(MenuType type) {
        super(type);
        mainMenu = createMainMenu();
        startMenu = createStartMenu();
        //loadMenu = createLoadMenu();
        //Pane tutorialMenu = createTutorialMenu();
        getContentRoot().getChildren().addAll(mainMenu,startMenu);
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

    private Pane createStartMenu()
    {
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE,CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Start a new game:");
        title.setFont(Font.font(32));

        TextField saveName = new TextField();
        saveName.setPrefSize(550,55);
        saveName.setMaxWidth(550);
        saveName.setFont(Font.font(20));

        Button btnStart = new Button("Start Game");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(265,55);
        btnStart.setOnAction(e -> fireNewGame());


        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e -> showMainMenu());
        btnCancel.setPrefSize(265,55);
        btnCancel.setFont(Font.font(24));

        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        hBox.getChildren().addAll(btnStart,btnCancel);
        vBox.getChildren().addAll(title, saveName, hBox);
        vBox.setVisible(false);
        return vBox;
    }
    private void showStartMenu() {
        startMenu.setVisible(true);
        mainMenu.setVisible(false);
        //tutorialMenu.setVisible(false);
        //loadMenu.setVisible(false);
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
       // tutorialMenu.setVisible(false);
       // loadMenu.setVisible(false);
    }
}
