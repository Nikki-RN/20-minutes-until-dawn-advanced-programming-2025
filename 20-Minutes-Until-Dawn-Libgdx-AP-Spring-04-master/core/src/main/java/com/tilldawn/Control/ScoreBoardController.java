package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.SaveData.User;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.View.MainMenuView;
import com.tilldawn.View.ScoreBoardView;

import java.util.*;

public class ScoreBoardController {
    private ScoreBoardView view;
    private List<User> userList;

    public ScoreBoardController() {
        UserDataManager userDataManager = new UserDataManager();
        this.userList = new ArrayList<>(userDataManager.getUsers());
    }

    public void setView(ScoreBoardView view) {
        this.view = view;
    }

    public void handleBackButton() {
        Main.getMain().getScreen().dispose();
        Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
    }

    public List<User> getTopUsers() {
        return userList.subList(0, Math.min(userList.size(), 10));
    }

    public String getCurrentUsername() {
        return Main.getMain().getUser().getUsername();
    }

    public void sortByUsername() {
        userList.sort(Comparator.comparing(User::getUsername));
        view.populateUserList();
    }

    public void sortByScore() {
        userList.sort((u1, u2) -> Integer.compare(u2.getScore(), u1.getScore()));
        view.populateUserList();
    }

    public void sortByKills() {
        userList.sort((u1, u2) -> Integer.compare(u2.getKillCount(), u1.getKillCount()));
        view.populateUserList();
    }

    public void sortBySurvivalTime() {
        userList.sort((u1, u2) -> Float.compare(u2.getMostSurvivalTime(), u1.getMostSurvivalTime()));
        view.populateUserList();
    }
}
