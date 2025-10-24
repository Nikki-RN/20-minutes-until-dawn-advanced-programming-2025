package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.LoginMenuController;
import com.tilldawn.Control.SignupMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

public class LoginMenuView implements Screen {
    private final LoginMenuController controller;
    private TextField username;
    private TextField password;
    private TextButton loginButton;
    private TextButton forgotPasswordButton;
    private TextButton signupButton;
    private Label login;
    private Label usernameLabel;
    private Label passwordLabel;
    private final Label errorLabel;
    public Table table;
    private Stage stage;
    private BitmapFont customFont;


    public LoginMenuView(LoginMenuController controller, Skin skin) {
        this.controller = controller;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        Label.LabelStyle customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.table = new Table();
        this.username = new TextField("", skin);
        this.password = new TextField("", skin);
        this.loginButton = new TextButton(LocalizationManager.get(TextKey.LOGIN), skin);
        this.forgotPasswordButton = new TextButton(LocalizationManager.get(TextKey.FORGOT_PASSWORD) + "?", skin);
        this.signupButton = new TextButton(LocalizationManager.get(TextKey.SIGNUP), skin);
        this.login = new Label(LocalizationManager.get(TextKey.LOGIN), customLabelStyle);
        this.usernameLabel = new Label(LocalizationManager.get(TextKey.USERNAME), customLabelStyle);
        this.passwordLabel = new Label(LocalizationManager.get(TextKey.PASSWORD), customLabelStyle);
        this.errorLabel = new Label("", customLabelStyle);
        controller.setView(this);
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);


        table.setFillParent(true);
        table.center();

        table.addActor(login);
        login.setFontScale(2);
        login.setPosition((float) Gdx.graphics.getWidth() / 2 - login.getWidth(), 900);

        table.row().pad(10, 0, 10, 0);
        table.add(usernameLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(username).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(passwordLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(password).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(errorLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(loginButton).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(forgotPasswordButton).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(signupButton).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);


        username.setWidth(500);
        password.setWidth(500);
        password.setPasswordCharacter('*');
        password.setPasswordMode(true);

        loginButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handleLoginButtons();
            }
        });
        signupButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handleSignUpButtons();
            }
        });
        forgotPasswordButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handleForgotPasswordButtons();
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

    public TextButton getLoginButton() {
        return loginButton;
    }

    public TextButton getForgotPasswordButton() {
        return forgotPasswordButton;
    }

    public Label getErrorLabel() {
        return errorLabel;
    }

    public TextField getUsername() {
        return username;
    }

    public TextField getPassword() {
        return password;
    }
}
