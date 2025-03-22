package me.pixelbetyarok.ui.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import me.pixelbetyarok.ui.ParkMainMenu;

public class LoadMenu extends Pane {
    ParkMainMenu root;
    public LoadMenu(ParkMainMenu root)
    {
        super();
        this.root = root;

        VBox vBox = new VBox(35);
        vBox.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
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
}
