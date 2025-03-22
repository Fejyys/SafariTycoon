package me.pixelbetyarok.ui;

import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.app.scene.SceneFactory;
import org.jetbrains.annotations.NotNull;

public class ParkSceneFactory extends SceneFactory {
    @Override @NotNull
    public FXGLMenu newMainMenu()
    {
        return new ParkMainMenu(MenuType.MAIN_MENU);
    }
    @Override @NotNull
    public FXGLMenu newGameMenu()
    {
        return new ParkPauseMenu(MenuType.GAME_MENU);
    }



}
