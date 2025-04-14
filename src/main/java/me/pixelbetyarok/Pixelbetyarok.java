package me.pixelbetyarok;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.input.Input;
import com.almasb.fxgl.input.UserAction;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.GameSpeed;
import me.pixelbetyarok.entities.factory.EntityType;
import me.pixelbetyarok.entities.factory.GameEntityFactory;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.ParkSceneFactory;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.util.serialization.EnumTypeAdapter;
import me.pixelbetyarok.util.serialization.PolymorphicListTypeAdapterFactory;
import me.pixelbetyarok.util.serialization.RuntimeTypeAdapterFactory;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Tile;
import me.pixelbetyarok.ui.GameMenuController;

import java.io.IOException;
import java.util.HashSet;

import static com.almasb.fxgl.dsl.FXGLForKtKt.*;

public class Pixelbetyarok extends GameApplication {

    private static Pixelbetyarok instance;
    private static final Gson gsonInstance = new GsonBuilder()
            .registerTypeAdapterFactory(new RuntimeTypeAdapterFactory<>(Engine.class, "@type"))
            .registerTypeAdapterFactory(new PolymorphicListTypeAdapterFactory<>(Engine.class, "@type"))
            .registerTypeAdapter(Difficulty.class, new EnumTypeAdapter<>(Difficulty.class))
            .registerTypeAdapter(GameSpeed.class, new EnumTypeAdapter<>(GameSpeed.class))
            .registerTypeAdapter(EntityType.class, new EnumTypeAdapter<>(EntityType.class))
            .registerTypeAdapter(CursorOption.class, new EnumTypeAdapter<>(CursorOption.class))
            .registerTypeAdapter(Decision.class, new EnumTypeAdapter<>(Decision.class))
            .registerTypeAdapter(Nature.class, new EnumTypeAdapter<>(Nature.class))
            .registerTypeAdapter(Terrain.class, new EnumTypeAdapter<>(Terrain.class))
            .create();

    private static final int MAP_PADDING = 200;
    private static final int MAP_MOVEMENT_SPEED = 20;

    private final Point mapViewportOffset = new Point(0, 0);
    private final HashSet<KeyCode> keysPressed = new HashSet<>();
    private GridPane mapGridPane;
    private GridPane minimapGridPane;
    private GridPane minimapViewLeft;
    private GridPane minimapViewRight;
    private GridPane minimapViewTop;
    private GridPane minimapViewBottom;
    private Pane entityPane;


    public static Pixelbetyarok getInstance() {
        return instance;
    }

    public static Gson getGsonInstance() {
        return gsonInstance;
    }

    public Point getMapViewportOffset() {
        return mapViewportOffset;
    }

    public Pane getEntityPane() {
        return entityPane;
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
            minimapViewLeft = (GridPane) gameUI.lookup("#minimapViewLeft");
            minimapViewRight = (GridPane) gameUI.lookup("#minimapViewRight");
            minimapViewTop = (GridPane) gameUI.lookup("#minimapViewTop");
            minimapViewBottom = (GridPane) gameUI.lookup("#minimapViewBottom");
            entityPane = (Pane) gameUI.lookup("#entityPane");
            FXGL.getGameScene().getContentRoot().getChildren().add(gameUI);

            GameMenuController.getInstance().updateMoneyDisplay();
        }
        catch (IOException e)
        {
            System.err.println("An IO error has occurred: " + e.getMessage());
            e.printStackTrace();

        }
        if (Engine.getInstance().getMap().getExit().getPosY() == 0
                || Engine.getInstance().getMap().getExit().getPosY() ==
                Engine.getInstance().getMap().getTiles().size() - 1){
            Engine.getInstance().getMap().getExit().updateView("/textures/nature/vertical.png");
        }
        if (Engine.getInstance().getMap().getEntrance().getPosY() == 0
                || Engine.getInstance().getMap().getEntrance().getPosY() ==
                Engine.getInstance().getMap().getTiles().size() - 1){
            Engine.getInstance().getMap().getEntrance().updateView("/textures/nature/vertical.png");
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

        entityPane.setTranslateX(-mapViewportOffset.getX());
        entityPane.setTranslateY(-mapViewportOffset.getY());


            minimapViewLeft.setTranslateX(mapViewportOffset.getX()/5.9 + 4);
            minimapViewLeft.setTranslateY(mapViewportOffset.getY()/5.9);

            minimapViewBottom.setTranslateY(mapViewportOffset.getY()/5.9 + 125);

            minimapViewRight.setTranslateX(mapViewportOffset.getX()/5.9 + 224);
            minimapViewRight.setTranslateY(mapViewportOffset.getY()/5.9);

            minimapViewTop.setTranslateY(mapViewportOffset.getY()/5.9);

            if (mapViewportOffset.getX() < 0){
                minimapViewLeft.setOpacity(0);
                GameMenuController.getInstance().topLine.setEndX(220 + mapViewportOffset.getX()/5.9);
                GameMenuController.getInstance().bottomLine.setEndX(220 + mapViewportOffset.getX()/5.9);
            } else {
                minimapViewLeft.setOpacity(1);
                minimapViewBottom.setTranslateX(mapViewportOffset.getX()/5.9 + 4);
                minimapViewTop.setTranslateX(mapViewportOffset.getX()/5.9 + 4);
                GameMenuController.getInstance().topLine.setEndX(220);
                GameMenuController.getInstance().bottomLine.setEndX(220);
            }

            if (mapViewportOffset.getY() > 425){
                minimapViewBottom.setOpacity(0);
                GameMenuController.getInstance().rightLine.setEndY(196 - mapViewportOffset.getY()/5.9);
                GameMenuController.getInstance().leftLine.setEndY(196 - mapViewportOffset.getY()/5.9);
            } else {
                minimapViewBottom.setOpacity(1);
                GameMenuController.getInstance().rightLine.setEndY(125);
                GameMenuController.getInstance().leftLine.setEndY(125);
            }


        Engine.getInstance().onUpdate(tpf);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
