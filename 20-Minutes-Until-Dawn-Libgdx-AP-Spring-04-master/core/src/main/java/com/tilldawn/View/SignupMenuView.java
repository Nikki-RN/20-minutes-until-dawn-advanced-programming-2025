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
import com.tilldawn.Control.SignupMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.TextKey;
import com.tilldawn.Model.LocalizationManager;

public class SignupMenuView implements Screen {
    private final SignupMenuController signupMenuController;
    private TextField username;
    private TextField password;
    private TextField securityQuestion;
    private TextButton mainButton;
    private TextButton guestButton;
    private Label signup;
    private Label usernameLabel;
    private Label passwordLabel;
    private Label securityQuestionLabel;
    private final Label errorLabel;
    public Table table;
    private Stage stage;
    private BitmapFont customFont;


    public SignupMenuView(SignupMenuController signupMenuController, Skin skin) {
        this.signupMenuController = signupMenuController;


        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        Label.LabelStyle customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.username = new TextField("", skin);
        this.password = new TextField("", skin);
        this.securityQuestion = new TextField("", skin);
        this.mainButton = new TextButton(LocalizationManager.get(TextKey.TITLE_MAIN), skin);
        this.guestButton = new TextButton(LocalizationManager.get(TextKey.GUEST), skin);
        this.signup = new Label(LocalizationManager.get(TextKey.SIGNUP), customLabelStyle);
        this.usernameLabel = new Label(LocalizationManager.get(TextKey.USERNAME), customLabelStyle);
        this.passwordLabel = new Label(LocalizationManager.get(TextKey.PASSWORD), customLabelStyle);
        this.securityQuestionLabel = new Label(LocalizationManager.get(TextKey.SECURITY_QUESTION), customLabelStyle);
        this.errorLabel = new Label("", customLabelStyle);
        this.table = new Table();

        signupMenuController.setView(this);
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        table.setFillParent(true);
        table.center();

        table.addActor(signup);
        signup.setFontScale(2);
        signup.setPosition((float) Gdx.graphics.getWidth() / 2 - signup.getWidth(), 900);


        table.row().pad(10, 0, 10, 0);
        table.add(usernameLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(username).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(passwordLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(password).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(securityQuestionLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(securityQuestion).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);

        table.add(errorLabel);
        table.row().pad(20, 0, 10, 0);
        table.add(mainButton).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(guestButton).fillX().expandX().pad(0, 800, 0, 800);


        username.setWidth(500);
        password.setWidth(500);
        password.setPasswordCharacter('*');
        password.setPasswordMode(true);
        stage.addActor(table);
        mainButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                signupMenuController.handleLoginChecked();
            }
        });

        guestButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                signupMenuController.handleGuestClicked();
            }
        });
    }

    public TextButton getMainButton() {
        return mainButton;
    }

    public TextButton getGuestButton() {
        return guestButton;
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

    public TextField getUsername() {
        return username;
    }

    public TextField getPassword() {
        return password;
    }

    public TextField getSecurityQuestion() {
        return securityQuestion;
    }

    public Label getErrorLabel() {
        return errorLabel;
    }
}
