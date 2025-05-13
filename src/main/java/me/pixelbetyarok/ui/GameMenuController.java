package me.pixelbetyarok.ui;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.ui.UIController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.GameSpeed;
import me.pixelbetyarok.entities.Poacher;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Tile;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Objects;

/**
 * The primary controller for the game's main UI.
 * This class handles all UI interactions for the safari park simulation, including
 * map rendering, minimap display, placement of elements (animals, plants, roads),
 * and UI updates for game state (money, time, satisfaction levels).
 */
public class GameMenuController implements UIController
{
    private static GameMenuController instance;
    public Label satisfactionLevel;

    private Line bottomLine;
    private Line topLine;
    private Line leftLine;
    private Line rightLine;

    @FXML
    private Label timeLabel;
    
    /**
     * Constructor for the GameMenuController.
     * Sets the static instance to this controller for singleton access.
     */
    public GameMenuController() {
        instance = this;
    }
    @FXML
    private Button menubutton;
    @FXML
    private GridPane mapGridPane;
    @FXML
    private Pane entityPane;
    @FXML
    private GridPane minimapGridPane;
    @FXML
    private GridPane minimapViewLeft;
    @FXML
    private GridPane minimapViewRight;
    @FXML
    private GridPane minimapViewTop;
    @FXML
    private GridPane minimapViewBottom;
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
    private ImageView satisfactionImage;
    @FXML
    private TextArea objectives;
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
    private Button selectedButton;
    private CursorOption cursorBehaviour = CursorOption.NONE;

    /**
     * Gets the singleton instance of the GameMenuController.
     * 
     * @return The singleton instance of this controller
     */
    public static GameMenuController getInstance() {
        return instance;
    }

    /**
     * Updates the game objectives display with current progress.
     * 
     * @param herbivores The current number of herbivores in the park
     * @param carnivores The current number of carnivores in the park
     * @param winningMonths The number of months spent fulfilling the winning conditions
     */
    public void updateObjectives(int herbivores, int carnivores, int winningMonths)
    {
        objectives.setText("Objective:\n\n-20 Carnivores (" + carnivores + ")\n\n-20 Herbivores ("+ herbivores+")\n\n Months spent fulfilling (" + winningMonths +")");
    }

    public Line getBottomLine() {
        return bottomLine;
    }

    public Line getTopLine() {
        return topLine;
    }

    public Line getRightLine() {
        return rightLine;
    }

    public Line getLeftLine() {
        return leftLine;
    }

    /**
     * Initializes the game UI components and their behaviors.
     * This method sets up the main map, minimap, UI controls, and event handlers.
     * It's called automatically by the FXGL framework after FXML loading.
     */
    public void initialize()
    {
        Engine.getInstance().initViewAfterDeserialization();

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
        updateMoneyDisplay(); 
        setUpMapInteraction();
    }

    /**
     * Handles click events on map tiles.
     * This method processes user interactions with the map tiles based on the current cursor behavior.
     * It manages placing nature elements, roads, and animals on the map.
     * 
     * @param tile The tile that was clicked
     */
    private void handleTileClick(Tile tile)
    {
        switch(cursorBehaviour)
        {
            case CursorOption.NONE -> {
                return;
            }
            case CursorOption.GRASS -> Engine.getInstance().buyLand(tile,Nature.GRASS);
            case CursorOption.BUSH -> Engine.getInstance().buyLand(tile,Nature.BUSH);
            case CursorOption.WATER -> Engine.getInstance().buyLand(tile,Nature.WATER);
            case CursorOption.TREE -> Engine.getInstance().buyLand(tile,Nature.TREE);
            case CursorOption.ROAD -> {
                ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
                handleRoad(tile);
                if (tile.getPosY() - 1 >= 0){
                    Tile tileAbove = tiles.get(tile.getPosY() - 1).get(tile.getPosX());
                    if(tileAbove.getNature() == Nature.ROAD){handleRoad(tileAbove);}
                }
                if (tile.getPosY() + 1 <= tiles.size() - 1){
                    Tile tileBelow = tiles.get(tile.getPosY() + 1).get(tile.getPosX());
                    if(tileBelow.getNature() == Nature.ROAD){handleRoad(tileBelow);}
                }
                if (tile.getPosX() - 1 >= 0){
                    Tile tileLeft = tiles.get(tile.getPosY()).get(tile.getPosX() - 1);
                    if(tileLeft.getNature() == Nature.ROAD){handleRoad(tileLeft);}
                }
                if (tile.getPosX() + 1 <= tiles.get(tile.getPosY()).size() - 1){
                    Tile tileRight = tiles.get(tile.getPosY()).get(tile.getPosX() + 1);
                    if(tileRight.getNature() == Nature.ROAD){handleRoad(tileRight);}
                }
            }
            case CursorOption.REMOVE -> {
                Engine.getInstance().buyLand(tile,Nature.EMPTY);
                ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
                if (tile.getPosY() - 1 >= 0){
                    Tile tileAbove = tiles.get(tile.getPosY() - 1).get(tile.getPosX());
                    if(tileAbove.getNature() == Nature.ROAD){handleRoad(tileAbove);}
                }
                if (tile.getPosY() + 1 <= tiles.size() - 1){
                    Tile tileBelow = tiles.get(tile.getPosY() + 1).get(tile.getPosX());
                    if(tileBelow.getNature() == Nature.ROAD){handleRoad(tileBelow);}
                }
                if (tile.getPosX() - 1 >= 0){
                    Tile tileLeft = tiles.get(tile.getPosY()).get(tile.getPosX() - 1);
                    if(tileLeft.getNature() == Nature.ROAD){handleRoad(tileLeft);}
                }
                if (tile.getPosX() + 1 <= tiles.get(tile.getPosY()).size() - 1){
                    Tile tileRight = tiles.get(tile.getPosY()).get(tile.getPosX() + 1);
                    if(tileRight.getNature() == Nature.ROAD){handleRoad(tileRight);}
                }
            }
            default -> Engine.getInstance().buyEntity(tile, cursorBehaviour);
        }
        minimapGridPane.getChildren().clear();
        Minimap minimap = new Minimap();
        GridPane minimapPane = minimap.renderMinimap(Engine.getInstance().getMap());
        minimapGridPane.getChildren().add(minimapPane);
        updateMoneyDisplay();
        if (!(tile.getNature() == Nature.ROAD)){
            tile.updateView("");
        }
    }


    /**
     * Sets up map interaction buttons and their event handlers.
     * This method initializes all the bottom panel buttons that control
     * placement of elements on the map, including roads, water, nature elements,
     * and animals.
     */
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
                    setUpPlacementButton(button)
            );
        }
        for(MenuItem menuItem : bottomMenuItems)
        {
            menuItem.addEventHandler(MouseEvent.MOUSE_CLICKED,e ->
                    menuItem.getGraphic().fireEvent(e));
        }
    }
    /**
     * Configures a button for placing elements on the map.
     * This method sets up the visual state and behavior of placement buttons,
     * handling the selection/deselection logic and changing the cursor behavior.
     * 
     * @param button The button being configured for placement functionality
     */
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

    /**
     * Updates the time display with the provided calendar.
     * 
     * @param newCalendar The calendar containing the new time to display
     */
    public void updateTime(GregorianCalendar newCalendar) {

        timeLabel.setText(timeLabelFormat.format(newCalendar.getTime()));
    }

    /**
     * Updates the money display to show the current player balance.
     * This method formats the money amount with commas and a dollar sign.
     */
    public void updateMoneyDisplay() {
        int money = Engine.getInstance().getMoney().getMoney();
        moneyLabel.setText(String.format("%,d $", money));
    }

    public CursorOption getCursorBehaviour()
    {
        return cursorBehaviour;
    }
    @Override
    public void init() {
    }
    
    /**
     * Handles game speed change requests from the UI.
     * Changes the game speed based on the user data of the clicked button.
     * 
     * @param actionEvent The event representing the button click
     */
    @FXML
    public void changeSpeed(ActionEvent actionEvent)
    {

        Button clickedButton = (Button) actionEvent.getSource();
        Engine.getInstance().setSpeed(GameSpeed.valueOf(clickedButton.getUserData().toString()));
    }

    /**
     * Handles road placement and updates road connections.
     * This method determines the appropriate road texture based on surrounding roads
     * and updates the visual representation of the road.
     * 
     * @param tile The tile where the road is being placed or updated
     */
    public void handleRoad(Tile tile){

        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();

        Tile tileAbove = null;
        Tile tileBelow = null;
        Tile tileLeft = null;
        Tile tileRight = null;

        boolean top = false;
        boolean bottom = false;
        boolean left = false;
        boolean right = false;

        if(tile.getPosX() > 0 && tile.getPosX() < tiles.get(tile.getPosY()).size() - 1 && tile.getPosY() > 0 && tile.getPosY() < tiles.size() - 1) {

            tileAbove = tiles.get(tile.getPosY() - 1).get(tile.getPosX());
            tileBelow = tiles.get(tile.getPosY() + 1).get(tile.getPosX());
            tileLeft = tiles.get(tile.getPosY()).get(tile.getPosX() - 1);
            tileRight = tiles.get(tile.getPosY()).get(tile.getPosX() + 1);

        } else if (tile.getPosX() == 0 && tile.getPosY() == 0) {

            tileBelow = tiles.get(1).getFirst();
            tileRight = tiles.getFirst().get(1);

        } else if (tile.getPosX() == 0 && tile.getPosY() == tiles.size() - 1) {

            tileAbove = tiles.get(tiles.size() - 2).getFirst();
            tileRight = tiles.getLast().get(1);

        } else if (tile.getPosX() == tiles.get(tile.getPosY()).size() - 1 && tile.getPosY() == 0) {

            tileBelow = tiles.get(1).get(tiles.get(tile.getPosY()).size() - 1);
            tileLeft = tiles.getFirst().get(tiles.get(tile.getPosY()).size() - 2);

        } else if (tile.getPosX() == tiles.get(tile.getPosY()).size() - 1 && tile.getPosY() == tiles.size() - 1) {

            tileAbove = tiles.get(tiles.size() - 2).get(tiles.get(tile.getPosY()).size() - 1);
            tileLeft = tiles.getLast().get(tiles.get(tile.getPosY()).size() - 2);

        } else if (tile.getPosX() == 0) {

            tileAbove = tiles.get(tile.getPosY() - 1).getFirst();
            tileRight = tiles.get(tile.getPosY()).get(1);
            tileBelow = tiles.get(tile.getPosY() + 1).getFirst();

        } else if (tile.getPosY() == 0) {

            tileLeft = tiles.getFirst().get(tile.getPosX() - 1);
            tileRight = tiles.getFirst().get(tile.getPosX() + 1);
            tileBelow = tiles.get(1).get(tile.getPosX());

        } else if (tile.getPosX() == tiles.get(tile.getPosY()).size() - 1) {

            tileAbove = tiles.get(tile.getPosY() - 1).get(tiles.get(tile.getPosY()).size() - 1);
            tileLeft = tiles.get(tile.getPosY()).get(tiles.get(tile.getPosY()).size() - 2);
            tileBelow = tiles.get(tile.getPosY() + 1).get(tiles.get(tile.getPosY()).size() - 1);

        } else if (tile.getPosY() == tiles.size() - 1) {

            tileLeft = tiles.getLast().get(tile.getPosX() - 1);
            tileRight = tiles.getLast().get(tile.getPosX() + 1);
            tileAbove = tiles.get(tiles.size() - 2).get(tile.getPosX());

        }

        if (tileAbove != null){
            top = tileAbove.getNature() == Nature.ROAD;
        }

        if (tileBelow != null){
            bottom = tileBelow.getNature() == Nature.ROAD;
        }

        if (tileLeft != null){
            left = tileLeft.getNature() == Nature.ROAD;
        }

        if (tileRight != null){
            right = tileRight.getNature() == Nature.ROAD;
        }

        Engine.getInstance().buyLand(tile, Nature.ROAD);

        if (tile.equals(Engine.getInstance().getMap().getExit())
        || tile.equals(Engine.getInstance().getMap().getEntrance())) {
            if (tile.getPosY() == 0){
                top = true;
            } else if (tile.getPosY() == Engine.getInstance().getMap().getTiles().size() - 1){
                bottom = true;
            } else if (tile.getPosX() == 0){
                left = true;
            } else if (tile.getPosX() == Engine.getInstance().getMap().getTiles().get(tile.getPosY()).size() - 1){
                right = true;
            }
        }

        tile.updateView(fileName(top, bottom, left, right));

    }

    /**
     * Determines the appropriate road texture filename based on connections.
     * This method calculates which road texture to use (straight, curve, T-junction, etc.)
     * based on the presence of connecting roads in each direction.
     * 
     * @param above Whether there's a road above the current tile
     * @param below Whether there's a road below the current tile
     * @param left Whether there's a road to the left of the current tile
     * @param right Whether there's a road to the right of the current tile
     * @return The filename of the appropriate road texture
     */
    private String fileName (boolean above, boolean below, boolean left, boolean right) {
        StringBuilder sb = new StringBuilder("/textures/nature/");
        int a = 0;
        int b = 0;
        int l = 0;
        int r = 0;
        if (above){a = 1;}
        if (below){b = 1;}
        if (left){l = 1;}
        if (right){r = 1;}
        switch (a + b + l + r){
            case 4 -> sb.append("cross");
            case 3 ->  {
                sb.append("t-");
                if(!above){sb.append("d");}
                if(!below){sb.append("u");}
                if(!left){sb.append("r");}
                if(!right){sb.append("l");}
            }
            case 2 ->  {
                if(above && below){
                    sb.append("vertical");
                } else if(left && right){
                    sb.append("horizontal");
                } else {
                    sb.append("turn-");
                    if (right){sb.append("r");} else {sb.append("l");}
                    if (above){sb.append("u");} else {sb.append("d");}
                }
            }
            case 1 ->  {
                if(above || below){sb.append("vertical");} else {sb.append("horizontal");}
            }
            case 0 -> sb.append("horizontal");
        }
        sb.append(".png");
        return sb.toString();
    }

    /**
     * Updates the visitor satisfaction display.
     * Changes the satisfaction icon and percentage based on the current
     * satisfaction level.
     * 
     * @param satisfaction The satisfaction level as a value between 0.0 and 1.0
     */
    public void updateSatisfaction(double satisfaction)
    {
        if(satisfaction > 0.75)
        {
            satisfactionImage.setImage(new Image(
                    Objects.requireNonNull(GameMenuController.class.getResource("/assets/graphics/controls/happy.png"))
                            .toString()));
        }
        else if(satisfaction > 0.4)
        {
            satisfactionImage.setImage(new Image(
                    Objects.requireNonNull(GameMenuController.class.getResource("/assets/graphics/controls/neutral.png"))
                            .toString()));
        }
        else
        {
            satisfactionImage.setImage(new Image(
                    Objects.requireNonNull(GameMenuController.class.getResource("/assets/graphics/controls/sad.png"))
                            .toString()));
        }
        satisfactionLevel.setText(Math.round(satisfaction*100) + "%");
    }
    public Pane getEntityPane() {
        return entityPane;
    }
}
