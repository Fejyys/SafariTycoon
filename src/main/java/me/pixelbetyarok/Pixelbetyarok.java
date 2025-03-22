package me.pixelbetyarok;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import javafx.fxml.FXMLLoader;
import me.pixelbetyarok.core.MapGenerator;
import me.pixelbetyarok.ui.ParkSceneFactory;
import me.pixelbetyarok.world.Map;
import java.io.IOException;
import java.util.Random;

public class Pixelbetyarok extends GameApplication {

    @Override
    protected void initSettings(GameSettings gameSettings) {
        gameSettings.setTitle("Szafari");
        gameSettings.setWidth(1280);
        gameSettings.setHeight(720);
        gameSettings.setVersion("0.0.0");
        gameSettings.setIntroEnabled(false);
        gameSettings.setMainMenuEnabled(true);
        gameSettings.setSceneFactory(new ParkSceneFactory());
    }

    @Override
    protected void initGame() {
        super.initGame();

        Random random = new Random();
        long seed = random.nextLong();

        Map map = MapGenerator.generateMap(seed, 20, 15); // TODO: dynamic params
    }

    @Override
    protected void initUI()
    {
        super.initUI();
        try
        {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/assets/game-ui.fxml"));
            FXGL.getGameScene().addUINode(loader.load());
        }
        catch (IOException e)
        {
            System.err.println("An IO error has occurred: " + e.getMessage());
            e.printStackTrace();

        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
