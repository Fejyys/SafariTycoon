package me.pixelbetyarok.ui;

import com.almasb.fxgl.app.scene.FXGLMenu;
import com.almasb.fxgl.app.scene.MenuType;
import com.almasb.fxgl.dsl.FXGL;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import me.pixelbetyarok.core.Engine;

import java.io.*;

/**
 * Represents the pause menu screen in the safari park game.
 * This menu appears when the player pauses the game, providing options
 * to resume gameplay, save the current game state, or exit to the main menu.
 */
public class ParkPauseMenu extends FXGLMenu {
    
    /**
     * Constructs a new pause menu with the specified menu type.
     * This constructor sets up the UI elements including buttons for resuming,
     * saving, and exiting the game.
     *
     * @param menuType The type of menu, typically GAME_MENU for pause menus
     */
    public ParkPauseMenu(MenuType menuType)
    {
        super(menuType);
        Rectangle overlay = new Rectangle(0,0,1280,720);
        overlay.setFill(Color.BLACK);
        overlay.setOpacity(0.5);
        VBox vBox = new VBox(35);
        vBox.setOpacity(0.8);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPrefSize(1280,720);

        Label title = new Label("Szafari");
        title.setFont(Font.font(32));

        Button btnStart = new Button("Resume Game");
        btnStart.setFont(Font.font(24));
        btnStart.setPrefSize(550,55);
        btnStart.setOnAction(e -> fireResume());

        Button btnLoad = new Button("Save Game");
        btnLoad.setPrefSize(550,55);
        btnLoad.setOnAction(e -> saveGame());
        btnLoad.setFont(Font.font(24));

        Button btnExit = new Button("Exit Game");
        btnExit.setOnAction(e -> FXGL.getGameController().gotoMainMenu());
        btnExit.setPrefSize(265,55);
        btnExit.setFont(Font.font(24));

        HBox hBox = new HBox(20);
        hBox.setAlignment(Pos.CENTER);

        hBox.getChildren().addAll(btnExit);
        vBox.getChildren().addAll(title,btnStart, btnLoad, hBox);
        getContentRoot().getChildren().addAll(overlay,vBox);

    }
    
    /**
     * Saves the current game state to a file.
     * This method creates a directory for saves if it doesn't exist,
     * then serializes the game engine state to a binary file named with
     * the seed and game name.
     * 
     * @throws RuntimeException If there's an error during the file saving process
     */
    public void saveGame()
    {
        File savesDirectory = new File(System.getProperty("user.home") + "/.pixelbetyarok/saves/");
        savesDirectory.mkdirs();
        File saveFile = new File(savesDirectory, Engine.getInstance().getSeed() + "_" + Engine.getInstance().getGameName() + ".bin");
        try (FileOutputStream fileOutputStream = new FileOutputStream(saveFile)) {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(Engine.getInstance());
            objectOutputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
