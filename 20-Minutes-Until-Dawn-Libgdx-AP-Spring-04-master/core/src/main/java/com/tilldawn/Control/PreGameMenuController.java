package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.Pregame;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.View.GameView;
import com.tilldawn.View.PreGameMenuView;
import com.tilldawn.Model.SaveData.UserDAO;

public class PreGameMenuController {
    private PreGameMenuView view;
    private Pregame pregame;


    public void setView(PreGameMenuView view) {
        this.view = view;
        this.pregame = new Pregame();
    }

    public void handlePreGameMenuButtons() {
        if (view != null) {
            if (view.getPlayButton().isChecked()) {
                Main.getUser().setAvatar(view.getSelectHero());
                Main.getUser().setWeapon(view.getSelectWeapon());
                Main.getUser().setTime(view.getSelectTime());
                UserDataManager userDataManager = new UserDataManager();
                userDataManager.updateUser(Main.getUser());

                new UserDAO().updateUser(Main.getUser());

                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new GameView(new GameController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

}
