package me.pixelbetyarok.ui;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.ui.UIFactoryService;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;
import javafx.geometry.Pos;
import javafx.scene.shape.Rectangle;
import me.pixelbetyarok.core.Engine;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class GameOverPopup {

    public static void show(boolean win) {

        FXGL.getGameController().pauseEngine();

        UIFactoryService ui = FXGL.getUIFactoryService();

        String message = win
                ? "You Win! Great job Director!"
                : "You Lose! Try again!";

        Rectangle background = new Rectangle(400, 200, Color.rgb(0, 0, 0, 0.75));
        background.setArcWidth(20);
        background.setArcHeight(20);

        Text text = ui.newText(message, Color.LIGHTGRAY, 20);

        final VBox[] popupBox = new VBox[1];

        Button btn1;
        Button btn2 = null;

        if (win) {
            btn1 = ui.newButton("Save & Exit Game");
            btn1.setOnAction(e -> {
                File savesDirectory = new File(System.getProperty("user.home") + "/.pixelbetyarok/saves/");
                savesDirectory.mkdirs();
                File saveFile = new File(savesDirectory, Engine.getInstance().getSeed() + "_" + Engine.getInstance().getGameName() + ".bin");

                try (FileOutputStream fileOutputStream = new FileOutputStream(saveFile)) {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                    objectOutputStream.writeObject(Engine.getInstance());
                } catch (IOException er) {
                    throw new RuntimeException(er);
                }

                FXGL.getGameController().exit();
            });

            btn2 = ui.newButton("Continue");
            btn2.setOnAction(e -> {
                FXGL.getGameScene().removeUINode(popupBox[0]);
                FXGL.getGameController().resumeEngine();
                Engine.continued = true;
                FXGL.getGameScene().getContentRoot().getChildren().remove(popupBox[0]);
            });
        } else {
            btn1 = ui.newButton("Exit Game");
            btn1.setOnAction(e -> FXGL.getGameController().exit());
        }

        VBox box = new VBox(15, text, btn1);
        if (btn2 != null) box.getChildren().add(btn2);

        box.setAlignment(Pos.CENTER);
        box.setTranslateX(1280 / 2.0 - 200);
        box.setTranslateY(720 / 2.0 - 100);
        box.setMinSize(400, 200);
        box.setStyle("-fx-background-color: rgba(0,0,0,0.75); -fx-padding: 20; -fx-background-radius: 20;");
        box.setViewOrder(-100);

        popupBox[0] = box;

        FXGL.getGameScene().getContentRoot().getChildren().add(box);
    }
}