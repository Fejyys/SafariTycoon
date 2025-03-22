package me.pixelbetyarok.ui.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import me.pixelbetyarok.ui.ParkMainMenu;

public class TutorialMenu extends Pane {
    ParkMainMenu root;
    public TutorialMenu(ParkMainMenu root)
    {
        super();
        this.root = root;

        VBox outer = new VBox(35);
        outer.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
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
        btnCancel.setOnAction(e -> root.showMainMenu());
        btnCancel.setPrefSize(265,55);
        btnCancel.setFont(Font.font(24));

        VBox container = new VBox(35);
        container.setAlignment(Pos.CENTER_RIGHT);
        container.setPadding(new Insets(10));
        container.getChildren().addAll(btnCancel);

        outer.getChildren().addAll(title,hBox, container);
        this.getChildren().addAll(outer);
        this.setVisible(false);
    }
}
