package me.pixelbetyarok;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import javafx.fxml.FXMLLoader;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.ui.ParkSceneFactory;
import java.io.IOException;

public class Pixelbetyarok extends GameApplication {

    @Override
    protected void initSettings(GameSettings gameSettings) {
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
