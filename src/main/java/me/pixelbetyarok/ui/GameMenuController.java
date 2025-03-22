package me.pixelbetyarok.ui;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.ui.UIController;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class GameMenuController implements UIController
{
    @FXML
    public Button menubutton;

    // TODO: Fill out FXML IDs, link buttons to their functions and create empty methods for their actions.
    public void initialize()
    {
        menubutton.setOnAction(e -> FXGL.getGameController().gotoGameMenu());
    }
    @Override
    public void init() {
    }
}
