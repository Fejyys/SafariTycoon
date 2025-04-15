package me.pixelbetyarok.ui.mainmenu;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import me.pixelbetyarok.ui.ParkMainMenu;

public class TutorialMenu extends Pane {
    ParkMainMenu root;

    public TutorialMenu(ParkMainMenu root) {
        super();
        this.root = root;

        VBox outer = new VBox(35);
        outer.setBackground(new Background(new BackgroundFill(Color.BEIGE, CornerRadii.EMPTY, Insets.EMPTY)));
        outer.setAlignment(Pos.TOP_CENTER);
        outer.setPrefSize(1280, 720);
        outer.setPadding(new Insets(20));

        Label title = new Label("How to Play");
        title.setFont(Font.font("Arial", 36));

        VBox contentBox = new VBox(20);
        contentBox.setAlignment(Pos.TOP_LEFT);
        contentBox.setPadding(new Insets(20));
        contentBox.setMaxWidth(900);

        contentBox.getChildren().addAll(
                createHeader("Safari Game Overview"),
                createParagraph("""
                    Objective: Build and manage a successful safari park. Your key priorities include maintaining high tourist satisfaction and sustaining a healthy population of both herbivores and carnivores.
                    The game progresses in real time, and each decision you make directly impacts the operations and success of your park.
                    """),

                createHeader("Button Functions"),
                createParagraph("""
                    - Build Roads: Click on the map to construct a road.
                    - Buy Nature: Add trees, bushes and grass to enhance your park and provide food.
                    - Buy Animals: Choose a category (herbivore or carnivore), then click on the map to place them.
                    - Buy Jeeps: Used to transport tourists; jeeps operate only on roads.
                    - Place Water Tiles: Add water sources to support animal needs.
                    - Buy Rangers: Rangers protect animals from poachers and help control overpopulation by hunting carnivores.
                    - Delete: Remove unwanted objects or animals from the map.
                    """),

                createHeader("Managing Animals"),
                createSubHeader("Purchasing"),
                createParagraph("""
                    - Every item or animal placed will deduct its cost from your current balance. If your money falls below zero, the game ends.
                    - To place an animal, click the animal icon, select a type, and then click on an available tile.
                    - If you select a carnivore from the buy menu and click on a ranger, that ranger will begin hunting that specific type. Selecting any other type or none at all will stop the ranger from hunting.
                    """),

                createSubHeader("Deleting"),
                createParagraph("""
                    - Activate the delete mode, then click on any object or animal you wish to remove.
                    """),

                createSubHeader("Behavior"),
                createParagraph("""
                    - Carnivores will hunt herbivores when they become hungry.
                    - Herbivores will move toward the last known location of available food when hungry.
                    - All animals seek out the most recently discovered water source when thirsty.
                    - Animals naturally form groups. These groups manage shared needs such as hunger, thirst, fleeing, and hunting behavior.
                    - Jeeps can only travel on constructed roads.
                    """),

                createSubHeader("Tourist Satisfaction"),
                createParagraph("""
                    - Increases when tourists observe animals or see unique species.
                    - Decreases if tourists wait too long in queue.
                    """),

                createHeader("Poachers"),
                createParagraph("""
                    - Poachers may randomly appear on the map and attempt to hunt animals.
                    - Poachers are only visible when within the sight range of a ranger or a tourist.
                    """),

                createHeader("Rangers"),
                createParagraph("""
                    - Rangers receive a monthly salary. If you are unable to pay them, they will leave your park.
                    - When a ranger successfully hunts an animal, you earn a monetary reward.
                    """),

                createHeader("End of Game"),
                createSubHeader("Winning Conditions"),
                createParagraph("""
                    - Fulfill all objectives, including maintaining sufficient numbers of herbivores and carnivores, along with a positive cash balance.
                    - Maintain these conditions for a set duration, which varies based on the selected difficulty level.
                    """),

                createSubHeader("Losing Conditions"),
                createParagraph("""
                    - Your balance drops below zero.
                    - All carnivores die.
                    - All herbivores die.
                    """)
        );

        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxHeight(550);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        Button btnCancel = new Button("Cancel");
        btnCancel.setOnAction(e -> root.showMainMenu());
        btnCancel.setPrefSize(265, 55);
        btnCancel.setFont(Font.font(24));

        VBox container = new VBox(35);
        container.setAlignment(Pos.CENTER);
        container.getChildren().addAll(title, scrollPane, btnCancel);

        outer.getChildren().add(container);
        this.getChildren().add(outer);
        this.setVisible(false);
    }

    private Label createHeader(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        label.setTextFill(Color.BLACK);
        label.setStyle("-fx-text-fill: black; -fx-background-color: transparent;");
        return label;
    }

    private Label createSubHeader(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setTextFill(Color.BLACK);
        label.setStyle("-fx-text-fill: black; -fx-background-color: transparent;");
        return label;
    }

    private Label createParagraph(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 16));
        label.setWrapText(true);
        label.setMaxWidth(850);
        label.setTextFill(Color.BLACK);
        label.setStyle("-fx-text-fill: black; -fx-background-color: transparent;");
        return label;
    }

}
