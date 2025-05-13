package me.pixelbetyarok.ui;

import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.app.scene.SceneFactory;
import org.jetbrains.annotations.NotNull;

/**
 * A custom scene factory that creates game-specific menu screens.
 * This class overrides the default FXGL scene factory to provide
 * custom implementations of main and pause menus for the Safari Park game.
 */
public class ParkSceneFactory extends SceneFactory {
    
    /**
     * Creates a new main menu for the game.
     * This method is called by the FXGL engine when the main menu needs to be displayed.
     *
     * @return A custom implementation of the main menu specific to the Safari Park game
     */
    @Override @NotNull
    public FXGLMenu newMainMenu()
    {
        return new ParkMainMenu(MenuType.MAIN_MENU);
    }
    
    /**
     * Creates a new game menu (pause menu) for the game.
     * This method is called by the FXGL engine when the game is paused.
     *
     * @return A custom implementation of the pause menu specific to the Safari Park game
     */
    @Override @NotNull
    public FXGLMenu newGameMenu()
    {
        return new ParkPauseMenu(MenuType.GAME_MENU);
    }



}
