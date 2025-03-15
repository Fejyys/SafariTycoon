package me.pixelbetyarok;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import me.pixelbetyarok.ui.ParkSceneFactory;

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

    public static void main(String[] args) {
        launch(args);
    }

}
