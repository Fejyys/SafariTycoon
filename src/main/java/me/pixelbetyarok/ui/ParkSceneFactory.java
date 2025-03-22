package me.pixelbetyarok.ui;

import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.app.scene.SceneFactory;

public class ParkSceneFactory extends SceneFactory {
    @Override
    public FXGLMenu newMainMenu()
    {
        return new ParkMainMenu(MenuType.MAIN_MENU);
    }



}
