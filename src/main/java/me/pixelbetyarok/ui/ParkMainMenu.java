package me.pixelbetyarok.ui;
import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import javafx.scene.layout.*;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.ui.mainmenu.LoadMenu;
import me.pixelbetyarok.ui.mainmenu.MainMenu;
import me.pixelbetyarok.ui.mainmenu.StartMenu;
import me.pixelbetyarok.ui.mainmenu.TutorialMenu;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.Random;

public class ParkMainMenu extends FXGLMenu {

    private final LoadMenu loadMenu;
    private final Pane mainMenu,startMenu, tutorialMenu;

    public ParkMainMenu(MenuType type) {
        super(type);
        mainMenu = new MainMenu(this);
        startMenu = new StartMenu(this);
        loadMenu = new LoadMenu(this);
        tutorialMenu = new TutorialMenu(this);
        getContentRoot().getChildren().addAll(mainMenu,startMenu, loadMenu,tutorialMenu);
    }

    public void hide()
    {
        mainMenu.setVisible(false);
        tutorialMenu.setVisible(false);
        loadMenu.setVisible(false);
        startMenu.setVisible(false);
    }
    public void showMainMenu()
    {
        show(mainMenu);
    }
    public void showLoadMenu()
    {
        loadMenu.refresh();
        show(loadMenu);
    }
    public void showTutorialMenu()
    {
        show(tutorialMenu);
    }
    public void showStartMenu()
    {
        show(startMenu);
    }
    private void show(Pane e)
    {
        hide();
        e.setVisible(true);
    }
    public void startNewGame(String gameName, Difficulty difficulty)
    {
        Engine.createInstance(gameName,difficulty, (new Random()).nextLong());
        fireNewGame();
    }
    public void loadGame(Engine engine) {
        Engine.setDeserializedInstance(engine);
        for (ArrayList<Tile> row : Engine.getInstance().getMap().getTiles()) {
            for (Tile tile : row) {
                tile.updateView();
                System.out.println("updateView LOAD");
            }
        }
        fireNewGame();
    }
    public void quit()
    {
        fireExit();
    }
}
