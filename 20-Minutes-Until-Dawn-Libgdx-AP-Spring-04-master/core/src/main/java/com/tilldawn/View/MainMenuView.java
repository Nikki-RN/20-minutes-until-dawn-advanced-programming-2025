package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.MainMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

public class MainMenuView implements Screen {
    private Stage stage;
    private final TextButton playButton;
    public Table table;
    private final MainMenuController controller;
    private TextButton settingsButton;
    private TextButton profileButton;
    private TextButton preGameButton;
    private TextButton scoreBoardButton;
    private TextButton talentButton;
    private TextButton logoutButton;
    private TextButton continueButton;

    private Label usernameLabel;
    private Label scoreLabel;
    private Image avatarImage;
    private BitmapFont customFont;


    public MainMenuView(MainMenuController controller, Skin skin) {
        this.controller = controller;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        Label.LabelStyle customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.playButton = new TextButton(LocalizationManager.get(TextKey.PLAY), skin);
        settingsButton = new TextButton(LocalizationManager.get(TextKey.SETTING), skin);
        profileButton = new TextButton(LocalizationManager.get(TextKey.PROFILE), skin);
        preGameButton = new TextButton(LocalizationManager.get(TextKey.PRE_GAME), skin);
        scoreBoardButton = new TextButton(LocalizationManager.get(TextKey.SCOREBOARD), skin);
        talentButton = new TextButton(LocalizationManager.get(TextKey.TALENT), skin);
        logoutButton = new TextButton(LocalizationManager.get(TextKey.LOGOUT), skin);
        this.continueButton = new TextButton(LocalizationManager.get(TextKey.CONTINUE), skin);
        this.usernameLabel = new Label(LocalizationManager.get(TextKey.USERNAME) + ": " + Main.getUser().getUsername(), customLabelStyle);
        this.scoreLabel = new Label(LocalizationManager.get(TextKey.SCORE) + ": " + Main.getUser().getScore(), customLabelStyle);
        if (Main.getUser().isHasUploadedAvatar()) {
            String path = Main.getUser().getUploadedAvatarPath();
            if (path != null && !path.isEmpty()) {
                FileHandle avatarFile = new FileHandle(path);
                if (avatarFile.exists()) {
                    try {
                        Texture uploadedTexture = new Texture(avatarFile);
                        this.avatarImage = new Image(uploadedTexture);
                    } catch (Exception e) {
                        System.err.println("Error loading uploaded avatar. Reverting to default avatar.");
                        this.avatarImage = new Image(GameAssetManager.getGameAssetManager().getAvatarTexture(Main.getUser().getAvatar()));
                    }
                } else {
                    System.err.println("Uploaded avatar file does not exist. Using default avatar.");
                    this.avatarImage = new Image(GameAssetManager.getGameAssetManager().getAvatarTexture(Main.getUser().getAvatar()));
                }
            } else {
                this.avatarImage = new Image(GameAssetManager.getGameAssetManager().getAvatarTexture(Main.getUser().getAvatar()));
            }
        } else {
            this.avatarImage = new Image(GameAssetManager.getGameAssetManager().getAvatarTexture(Main.getUser().getAvatar()));
        }

        this.table = new Table();

        controller.setView(this);
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        // Avatar and user info
        Table userInfoTable = new Table();
        userInfoTable.add(avatarImage).size(100).pad(10);
        userInfoTable.row();
        userInfoTable.add(usernameLabel).pad(5);
        userInfoTable.row();
        userInfoTable.add(scoreLabel).pad(5);

        // Menu buttons table
        Table menuTable = new Table();
        float buttonWidth = 300f; // Smaller width
        float buttonHeight = 60f;

        menuTable.add(settingsButton).width(buttonWidth).height(buttonHeight).pad(10);
        menuTable.row();
        menuTable.add(profileButton).width(buttonWidth).height(buttonHeight).pad(10);
        menuTable.row();
        menuTable.add(preGameButton).width(buttonWidth).height(buttonHeight).pad(10);
        menuTable.row();
        menuTable.add(scoreBoardButton).width(buttonWidth).height(buttonHeight).pad(10);
        menuTable.row();
        menuTable.add(talentButton).width(buttonWidth).height(buttonHeight).pad(10);
        menuTable.row();
        menuTable.add(logoutButton).width(buttonWidth).height(buttonHeight).pad(20);
        menuTable.row();
        menuTable.add(continueButton).width(buttonWidth).height(buttonHeight).pad(20);
        menuTable.row();
        menuTable.add(playButton).width(buttonWidth).height(buttonHeight).pad(20);

        // Combine user info and menu
        Table combined = new Table();
        combined.setFillParent(true);
        combined.top().center();
        combined.add(userInfoTable).pad(20);
        combined.row();
        combined.add(menuTable);

        // Make it scrollable
        ScrollPane scrollPane = new ScrollPane(combined);
        scrollPane.setFillParent(true);

        stage.addActor(scrollPane);

        // Button listeners remain unchanged
        settingsButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleSettings();
            }
        });
        profileButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleProfile();
            }
        });
        preGameButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handlePreGame();
            }
        });
        scoreBoardButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleScoreBoard();
            }
        });
        talentButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleTalent();
            }
        });
        logoutButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleLogout();
            }
        });
        continueButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleContinueGame();
            }
        });
        playButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                controller.handleMainMenuButtons();
            }
        });
    }


    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        Main.getBatch().begin();
        Main.getBatch().end();
        stage.act(Math.min(Gdx.graphics.getDeltaTime(), 1 / 30f));
        stage.draw();
        //controller.handleMainMenuButtons();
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

    public TextButton getPlayButton() {
        return playButton;
    }

    public Stage getStage() {
        return stage;
    }

    public Table getTable() {
        return table;
    }

    public MainMenuController getController() {
        return controller;
    }

    public TextButton getSettingsButton() {
        return settingsButton;
    }

    public TextButton getProfileButton() {
        return profileButton;
    }

    public TextButton getPreGameButton() {
        return preGameButton;
    }

    public TextButton getScoreBoardButton() {
        return scoreBoardButton;
    }

    public TextButton getTalentButton() {
        return talentButton;
    }

    public TextButton getLogoutButton() {
        return logoutButton;
    }
}
