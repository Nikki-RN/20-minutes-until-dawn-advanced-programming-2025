package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.SaveData.Regex;
import com.tilldawn.Model.SaveData.User;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.View.MainMenuView;
import com.tilldawn.View.SignupMenuView;
import com.tilldawn.Model.SaveData.UserDAO;

public class SignupMenuController {
    private SignupMenuView view;

    public void setView(SignupMenuView view) {
        this.view = view;
    }

    public void handleLoginChecked() {
        if (view != null) {
            String username = view.getUsername().getText().trim();
            String password = view.getPassword().getText().trim();
            String securityAnswer = view.getSecurityQuestion().getText().trim();

            if (view.getMainButton().isChecked()) {
                if (username.isEmpty() || password.isEmpty() || securityAnswer.isEmpty()) {
                    view.getErrorLabel().setText("All fields are required!");
                    return;
                }

                if (!password.matches(Regex.PASSWORD.getRegex())) {
                    view.getErrorLabel().setText("Password is weak!");
                    return;
                }

                UserDataManager userDataManager = new UserDataManager();

                if (userDataManager.userExists(username)) {
                    view.getErrorLabel().setText("Username is already taken!");
                    return;
                }

                String randomAvatar = getRandomAvatar();
                User newUser = new User(username, password, randomAvatar, "weapon1", "time1", securityAnswer);
                userDataManager.addUser(newUser);
                Main.setUser(newUser);
                Main.getUser().setWeapon("weapon1");
                Main.getUser().setTime("time1");

                new UserDAO().registerUser(Main.getUser());

                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void handleGuestClicked() {
        String randomAvatar = getRandomAvatar();
        Main.setUser(new User("guest", "", randomAvatar, "weapon1", "time1", ""));

        new UserDAO().registerUser(Main.getUser());

        Main.getMain().getScreen().dispose();
        Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
    }

    private String getRandomAvatar() {
        String[] avatars = {"hero1", "hero2", "hero3", "hero4", "hero5"};
        int randomIndex = (int) (Math.random() * avatars.length);
        return avatars[randomIndex];
    }

}
