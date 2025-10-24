package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.View.HintMenuView;
import com.tilldawn.View.MainMenuView;

public class HintMenuController {
    private HintMenuView view;

    public void setView(HintMenuView view) {
        this.view = view;
    }

    public void handleBackButton() {
        Main.getMain().getScreen().dispose();
        Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
    }
}
