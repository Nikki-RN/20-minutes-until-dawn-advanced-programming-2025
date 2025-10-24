package com.tilldawn.Control;

import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.SaveData.User;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.View.ForgotPasswordView;
import com.tilldawn.View.LoginMenuView;
import com.tilldawn.Model.SaveData.UserDAO;

public class ForgotPasswordController {
    private ForgotPasswordView view;

    public void setView(ForgotPasswordView view) {
        this.view = view;
    }

    public void handleBackButton() {
        if (view != null) {
            String username = view.getUsername().getText().trim();
            String password = view.getNewPassword().getText().trim();
            String answerToSecurityQuestion = view.getAnswerToSecurityQuestion().getText().trim();
            if (view.getBackButton().isChecked()) {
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
                if (!user.getAnswerToSecurityQuestion().equals(answerToSecurityQuestion)) {
                    view.getErrorLabel().setText("Wrong answer to the security question!");
                    return;
                }
                user.setPassword(password);
                userDataManager.updateUser(user);

                new UserDAO().updateUser(user);


                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new LoginMenuView(new LoginMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
            }
        }
    }

}
