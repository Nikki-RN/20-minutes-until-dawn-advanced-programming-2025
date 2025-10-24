package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.SaveData.Regex;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.View.LoginMenuView;
import com.tilldawn.View.MainMenuView;
import com.tilldawn.View.ProfileMenuView;
import com.tilldawn.Model.SaveData.UserDAO;

public class ProfileMenuController {
    private ProfileMenuView view;

    public void setView(ProfileMenuView view) {
        this.view = view;
    }

    public void changeUsername(String newUsername) {
        if (view != null) {
            if (view.getChangeUsernameButton().isChecked()) {
                if (newUsername.isEmpty()) {
                    view.getErrorLabel().setText("Username field cannot be empty!");
                    return;
                }

                UserDataManager userDataManager = new UserDataManager();

                if (userDataManager.userExists(newUsername)) {
                    view.getErrorLabel().setText("Username is already taken!");
                    return;
                }

                Main.getUser().setUsername(newUsername);
                userDataManager.updateUser(Main.getUser());

                new UserDAO().updateUser(Main.getUser());

                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void changePassword(String newPassword) {
        if (view != null) {
            if (view.getChangePasswordButton().isChecked()) {
                if (newPassword.isEmpty()) {
                    view.getErrorLabel().setText("Password field cannot be empty!");
                    return;
                }

                if (!newPassword.matches(Regex.PASSWORD.getRegex())) {
                    view.getErrorLabel().setText("Password is weak!");
                    return;
                }

                Main.getUser().setPassword(newPassword);
                UserDataManager userDataManager = new UserDataManager();
                userDataManager.updateUser(Main.getUser());

                new UserDAO().updateUser(Main.getUser());

                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void deleteAccount() {
        if (view != null) {
            if (view.getDeleteAccountButton().isChecked()) {
                UserDataManager manager = new UserDataManager();

                new UserDAO().deleteUser(Main.getUser().getUsername());

                boolean deleted = manager.deleteUser(Main.getUser().getUsername());
                if (deleted) {
                    Main.setUser(null);
                    Main.getMain().getScreen().dispose();
                    Main.getMain().setScreen(new LoginMenuView(new LoginMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
                } else {
                    System.out.println("Error: Could not delete user.");
                }
            }
        }
    }


    public void backButton() {
        if (view != null) {
            if (view.getBackbutton().isChecked()) {
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }


}
