package me.pixelbetyarok.ui;
import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.dsl.FXGL;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import me.pixelbetyarok.ui.mainmenu.LoadMenu;
import me.pixelbetyarok.ui.mainmenu.MainMenu;
import me.pixelbetyarok.ui.mainmenu.StartMenu;
import me.pixelbetyarok.ui.mainmenu.TutorialMenu;

public class ParkMainMenu extends FXGLMenu {

    private final Pane mainMenu,startMenu, tutorialMenu,loadMenu;

    public ParkMainMenu(MenuType type) {
        super(type);
        mainMenu = new MainMenu(this);
        mainMenu.setVisible(true);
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
    public void startNewGame()
    {
        fireNewGame();
    }
}
