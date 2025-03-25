package me.pixelbetyarok.ui;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.ui.UIController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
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
    public Button menubutton;
    @FXML
    public GridPane mapGridPane;
    @FXML
    public GridPane minimapGridPane;
    @FXML
    private Label moneyLabel;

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
        minimapGridPane.setPrefSize(356, 200);
        minimapGridPane.setMinSize(356, 200);
        minimapGridPane.setMaxSize(356, 200);
        minimapGridPane.setAlignment(Pos.TOP_RIGHT);
        Minimap minimap = new Minimap();
        GridPane minimapPane = minimap.renderMinimap(Engine.getInstance().getMap());
        minimapGridPane.getChildren().add(minimapPane);

        updateMoneyDisplay(); //Initial update of Money

        //For further update, use:
        /*
        Engine.getInstance().getMoney().changeMoney(100);
        GameMenuController.instance.updateMoneyDisplay();
         */

    }

    public void updateMoneyDisplay() {
        int money = Engine.getInstance().getMoney().getMoney();
        moneyLabel.setText(String.format("%,d $", money));
    }

    @Override
    public void init() {
    }
}
