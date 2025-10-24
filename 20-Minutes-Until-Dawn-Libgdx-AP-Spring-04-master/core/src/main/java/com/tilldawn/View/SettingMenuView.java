package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.SettingMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

import java.util.Locale;

public class SettingMenuView implements Screen {
    private Stage stage;
    private Label setting;
    public Table table;
    private SettingMenuController controller;
    private SelectBox musicChoice;
    private SelectBox keyChoice;
    private SelectBox colorOfGame;
    private Slider volumeSlider;
    private Label volumeLabel;
    private TextButton applyButton;
    private CheckBox reloadToggle;
    private CheckBox sfxToggle;
    private SelectBox<String> languageChoice;
    private BitmapFont customFont;


    public SettingMenuView(SettingMenuController controller, Skin skin) {
        this.controller = controller;
        controller.setView(this);

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        Label.LabelStyle customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.setting = new Label(LocalizationManager.get(TextKey.SETTING), customLabelStyle);
        this.musicChoice = new SelectBox<>(skin);
        this.keyChoice = new SelectBox<>(skin);
        this.colorOfGame = new SelectBox<>(skin);
        this.volumeSlider = new Slider(0, 1, 0.01f, false, skin);
        this.volumeLabel = new Label("", customLabelStyle);
        this.table = new Table(skin);
        this.reloadToggle = new CheckBox(" " + LocalizationManager.get(TextKey.RELOAD), skin);
        this.sfxToggle = new CheckBox(" " + LocalizationManager.get(TextKey.SFX), skin);
        this.applyButton = new TextButton(LocalizationManager.get(TextKey.APPLY), skin);
        this.languageChoice = new SelectBox<>(skin);
        languageChoice.setItems("English", "Nederlands");

        musicChoice.setItems("Track 1", "Track 2");
        keyChoice.setItems("WASD", "Arrow Keys");
        colorOfGame.setItems("Color", "Black & White");
    }


    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        table.setFillParent(true);
        table.center();

        table.addActor(setting);
        setting.setFontScale(2);
        setting.setPosition((float) Gdx.graphics.getWidth() / 2 - setting.getWidth(), 900);

        table.row().pad(10, 0, 10, 0);
        table.add(new Label(LocalizationManager.get(TextKey.MUSIC), table.getSkin())).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(musicChoice).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(new Label(LocalizationManager.get(TextKey.KEY_BINDINGS), table.getSkin())).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(keyChoice).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(new Label(LocalizationManager.get(TextKey.GAME_COLOUR), table.getSkin())).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(colorOfGame).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);

        volumeLabel.setText(LocalizationManager.get(TextKey.VOLUME) + ": " + (int) (volumeSlider.getValue() * 100) + "%");
        table.add(volumeLabel).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);
        table.add(volumeSlider).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(20, 0, 10, 0);


        table.row().pad(10, 0, 10, 0);
        table.add(reloadToggle).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(10, 0, 10, 0);
        table.add(sfxToggle).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(10, 0, 10, 0);
        table.add(new Label("Language / Taal", table.getSkin())).fillX().expandX().pad(0, 800, 0, 800);
        table.row().pad(10, 0, 10, 0);
        table.add(languageChoice).fillX().expandX().pad(0, 800, 0, 800);

        table.row().pad(20, 0, 10, 0);
        table.add(applyButton).fillX().expandX().pad(0, 800, 0, 800);

        volumeSlider.addListener(event -> {
            volumeLabel.setText(LocalizationManager.get(TextKey.VOLUME) + ": " + (int) (volumeSlider.getValue() * 100) + "%");
            return false;
        });

        applyButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.applySetting();
            }
        });

        languageChoice.addListener(event -> {
            String selected = languageChoice.getSelected();
            if (selected.equals("Nederlands")) {
                LocalizationManager.setLocale(new Locale("nl"));
            } else {
                LocalizationManager.setLocale(Locale.ENGLISH);
            }
            return false;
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

    public String getSelectedMusicTrack() {
        return musicChoice.getSelected().toString();
    }

    public String getSelectedKeyBinding() {
        return keyChoice.getSelected().toString();
    }

    public String getSelectedGameColor() {
        return colorOfGame.getSelected().toString();
    }

    public float getSelectedVolume() {
        return volumeSlider.getValue();
    }

    public boolean isReloadEnabled() {
        return reloadToggle.isChecked();
    }

    public boolean isSfxEnabled() {
        return sfxToggle.isChecked();
    }

}
