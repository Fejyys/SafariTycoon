package me.pixelbetyarok;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.input.Input;
import com.almasb.fxgl.input.UserAction;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.factory.GameEntityFactory;
import me.pixelbetyarok.ui.ParkSceneFactory;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import me.pixelbetyarok.ui.GameMenuController;

import java.io.IOException;
import java.util.HashSet;

import static com.almasb.fxgl.dsl.FXGLForKtKt.*;

public class Pixelbetyarok extends GameApplication {

    private static Pixelbetyarok instance;

    private static final int MAP_PADDING = 200;
    private static final int MAP_MOVEMENT_SPEED = 20;

    private final Point mapViewportOffset = new Point(0, 0);
    private final HashSet<KeyCode> keysPressed = new HashSet<>();
    private GridPane mapGridPane;
    private GridPane minimapGridPane;
    private GridPane minimapView;

    public static Pixelbetyarok getInstance() {
        return instance;
    }

    public Point getMapViewportOffset() {
        return mapViewportOffset;
    }

    @Override
    protected void initSettings(GameSettings gameSettings) {
        instance = this;
        gameSettings.setTitle("Szafari");
        gameSettings.setWidth(Engine.WIDTH);
        gameSettings.setHeight(Engine.HEIGHT);
        gameSettings.setVersion("0.0.0");
        gameSettings.setIntroEnabled(false);
        gameSettings.setMainMenuEnabled(true);
        gameSettings.setSceneFactory(new ParkSceneFactory());
    }

    @Override
    protected void initGame() {
        super.initGame();

        getGameWorld().addEntityFactory(new GameEntityFactory());
    }

    @Override
    protected void initUI()
    {
        super.initUI();
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/assets/game-ui.fxml"));
            Node gameUI = loader.load();
            mapGridPane = (GridPane) gameUI.lookup("#mapGridPane");
            minimapGridPane = (GridPane) gameUI.lookup("#minimapGridPane");
            minimapView = (GridPane) gameUI.lookup("#minimapView");
            gameUI.setViewOrder(10);
            FXGL.getGameScene().getContentRoot().getChildren().add(gameUI); //TODO: separate ui and map
            // Engine.getInstance().addHerbivore(spawn("elephant", 10, 10));

            GameMenuController.instance.updateMoneyDisplay();
        }
        catch (IOException e)
        {
            System.err.println("An IO error has occurred: " + e.getMessage());
            e.printStackTrace();

        }
    }

    @Override
    protected void initInput() {
        Input input = getInput();
        for(KeyCode keyCode : new KeyCode[] {
            KeyCode.UP, KeyCode.LEFT, KeyCode.DOWN, KeyCode.RIGHT,
            KeyCode.W, KeyCode.A, KeyCode.S, KeyCode.D,
        }) {
            input.addAction(new UserAction("KeyPress" + keyCode.getName()) {
                @Override
                protected void onActionBegin() {
                    keysPressed.add(keyCode);
                }

                @Override
                protected void onActionEnd() {
                    keysPressed.remove(keyCode);
                }
            }, keyCode);
        }
    }

    @Override
    protected void onUpdate(double tpf) {
        if(mapGridPane != null && minimapGridPane != null)
        {


        int dx = 0, dy = 0;
        boolean up = keysPressed.contains(KeyCode.UP) || keysPressed.contains(KeyCode.W);
        boolean left = keysPressed.contains(KeyCode.LEFT) || keysPressed.contains(KeyCode.A);
        boolean down = keysPressed.contains(KeyCode.DOWN) || keysPressed.contains(KeyCode.S);
        boolean right = keysPressed.contains(KeyCode.RIGHT) || keysPressed.contains(KeyCode.D);
        if(up && !down) dy = -MAP_MOVEMENT_SPEED;
        else if(down && !up) dy = MAP_MOVEMENT_SPEED;
        if(left && !right) dx = -MAP_MOVEMENT_SPEED;
        else if(right && !left) dx = MAP_MOVEMENT_SPEED;

        mapGridPane.applyCss();
        mapGridPane.requestLayout();

        minimapGridPane.applyCss();
        minimapGridPane.requestLayout();

        minimapView.applyCss();
        minimapView.requestLayout();

        if(mapGridPane.getLayoutBounds().getWidth() < 1 || mapGridPane.getLayoutBounds().getHeight() < 1) return;
        int mapGridPaneWidth = Engine.getInstance().getMap().getTiles().getFirst().size() * Tile.SIZE;
        int mapGridPaneHeight = Engine.getInstance().getMap().getTiles().size() * Tile.SIZE;
        mapViewportOffset.setX(Math.clamp(
            mapViewportOffset.getX() + dx,
            -MAP_PADDING,
            mapGridPaneWidth - Engine.WIDTH + MAP_PADDING
        ));
        mapViewportOffset.setY(Math.clamp(
            mapViewportOffset.getY() + dy,
            -MAP_PADDING,
            mapGridPaneHeight - Engine.HEIGHT + MAP_PADDING
        ));
        mapGridPane.setTranslateX(-mapViewportOffset.getX());
        mapGridPane.setTranslateY(-mapViewportOffset.getY());

        int minimapViewX = (int) (mapViewportOffset.getX()/5);
        if (mapViewportOffset.getX() <= 0){
            minimapViewX = 0;
        } else if (mapViewportOffset.getX()/5 + 220 > Engine.MINIMAP_WIDTH) {
            minimapViewX = Engine.MINIMAP_WIDTH - 220;
        }

        int minimapViewY = (int) (mapViewportOffset.getY()/5);
        if (mapViewportOffset.getY() <= 0){
            minimapViewY = 0;
        } else if (mapViewportOffset.getY()/5 + 125 > Engine.MINIMAP_HEIGHT) {
            minimapViewY = Engine.MINIMAP_HEIGHT - 127;
        }

        minimapView.setTranslateX(minimapViewX);
        minimapView.setTranslateY(minimapViewY);
        Engine.getInstance().onUpdate(tpf);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
