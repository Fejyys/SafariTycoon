package me.pixelbetyarok.ui.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import me.pixelbetyarok.Pixelbetyarok;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.ui.ParkMainMenu;

import java.io.*;
import java.util.*;

public class LoadMenu extends Pane {
    private Button selectedLoadButton;
    private File selectedFile;
    private final VBox savesContainer;
    public LoadMenu(ParkMainMenu root) {
        super();
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Load a game:");
        title.setFont(Font.font(32));

        savesContainer = new VBox(10);
        savesContainer.setAlignment(Pos.CENTER);
        savesContainer.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(savesContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxSize(550,300);

        Button btnStart = new Button("Load selected save");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(265,55);
        btnStart.setOnAction(e -> {
            if(selectedFile == null) return;
            try(FileInputStream fileInputStream = new FileInputStream(selectedFile)) {
                ObjectInputStream fileReader = new ObjectInputStream(fileInputStream);
                Object deserializedObject = fileReader.readObject();
                if(!(deserializedObject instanceof Engine deserializedEngine))
                    throw new RuntimeException("Deserialized save file is not an instance of Engine!");
                root.loadGame(deserializedEngine);
            } catch (IOException | ClassNotFoundException ex) {
                throw new RuntimeException(ex);
            }
        });

        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e -> root.showMainMenu());
        btnCancel.setPrefSize(265,55);
        btnCancel.setFont(Font.font(24));

        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        hBox.getChildren().addAll(btnStart,btnCancel);
        vBox.getChildren().addAll(title, scrollPane, hBox);
        this.getChildren().addAll(vBox);
        this.setVisible(false);
    }
    public void refresh() {
        selectedLoadButton = null;
        selectedFile = null;
        savesContainer.getChildren().clear();
        File savesDirectory = new File(System.getProperty("user.home") + "/.pixelbetyarok/saves/");
        if(!savesDirectory.mkdirs()) {
            for(File file : Objects.requireNonNull(savesDirectory.listFiles())) {
                if(!file.isFile() || !file.getName().endsWith(".bin")) continue;
                String saveName = file.getName().substring(0, file.getName().length() - ".bin".length()).split("_", 2)[1];
                Button loadButton = new Button(saveName);
                loadButton.setOnAction(event -> {
                    if(selectedLoadButton != null) {
                        selectedLoadButton.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
                    }
                    selectedLoadButton = loadButton;
                    selectedLoadButton.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
                    selectedFile = file;
                });
                loadButton.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
                loadButton.setFont(Font.font(18));
                loadButton.setPrefSize(550,55);
                savesContainer.getChildren().add(loadButton);
            }
        }
        if(savesContainer.getChildren().isEmpty()) {
            savesContainer.getChildren().add(new Label("No save files found"));
        }
    }
}
