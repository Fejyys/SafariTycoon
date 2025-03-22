package me.pixelbetyarok.ui.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import me.pixelbetyarok.ui.ParkMainMenu;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LoadMenu extends Pane {
    private File selectedFile;
    final VBox container;
    public LoadMenu(ParkMainMenu root)
    {
        super();
        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Load a game:");
        title.setFont(Font.font(32));

        container = new VBox(10);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(10));

        ScrollPane scrollPane = new ScrollPane(container);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxSize(550,300);
        List<String> files;
        try {
        files =  Stream.of(Objects.requireNonNull(new File("src/main/saves").listFiles())).filter(f -> !f.isDirectory()).map(File::getName).collect(Collectors.toList());
        for (String s : files)
        {
            Button item = new Button(s);
            item.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
            item.setFont(Font.font(18));
            item.setPrefSize(550,55);
            container.getChildren().add(item);
        }
        for(Node n : container.getChildren())
        {
            if(n instanceof Button)
            {
                ((Button) n).setOnAction(e ->
                {
                    remSelection();
                    selectedFile = new File("src/main/saves/" + ((Button) n).getText());
                    ((Button) n).setBackground(new Background(new BackgroundFill(Color.DARKGRAY, CornerRadii.EMPTY, Insets.EMPTY)));

                });
            }
        }
        }
        catch(NullPointerException e)
        {
            System.err.println("A NullPointerException has occurred: No saves folder found.");
            e.printStackTrace();
            root.quit();
        }



        Button btnStart = new Button("Load selected save");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(265,55);
        // TODO: File management
        // btnStart.setOnAction(e -> fireLoad());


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
    private void remSelection()
    {
        for(Node n : container.getChildren())
        {
            if(n instanceof Button)
            {
                selectedFile = new File("");
                ((Button) n).setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
            }
        }
    }
}
