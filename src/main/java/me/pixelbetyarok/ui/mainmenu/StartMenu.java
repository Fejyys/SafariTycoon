package me.pixelbetyarok.ui.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.ui.ParkMainMenu;

public class StartMenu extends Pane{
    private final ComboBox<String> difficulties = new ComboBox<>();
    private TextField saveName;
    private Label nameError;
    private ParkMainMenu root;
    public StartMenu(ParkMainMenu root)
    {
        super();
        this.root = root;
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Select a name for the save:");
        title.setFont(Font.font(32));
        saveName = new TextField();
        saveName.setPrefSize(550,55);
        saveName.setMaxWidth(550);
        saveName.setFont(Font.font(20));
        nameError = new Label("A name for the save must be selected!");
        nameError.setFont(Font.font(20));
        nameError.setTextFill(Color.RED);
        nameError.setVisible(false);

        final Label difficultyLabel = new Label("Choose a difficulty:");
        difficultyLabel.setFont(Font.font(32));
        difficulties.getItems().addAll("EASY","MEDIUM","HARD");
        difficulties.setValue("EASY");
        difficulties.setPrefSize(550,55);
        difficulties.setMaxWidth(550);

        Button btnStart = new Button("Start Game");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(265,55);
        btnStart.setOnAction(e -> startGame());


        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e ->  {nameError.setVisible(false); root.showMainMenu();});
        btnCancel.setPrefSize(265,55);
        btnCancel.setFont(Font.font(24));

        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        hBox.getChildren().addAll(btnStart,btnCancel);
        vBox.getChildren().addAll(title, saveName, nameError, difficultyLabel, difficulties, hBox);
        this.getChildren().add(vBox);
        this.setVisible(false);
    }
    private void startGame()
    {
        if(saveName.getText().isEmpty())
        {
            nameError.setVisible(true);
        }
        else
        {
            String gameName = saveName.getText();
            saveName.setText("");
            root.showMainMenu();
            nameError.setVisible(false);
            root.startNewGame(gameName, Difficulty.fromString(difficulties.getValue()));
        }
    }
}
