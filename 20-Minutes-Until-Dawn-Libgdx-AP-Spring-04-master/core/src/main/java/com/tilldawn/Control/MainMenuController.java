package com.tilldawn.Control;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.Pregame;
import com.tilldawn.Model.SaveData.GameSaveData;
import com.tilldawn.Model.SaveData.GameSaveManager;
import com.tilldawn.View.*;

public class MainMenuController {
    private MainMenuView view;

    public void setView(MainMenuView view) {
        this.view = view;
    }

    public void handleSettings() {
        if (view != null) {
            if (view.getSettingsButton().isChecked()) {
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new SettingMenuView(new SettingMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }

        }
    }

    public void handleProfile() {
        if (view != null) {
            if (view.getProfileButton().isChecked()) {
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new ProfileMenuView(new ProfileMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void handlePreGame() {
        if (view != null) {
            if (view.getPreGameButton().isChecked()) {
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new PreGameMenuView(new PreGameMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void handleScoreBoard() {
        if (view != null) {
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new ScoreBoardView(new ScoreBoardController(), GameAssetManager.getGameAssetManager().getSkin()));
        }
    }

    public void handleTalent() {
        if (view != null) {
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new HintMenuView(new HintMenuController(), GameAssetManager.getGameAssetManager().getSkin()));

        }
    }

    public void handleLogout() {
        if (view != null) {
            Main.setUser(null);
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new LoginMenuView(new LoginMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
        }
    }


    public void handleMainMenuButtons() {
        if (view != null) {
            if (view.getPlayButton().isChecked()) {
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new GameView(new GameController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void handleContinueGame() {
        GameSaveData data = GameSaveManager.loadGame();
        if (data != null) {
            GameView gameView = new GameView(new GameController(), GameAssetManager.getGameAssetManager().getSkin());
            gameView.getController().getWorldController().applySaveData(data);
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(gameView);
        } else {
            System.out.println("No saved game found.");
        }
    }
}
