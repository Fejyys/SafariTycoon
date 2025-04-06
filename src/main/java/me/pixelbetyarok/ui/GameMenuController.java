package me.pixelbetyarok.ui;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.ui.UIController;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Tile;
import java.util.ArrayList;

public class GameMenuController implements UIController
{
    public static GameMenuController instance;


    public GameMenuController() {
        instance = this;
    }
    @FXML
    private Button menubutton;
    @FXML
    public GridPane mapGridPane;
    @FXML
    public GridPane minimapGridPane;
    @FXML
    public GridPane minimapView;
    @FXML
    private Label moneyLabel;


    ArrayList<Button> bottomGameButtons = new ArrayList<>();
    @FXML
    private Button roadButton;
    @FXML
    private Button grassButton;
    @FXML
    private Button bushButton;
    @FXML
    private Button treeButton;
    @FXML
    private Button waterButton;
    @FXML
    private Button removeButton;
    private Button selectedButton;
    private CursorOption cursorBehaviour;

    // TODO: Fill out FXML IDs, link buttons to their functions and create empty methods for their actions.
    public void initialize()
    {

        menubutton.setOnAction(e -> FXGL.getGameController().gotoGameMenu());
        mapGridPane.setHgap(0);
        mapGridPane.setVgap(0);
        mapGridPane.setPrefSize(Engine.WIDTH, Engine.HEIGHT);
        mapGridPane.setMinSize(Engine.WIDTH, Engine.HEIGHT);
        mapGridPane.setMaxSize(Engine.WIDTH, Engine.HEIGHT);
        mapGridPane.setAlignment(Pos.TOP_LEFT);
        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        for(int y = 0, rowIdx = 0; y < tiles.size(); y++, rowIdx++) {
            ArrayList<Tile> row = tiles.get(y);
            for(int x = 0; x < row.size(); x++) {
                mapGridPane.addRow(rowIdx, row.get(x).getView());
            }
        }


        minimapGridPane.setHgap(0);
        minimapGridPane.setVgap(0);
        minimapGridPane.setPrefSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapGridPane.setMinSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapGridPane.setMaxSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapGridPane.setAlignment(Pos.TOP_RIGHT);
        Minimap minimap = new Minimap();
        GridPane minimapPane = minimap.renderMinimap(Engine.getInstance().getMap());
        minimapGridPane.getChildren().add(minimapPane);

        minimapView.setHgap(0);
        minimapView.setVgap(0);
        minimapView.setPrefSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapView.setMinSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapView.setMaxSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapView.setAlignment(Pos.TOP_LEFT);
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(220);
        rectangle.setHeight(125);
        rectangle.setStroke(Color.RED);
        rectangle.setStrokeWidth(2);
        rectangle.setFill(Color.TRANSPARENT);
        minimapView.getChildren().add(rectangle);

        updateMoneyDisplay(); //Initial update of Money

        //For further update, use:
        /*
        Engine.getInstance().getMoney().changeMoney(100);
        GameMenuController.instance.updateMoneyDisplay();
         */


        setUpMapInteraction();
    }


    public void setUpMapInteraction()
    {
        // TODO: Add Animal Spawning Buttons;
        bottomGameButtons.add(roadButton);
        bottomGameButtons.add(grassButton);
        bottomGameButtons.add(bushButton);
        bottomGameButtons.add(treeButton);
        bottomGameButtons.add(waterButton);
        bottomGameButtons.add(removeButton);


        for(Button button : bottomGameButtons)
        {
            button.addEventHandler(MouseEvent.MOUSE_CLICKED, e ->
            {
                if(selectedButton == button)
                {
                    selectedButton.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
                    selectedButton = null;
                    cursorBehaviour = CursorOption.None;
                }
                else
                {
                    if(selectedButton != null)
                    {
                        selectedButton.setStyle("");
                        selectedButton.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
                    }
                    selectedButton = button;
                    selectedButton.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, CornerRadii.EMPTY,Insets.EMPTY)));
                    cursorBehaviour = CursorOption.toCursorOption(selectedButton.getUserData().toString());
                }

            }
            );
        }



    }
    public void updateMoneyDisplay() {
        int money = Engine.getInstance().getMoney().getMoney();
        moneyLabel.setText(String.format("%,d $", money));
    }

    @Override
    public void init() {
    }
}
