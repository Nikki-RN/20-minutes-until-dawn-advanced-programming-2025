package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.GameSettings;
import com.tilldawn.View.MainMenuView;
import com.tilldawn.View.SettingMenuView;

public class SettingMenuController {
    private SettingMenuView view;


    public void setView(SettingMenuView view) {
        this.view = view;
    }

    public void applySetting() {
        if (view != null) {
            GameSettings settings = GameSettings.getInstance();

            settings.setMusicTrack(view.getSelectedMusicTrack());
            settings.setVolume(view.getSelectedVolume());
            settings.setKeyBinding(view.getSelectedKeyBinding());
            settings.setGrayScaleEnabled(view.getSelectedGameColor().equals("Black & White"));
            settings.setReloadEnabled(view.isReloadEnabled());
            settings.setSfxEnabled(view.isSfxEnabled());

            Main main = Main.getMain();
            main.setMusic(settings.getMusicTrack());
            main.updateVolume();
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
        }
    }

}
