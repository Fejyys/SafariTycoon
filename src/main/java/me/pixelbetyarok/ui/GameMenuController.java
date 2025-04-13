package me.pixelbetyarok.ui;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.ui.UIController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.geometry.Pos;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.GameSpeed;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Tile;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;

public class GameMenuController implements UIController
{
    public static GameMenuController instance;

    public Line bottomLine;
    public Line topLine;
    public Line leftLine;
    public Line rightLine;

    @FXML
    private Label timeLabel;
    public GameMenuController() {
        instance = this;
    }
    @FXML
    private Button menubutton;
    @FXML
    private GridPane mapGridPane;
    @FXML
    private GridPane minimapGridPane;
    @FXML
    public GridPane minimapViewLeft;
    @FXML
    public GridPane minimapViewRight;
    @FXML
    public GridPane minimapViewTop;
    @FXML
    public GridPane minimapViewBottom;
    @FXML
    private Label moneyLabel;

    private final SimpleDateFormat timeLabelFormat = new SimpleDateFormat("yyyy-MM-dd HH:00");
    ArrayList<Button> bottomGameButtons = new ArrayList<>(); // For the single buttons at the bottom of the screen
    ArrayList<MenuItem> bottomMenuItems = new ArrayList<>(); // For the buttons inside the menu buttons
    @FXML
    private Button roadButton;
    @FXML
    private MenuItem grassButton;
    @FXML
    private MenuItem bushButton;
    @FXML
    private MenuItem treeButton;
    @FXML
    private MenuItem elephantButton;
    @FXML
    private MenuItem giraffeButton;
    @FXML
    private MenuItem zebraButton;
    @FXML
    private MenuItem gepardButton;
    @FXML
    private MenuItem hyenaButton;
    @FXML
    private MenuItem lionButton;
    @FXML
    private Button waterButton;
    @FXML
    private Button rangerButton;
    @FXML
    private Button removeButton;
    @FXML
    private Button jeepButton;
    @FXML
    private Slider feeSlider;
    @FXML
    private Label feeLabel;
    private Button  selectedButton;
    private CursorOption cursorBehaviour = CursorOption.NONE;



    // TODO: Fill out FXML IDs, link buttons to their functions and create empty methods for their actions.
    public void initialize()
    {

        feeLabel.setText("Fee: 50$");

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
            for (Tile tile : row) {
                tile.getView().addEventHandler(MouseEvent.MOUSE_CLICKED, e -> handleTileClick(tile));
                mapGridPane.addRow(rowIdx, tile.getView());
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

        minimapViewLeft.setHgap(0);
        minimapViewLeft.setVgap(0);
        minimapViewLeft.setPrefSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewLeft.setMinSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewLeft.setMaxSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewLeft.setAlignment(Pos.TOP_LEFT);
        leftLine = new Line(0,0,0,125);
        leftLine.setStroke(Color.RED);
        leftLine.setStrokeWidth(2);
        minimapViewLeft.getChildren().add(leftLine);

        minimapViewRight.setHgap(0);
        minimapViewRight.setVgap(0);
        minimapViewRight.setPrefSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewRight.setMinSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewRight.setMaxSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewRight.setAlignment(Pos.TOP_LEFT);
        rightLine = new Line(220,0,220,125);
        rightLine.setStroke(Color.RED);
        rightLine.setStrokeWidth(2);
        minimapViewRight.getChildren().add(rightLine);

        minimapViewTop.setHgap(0);
        minimapViewTop.setVgap(0);
        minimapViewTop.setPrefSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewTop.setMinSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewTop.setMaxSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewTop.setAlignment(Pos.TOP_LEFT);
        topLine = new Line(0,0,220,0);
        topLine.setStroke(Color.RED);
        topLine.setStrokeWidth(2);
        minimapViewTop.getChildren().add(topLine);

        minimapViewBottom.setHgap(0);
        minimapViewBottom.setVgap(0);
        minimapViewBottom.setPrefSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewBottom.setMinSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewBottom.setMaxSize(Engine.MINIMAP_WIDTH, Engine.MINIMAP_HEIGHT);
        minimapViewBottom.setAlignment(Pos.TOP_LEFT);
        bottomLine = new Line(0,125,220,125);
        bottomLine.setStroke(Color.RED);
        bottomLine.setStrokeWidth(2);
        minimapViewBottom.getChildren().add(bottomLine);
        feeSlider.valueProperty().addListener((observable,oldValue,newValue)
     -> {
            feeLabel.setText("Fee: " + newValue.intValue() + "$");
            Engine.getInstance().setEntranceFee(newValue.intValue());
        });
        updateMoneyDisplay(); //Initial update of Money

        //For further update, use:
        /*
        Engine.getInstance().getMoney().changeMoney(100);
        GameMenuController.instance.updateMoneyDisplay();
         */


        setUpMapInteraction();
    }

    private void handleTileClick(Tile tile)
    {
        switch(cursorBehaviour)
        {
            case CursorOption.NONE -> {
                return;
            }
            case CursorOption.GRASS -> Engine.getInstance().buyLand(tile,Nature.GRASS, "", 0);
            case CursorOption.BUSH -> Engine.getInstance().buyLand(tile,Nature.BUSH,"", 0);
            case CursorOption.WATER -> Engine.getInstance().buyLand(tile,Nature.WATER, "", 0);
            case CursorOption.TREE -> Engine.getInstance().buyLand(tile,Nature.TREE, "", 0);
            case CursorOption.ROAD -> {
                ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
                handleRoadPurchase(tile, 1);
                if (tile.getPosY() - 1 >= 0){
                    Tile tileAbove = tiles.get(tile.getPosY() - 1).get(tile.getPosX());
                    if(tileAbove.getNature() == Nature.ROAD){handleRoadPurchase(tileAbove, 0);}
                }
                if (tile.getPosY() + 1 <= tiles.size() - 1){
                    Tile tileBelow = tiles.get(tile.getPosY() + 1).get(tile.getPosX());
                    if(tileBelow.getNature() == Nature.ROAD){handleRoadPurchase(tileBelow, 0);}
                }
                if (tile.getPosX() - 1 >= 0){
                    Tile tileLeft = tiles.get(tile.getPosY()).get(tile.getPosX() - 1);
                    if(tileLeft.getNature() == Nature.ROAD){handleRoadPurchase(tileLeft, 0);}
                }
                if (tile.getPosX() + 1 <= tiles.get(tile.getPosY()).size() - 1){
                    Tile tileRight = tiles.get(tile.getPosY()).get(tile.getPosX() + 1);
                    if(tileRight.getNature() == Nature.ROAD){handleRoadPurchase(tileRight, 0);}
                }
            }
            case CursorOption.REMOVE -> Engine.getInstance().buyLand(tile,Nature.EMPTY, "", 0);
            default ->
            {
             Engine.getInstance().buyEntity(tile, cursorBehaviour);

            }
        }
        minimapGridPane.getChildren().clear();
        Minimap minimap = new Minimap();
        GridPane minimapPane = minimap.renderMinimap(Engine.getInstance().getMap());
        minimapGridPane.getChildren().add(minimapPane);
        updateMoneyDisplay();
        if (!(tile.getNature() == Nature.ROAD)){
            tile.updateView();
        }
    }


    public void setUpMapInteraction()
    {
        jeepButton.addEventHandler(MouseEvent.MOUSE_CLICKED,e -> Engine.getInstance().buyJeep());
        bottomGameButtons.add(roadButton);
        bottomGameButtons.add(waterButton);
        bottomGameButtons.add(removeButton);
        bottomGameButtons.add(rangerButton);

        bottomMenuItems.add(grassButton);
        bottomMenuItems.add(bushButton);
        bottomMenuItems.add(treeButton);

        bottomGameButtons.add((Button) grassButton.getGraphic());
        bottomGameButtons.add((Button) bushButton.getGraphic());
        bottomGameButtons.add((Button) treeButton.getGraphic());

        bottomMenuItems.add(giraffeButton);
        bottomMenuItems.add(elephantButton);
        bottomMenuItems.add(zebraButton);

        bottomGameButtons.add((Button) giraffeButton.getGraphic());
        bottomGameButtons.add((Button) elephantButton.getGraphic());
        bottomGameButtons.add((Button) zebraButton.getGraphic());

        bottomMenuItems.add(gepardButton);
        bottomMenuItems.add(lionButton);
        bottomMenuItems.add(hyenaButton);

        bottomGameButtons.add((Button) gepardButton.getGraphic());
        bottomGameButtons.add((Button) lionButton.getGraphic());
        bottomGameButtons.add((Button) hyenaButton.getGraphic());

        for(Button button : bottomGameButtons)
        {
            button.setOnAction(e ->
            {
                setUpPlacementButton(button);
            }
            );
        }
        for(MenuItem menuItem : bottomMenuItems)
        {
            menuItem.addEventHandler(MouseEvent.MOUSE_CLICKED,e ->
            {
                menuItem.getGraphic().fireEvent(e);
            });
        }
    }
    @FXML
    private void setUpPlacementButton(Button button) {
        if(selectedButton == button)
        {
            selectedButton.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, new CornerRadii(5), Insets.EMPTY)));
            selectedButton = null;
            cursorBehaviour = CursorOption.NONE;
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

    public void updateTime(GregorianCalendar newCalendar) {

        timeLabel.setText(timeLabelFormat.format(newCalendar.getTime()));
    }

    public void updateMoneyDisplay() {
        int money = Engine.getInstance().getMoney().getMoney();
        moneyLabel.setText(String.format("%,d $", money));
    }

    @Override
    public void init() {
    }
    @FXML
    public void changeSpeed(ActionEvent actionEvent)
    {

        Button clickedButton = (Button) actionEvent.getSource();
        Engine.getInstance().setSpeed(GameSpeed.valueOf(clickedButton.getUserData().toString()));
    }

    public void handleRoadPurchase(Tile tile, int index){
        Nature nature = Nature.EMPTY;
        if(index == 1){
            nature = Nature.ROAD;
        }
        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        if(tile.getPosX() > 0 && tile.getPosX() < tiles.get(tile.getPosY()).size() - 1 && tile.getPosY() > 0 && tile.getPosY() < tiles.size() - 1) {
            Tile tileAbove = tiles.get(tile.getPosY() - 1).get(tile.getPosX());
            Tile tileBelow = tiles.get(tile.getPosY() + 1).get(tile.getPosX());
            Tile tileLeft = tiles.get(tile.getPosY()).get(tile.getPosX() - 1);
            Tile tileRight = tiles.get(tile.getPosY()).get(tile.getPosX() + 1);

            boolean top = tileAbove.getNature() == Nature.ROAD;
            boolean bottom = tileBelow.getNature() == Nature.ROAD;
            boolean left = tileLeft.getNature() == Nature.ROAD;
            boolean right = tileRight.getNature() == Nature.ROAD;

            if (top && bottom && left && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/cross.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/cross.png").toString(), 0);
                }
            } else if (top && bottom && left && !right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-l.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-l.png").toString(), 0);
                }
            } else if (top && bottom && !left && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-r.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-r.png").toString(), 0);
                }
            } else if (top && !bottom && left && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-u.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-u.png").toString(), 0);
                }
            } else if (!top && bottom && left && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-d.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-d.png").toString(), 0);
                }
            } else if (top && !bottom && left && !right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-lu.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-lu.png").toString(), 0);
                }
            } else if (top && !bottom && !left && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ru.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ru.png").toString(), 0);
                }
            } else if (!top && bottom && left && !right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ld.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ld.png").toString(), 0);
                }
            } else if (!top && bottom && !left && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-rd.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-rd.png").toString(), 0);
                }
            } else if (top || bottom) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosX() == 0 && tile.getPosY() == 0) {
            Tile tileBelow = tiles.get(1).get(0);
            Tile tileRight = tiles.get(0).get(1);
            boolean bottom = tileBelow.getNature() == Nature.ROAD;
            boolean right = tileRight.getNature() == Nature.ROAD;
            if (right && bottom) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-rd.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-rd.png").toString(), 0);
                }
            } else if (bottom) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosX() == 0 && tile.getPosY() == tiles.size() - 1) {
            Tile tileAbove = tiles.get(tiles.size() - 2).get(0);
            Tile tileRight = tiles.get(tiles.size() - 1).get(1);
            boolean above = tileAbove.getNature() == Nature.ROAD;
            boolean right = tileRight.getNature() == Nature.ROAD;
            if (right && above) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ru.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ru.png").toString(), 0);
                }
            } else if (above) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosX() == tiles.get(tile.getPosY()).size() - 1 && tile.getPosY() == 0) {
            Tile tileBelow = tiles.get(1).get(tiles.get(tile.getPosY()).size() - 1);
            Tile tileLeft = tiles.get(0).get(tiles.get(tile.getPosY()).size() - 2);
            boolean bottom = tileBelow.getNature() == Nature.ROAD;
            boolean left = tileLeft.getNature() == Nature.ROAD;
            if (left && bottom) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ld.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ld.png").toString(), 0);
                }
            } else if (bottom) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosX() == tiles.get(tile.getPosY()).size() - 1 && tile.getPosY() == tiles.size() - 1) {
            Tile tileAbove = tiles.get(tiles.size() - 2).get(tiles.get(tile.getPosY()).size() - 1);
            Tile tileLeft = tiles.get(tiles.size() - 1).get(tiles.get(tile.getPosY()).size() - 2);
            boolean above = tileAbove.getNature() == Nature.ROAD;
            boolean left = tileLeft.getNature() == Nature.ROAD;
            if (left && above) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-lu.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-lu.png").toString(), 0);
                }
            } else if (above) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosX() == 0) {
            Tile tileAbove = tiles.get(tile.getPosY() - 1).get(0);
            Tile tileRight = tiles.get(tile.getPosY()).get(1);
            Tile tileBelow = tiles.get(tile.getPosY() + 1).get(0);
            boolean above = tileAbove.getNature() == Nature.ROAD;
            boolean right = tileRight.getNature() == Nature.ROAD;
            boolean below = tileBelow.getNature() == Nature.ROAD;
            if (right && above && below) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-r.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-r.png").toString(), 0);
                }
            } else if (above && right) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ru.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ru.png").toString(), 0);
                }
            } else if (below && right){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-rd.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-rd.png").toString(), 0);
                }
            } else if (above && below){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosY() == 0) {
            Tile tileLeft = tiles.get(0).get(tile.getPosX() - 1);
            Tile tileRight = tiles.get(0).get(tile.getPosX() + 1);
            Tile tileBelow = tiles.get(1).get(tile.getPosX());
            boolean left = tileLeft.getNature() == Nature.ROAD;
            boolean right = tileRight.getNature() == Nature.ROAD;
            boolean below = tileBelow.getNature() == Nature.ROAD;
            if (right && left && below) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-d.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-d.png").toString(), 0);
                }
            } else if (!right && !left && below) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else if (below && right){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-rd.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-rd.png").toString(), 0);
                }
            } else if (left && below){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ld.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ld.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosX() == tiles.get(tile.getPosY()).size() - 1) {
            Tile tileAbove = tiles.get(tile.getPosY() - 1).get(tiles.get(tile.getPosY()).size() - 1);
            Tile tileLeft = tiles.get(tile.getPosY()).get(tiles.get(tile.getPosY()).size() - 2);
            Tile tileBelow = tiles.get(tile.getPosY() + 1).get(tiles.get(tile.getPosY()).size() - 1);
            boolean above = tileAbove.getNature() == Nature.ROAD;
            boolean left = tileLeft.getNature() == Nature.ROAD;
            boolean below = tileBelow.getNature() == Nature.ROAD;
            if (left && above && below) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-l.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-l.png").toString(), 0);
                }
            } else if (above && left) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-lu.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-lu.png").toString(), 0);
                }
            } else if (below && left){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ld.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ld.png").toString(), 0);
                }
            } else if (above && below){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        } else if (tile.getPosY() == tiles.size() - 1) {
            Tile tileLeft = tiles.get(tiles.size() - 1).get(tile.getPosX() - 1);
            Tile tileRight = tiles.get(tiles.size() - 1).get(tile.getPosX() + 1);
            Tile tileAbove = tiles.get(tiles.size() - 2).get(tile.getPosX());
            boolean left = tileLeft.getNature() == Nature.ROAD;
            boolean right = tileRight.getNature() == Nature.ROAD;
            boolean above = tileAbove.getNature() == Nature.ROAD;
            if (right && left && above) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/t-u.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/t-u.png").toString(), 0);
                }
            } else if (!right && !left && above) {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/vertical.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/vertical.png").toString(), 0);
                }
            } else if (above && right){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-ru.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-ru.png").toString(), 0);
                }
            } else if (left && above){
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/turn-lu.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/turn-lu.png").toString(), 0);
                }
            } else {
                Engine.getInstance().buyLand(tile, nature, getClass().getResource("/textures/nature/horizontal.png").toString(), index);
                if (index == 0){
                    Engine.getInstance().buyLand(tile, Nature.ROAD, getClass().getResource("/textures/nature/horizontal.png").toString(), 0);
                }
            }
        }
    }
}
