package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.SaveData.User;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.View.*;

public class LoginMenuController {
    private LoginMenuView view;

    public void setView(LoginMenuView view) {
        this.view = view;
    }

    public void handleLoginButtons() {
        if (view != null) {
            String username = view.getUsername().getText().trim();
            String password = view.getPassword().getText().trim();
            if (view.getLoginButton().isChecked()) {
                if (username.isEmpty() || password.isEmpty()) {
                    view.getErrorLabel().setText("All fields are required!");
                    return;
                }
                UserDataManager userDataManager = new UserDataManager();
                User user = userDataManager.getUserByUsername(username);
                if (user == null) {
                    view.getErrorLabel().setText("Username does not exist!");
                    return;
                }
                if (!user.getPassword().equals(password)) {
                    view.getErrorLabel().setText("Wrong password!");
                    return;
                }
                Main.setUser(user);
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

    public void handleSignUpButtons() {
        if (view != null) {
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new SignupMenuView(new SignupMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
        }
    }

    public void handleForgotPasswordButtons() {
        if (view != null) {
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new ForgotPasswordView(new ForgotPasswordController(), GameAssetManager.getGameAssetManager().getSkin()));
        }
    }
}
