package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.ProfileMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.Model.TextKey;
import com.tilldawn.Model.SaveData.UserDAO;

import java.io.File;

public class ProfileMenuView implements Screen {
    private Stage stage;
    public Table table;
    private Label profile;
    private ProfileMenuController controller;
    private Label usernameLabel;
    private Label passwordLabel;
    private TextField usernameField;
    private TextField passwordField;
    private TextButton changeUsernameButton, changePasswordButton, deleteAccountButton, chooseAvatarButton, backbutton;
    private final Label errorLabel;
    private FileHandle selectedFile;
    private Dialog avatarDialog;
    private BitmapFont customFont;
    private Texture avatarTexture;
    private Image avatarImage;


    public ProfileMenuView(ProfileMenuController controller, Skin skin) {
        this.controller = controller;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        Label.LabelStyle customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.table = new Table(skin);
        this.profile = new Label(LocalizationManager.get(TextKey.PROFILE), customLabelStyle);
        this.usernameField = new TextField("", skin);
        this.passwordField = new TextField("", skin);
        this.usernameLabel = new Label(LocalizationManager.get(TextKey.USERNAME), customLabelStyle);
        this.passwordLabel = new Label(LocalizationManager.get(TextKey.PASSWORD), customLabelStyle);
        this.changeUsernameButton = new TextButton(LocalizationManager.get(TextKey.CHANGE_USERNAME), skin);
        this.changePasswordButton = new TextButton(LocalizationManager.get(TextKey.CHANGE_PASSWORD), skin);
        this.deleteAccountButton = new TextButton(LocalizationManager.get(TextKey.DELETE_ACCOUNT), skin);
        this.chooseAvatarButton = new TextButton(LocalizationManager.get(TextKey.CHOOSE_AVATAR), skin);
        this.backbutton = new TextButton(LocalizationManager.get(TextKey.BACK), skin);
        this.errorLabel = new Label("", customLabelStyle);
        controller.setView(this);
        Main.setProfileMenuView(this);
    }


    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        table.setFillParent(true);
        table.center();

        table.row().pad(20);
        table.add(profile).center().colspan(1);
        profile.setFontScale(2);

        int index;
        switch (Main.getUser().getAvatar()) {
            case "hero1":
                index = 1;
                break;
            case "hero2":
                index = 2;
                break;
            case "hero3":
                index = 3;
                break;
            case "hero4":
                index = 4;
                break;
            case "hero5":
                index = 5;
                break;
            default:
                index = 1;
                break;
        }
        Texture defaultAvatar = new Texture(Gdx.files.internal(index + "/Portrait.png")); // fallback
        avatarTexture = defaultAvatar;
        avatarImage = new Image(avatarTexture);
        avatarImage.setScaling(Scaling.fit);
        avatarImage.setSize(128, 128); // optional scaling

        table.row().pad(10);
        table.add(avatarImage).width(128).height(128).center();

        table.row().pad(10, 0, 10, 0);
        table.add(usernameLabel).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(10, 0, 10, 0);
        table.add(usernameField).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(10, 0, 10, 0);
        table.add(passwordLabel).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(10, 0, 10, 0);
        table.add(passwordField).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(10, 0, 10, 0);
        table.add(changeUsernameButton).width(300).height(50).pad(5, 800, 5, 800);
        ;

        table.row().pad(10, 0, 10, 0);
        table.add(changePasswordButton).width(300).height(50).pad(5, 800, 5, 800);
        ;

        table.row().pad(10, 0, 10, 0);
        table.add(chooseAvatarButton).width(300).height(50);

        table.row().pad(10, 0, 10, 0);
        table.add(deleteAccountButton).width(300).height(50);

        table.row().pad(10, 0, 10, 0);
        table.add(backbutton).width(300).height(50);

        table.row().padTop(10);
        table.add(errorLabel).colspan(1).center();

        changeUsernameButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.changeUsername(usernameField.getText());
            }
        });

        changePasswordButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.changePassword(passwordField.getText());
            }
        });
        chooseAvatarButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                showAvatarSelectionDialog();
            }
        });

        deleteAccountButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.deleteAccount();
            }
        });

        backbutton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.backButton();
            }
        });

        usernameField.setWidth(500);
        passwordField.setWidth(500);
        passwordField.setPasswordCharacter('*');
        passwordField.setPasswordMode(true);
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
        if (stage != null) stage.dispose();
    }


    public Stage getStage() {
        return stage;
    }

    public Table getTable() {
        return table;
    }

    public ProfileMenuController getController() {
        return controller;
    }

    public TextButton getChangeUsernameButton() {
        return changeUsernameButton;
    }

    public TextButton getChangePasswordButton() {
        return changePasswordButton;
    }

    public TextButton getDeleteAccountButton() {
        return deleteAccountButton;
    }


    public TextButton getBackbutton() {
        return backbutton;
    }

    public Label getErrorLabel() {
        return errorLabel;
    }

    private void showAvatarSelectionDialog() {
        Skin skin = GameAssetManager.getGameAssetManager().getSkin();
        avatarDialog = new Dialog("Select Avatar", skin);
        Table avatarTable = new Table();

        // Populate avatarTable with images
        for (int i = 1; i <= 5; i++) {
            final int index = i;
            final String avatarPath = index + "/Portrait.png";
            FileHandle avatarFile = Gdx.files.internal(avatarPath);
            if (avatarFile.exists()) {
                Texture texture = new Texture(avatarFile);
                Image avatarImage = new Image(texture);

                avatarImage.setSize(64, 64); // Resize avatars
                avatarImage.setScaling(Scaling.fit); // Optional: preserve aspect ratio

                avatarImage.addListener(new ClickListener() {
                    @Override
                    public void clicked(InputEvent event, float x, float y) {
                        Main.getUser().setAvatar("hero" + index); // Save avatar
                        UserDataManager userDataManager = new UserDataManager();
                        userDataManager.updateUser(Main.getUser());

                        new UserDAO().updateUser(Main.getUser());

                        avatarDialog.hide();
                    }
                });

                avatarTable.add(avatarImage).pad(10);
                if (i % 3 == 0) avatarTable.row();
            }
        }

        ScrollPane scrollPane = new ScrollPane(avatarTable, skin);
        scrollPane.setFadeScrollBars(false);
        avatarDialog.getContentTable().add(scrollPane).width(300).height(200);

        avatarDialog.button("Close", false);
        avatarDialog.show(stage);
    }

    public void onFileDropped(File file) {
        if (!file.getName().toLowerCase().matches(".*\\.(png|jpg|jpeg)")) {
            System.out.println("Unsupported file format: " + file.getName());
            return;
        }

        Pixmap pixmap;
        try {
            pixmap = new Pixmap(Gdx.files.absolute(file.getAbsolutePath()));
        } catch (Exception e) {
            System.out.println("Failed to load image: " + e.getMessage());
            return;
        }

        if (avatarTexture != null) {
            avatarTexture.dispose();
        }

        avatarTexture = new Texture(pixmap);
        pixmap.dispose();

        avatarImage.setDrawable(new TextureRegionDrawable(new TextureRegion(avatarTexture)));

        Main.getUser().setUploadedAvatarPath(file.getAbsolutePath());
        Main.getUser().setHasUploadedAvatar(true);

        new UserDAO().updateUser(Main.getUser());
        UserDataManager manager = new UserDataManager();
        manager.updateUser(Main.getUser());
        System.out.println("Avatar updated from file: " + file.getName());
    }

}
