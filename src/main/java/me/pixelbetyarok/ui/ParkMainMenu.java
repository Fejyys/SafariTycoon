package me.pixelbetyarok.ui;
import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.dsl.FXGL;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

public class ParkMainMenu extends FXGLMenu {

    private final Pane mainMenu,startMenu, tutorialMenu,loadMenu;

    public ParkMainMenu(MenuType type) {
        super(type);
        mainMenu = createMainMenu();
        startMenu = createStartMenu();
        loadMenu = createLoadMenu();
        tutorialMenu = createTutorialMenu();
        getContentRoot().getChildren().addAll(mainMenu,startMenu, loadMenu,tutorialMenu);
    }

    // Main Menu Pane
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

    // Start Menu Pane
    private Pane createStartMenu()
    {
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE,CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Select a name for the save:");
        title.setFont(Font.font(32));

        TextField saveName = new TextField();
        saveName.setPrefSize(550,55);
        saveName.setMaxWidth(550);
        saveName.setFont(Font.font(20));

        final Label difficultyLabel = new Label("Choose a difficulty:");
        difficultyLabel.setFont(Font.font(32));

        final ComboBox difficulties = new ComboBox();
        difficulties.getItems().addAll("Easy","Medium","Hard");
        difficulties.setValue("Easy");
        difficulties.setPrefSize(550,55);
        difficulties.setMaxWidth(550);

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
        vBox.getChildren().addAll(title, saveName, difficultyLabel, difficulties, hBox);
        vBox.setVisible(false);
        return vBox;
    }
    // Load Menu Pane
    private Pane createLoadMenu()
    {
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE,CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Load a game:");
        title.setFont(Font.font(32));

        VBox container = new VBox(10);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(container);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxSize(550,300);
        // Placeholder until file management is implemented
        for (int i = 0; i <= 20; i++)
        {
         Button item = new Button("SAVE " + i + ": (EASY) LAST PLAYED: 00/00"  );
         item.setFont(Font.font(18));
         item.setPrefSize(550,55);
         container.getChildren().add(item);
        }


        Button btnStart = new Button("Load selected save");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(265,55);
        // TODO: File management
        // btnStart.setOnAction(e -> fireLoad());


        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e -> showMainMenu());
        btnCancel.setPrefSize(265,55);
        btnCancel.setFont(Font.font(24));

        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        hBox.getChildren().addAll(btnStart,btnCancel);
        vBox.getChildren().addAll(title, scrollPane, hBox);
        vBox.setVisible(false);
        return vBox;
    }
    // Tutorial Menu Pane
    private Pane createTutorialMenu()
    {
        VBox outer = new VBox(35);
        outer.setBackground(new Background(new BackgroundFill(Color.BEIGE,CornerRadii.EMPTY, Insets.EMPTY)));
        outer.setVisible(false);
        outer.setAlignment(Pos.CENTER);
        outer.setPrefSize(1280,720);

        HBox hBox = new HBox(35);
        hBox.setAlignment(Pos.CENTER);

        Label title = new Label("How to play:");
        title.setFont(Font.font(32));

        // Placeholder
        for(int i = 0; i < 3; i++)
        {
            VBox tutorialPage = new VBox(10);
            Rectangle rec = new Rectangle(400,400);
            Label tutorialExplanation = new Label("Lorem ipsum ipsum lorem dolor sic amet lost the\n game Lorem ipsum");
            tutorialExplanation.setFont(Font.font(18));
            tutorialPage.getChildren().addAll(rec,tutorialExplanation);
            tutorialPage.setAlignment(Pos.CENTER);
            hBox.getChildren().add(tutorialPage);
        }
        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e -> showMainMenu());
        btnCancel.setPrefSize(265,55);
        btnCancel.setFont(Font.font(24));

        VBox container = new VBox(35);
        container.setAlignment(Pos.CENTER_RIGHT);
        container.setPadding(new Insets(10));
        container.getChildren().addAll(btnCancel);

        outer.getChildren().addAll(title,hBox, container);
        return outer;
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
