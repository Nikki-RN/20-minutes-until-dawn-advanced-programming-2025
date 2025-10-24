package com.tilldawn.View;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.ForgotPasswordController;
import com.tilldawn.Main;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;


public class ForgotPasswordView implements Screen {
    private final ForgotPasswordController controller;
    private Stage stage;
    public Table table;
    private Label forgotPassword;
    private TextField username;
    private TextField newPassword;
    private TextField answerToSecurityQuestion;
    private Label usernameLabel;
    private Label newPasswordLabel;
    private Label answerToSecurityQuestionLabel;
    private final Label errorLabel;
    private TextButton backButton;
    private BitmapFont customFont;


    public ForgotPasswordView(ForgotPasswordController controller, Skin skin) {
        this.controller = controller;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        Label.LabelStyle customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.table = new Table();
        this.forgotPassword = new Label(LocalizationManager.get(TextKey.FORGOT_PASSWORD), customLabelStyle);
        this.usernameLabel = new Label(LocalizationManager.get(TextKey.USERNAME) + ":", customLabelStyle);
        this.username = new TextField("", skin);
        this.newPasswordLabel = new Label(LocalizationManager.get(TextKey.NEW_PASSWORD) + ":", customLabelStyle);
        this.newPassword = new TextField("", skin);
        this.answerToSecurityQuestionLabel = new Label(LocalizationManager.get(TextKey.ANSWER_TO_SECURITY_QUESTION), customLabelStyle);
        this.answerToSecurityQuestion = new TextField("", skin);
        this.errorLabel = new Label("", customLabelStyle);
        this.backButton = new TextButton(LocalizationManager.get(TextKey.BACK), skin);
        controller.setView(this);

    }


    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);


        table.setFillParent(true);
        table.center();
        table.addActor(forgotPassword);
        forgotPassword.setFontScale(2);
        forgotPassword.setPosition((float) Gdx.graphics.getWidth() / 2 - forgotPassword.getWidth(), 900);

        table.row().pad(10, 0, 10, 0);
        table.add(usernameLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(username).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(answerToSecurityQuestionLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(answerToSecurityQuestion).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(newPasswordLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(newPassword).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(errorLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(backButton).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);

        username.setWidth(500);
        newPassword.setWidth(500);
        newPassword.setPasswordCharacter('*');
        newPassword.setPasswordMode(true);

        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handleBackButton();
            }
        });

        stage.addActor(table);

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        Main.getBatch().begin();
        Main.getBatch().end();
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1 / 30f));
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }

    public ForgotPasswordController getController() {
        return controller;
    }

    public Stage getStage() {
        return stage;
    }

    public Table getTable() {
        return table;
    }


    public TextField getUsername() {
        return username;
    }

    public TextField getNewPassword() {
        return newPassword;
    }

    public TextField getAnswerToSecurityQuestion() {
        return answerToSecurityQuestion;
    }


    public Label getErrorLabel() {
        return errorLabel;
    }

    public TextButton getBackButton() {
        return backButton;
    }
}
