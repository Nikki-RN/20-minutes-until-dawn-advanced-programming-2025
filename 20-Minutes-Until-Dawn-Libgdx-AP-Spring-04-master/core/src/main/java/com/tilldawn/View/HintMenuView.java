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
import com.tilldawn.Control.HintMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

public class HintMenuView implements Screen {
    private final HintMenuController controller;
    private Stage stage;
    private Table table;
    private Label titleLabel;
    private Skin skin;
    private BitmapFont customFont;
    private Label.LabelStyle customLabelStyle;

    public HintMenuView(HintMenuController controller, Skin skin) {
        this.controller = controller;
        this.controller.setView(this);
        this.skin = skin;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.stage = new Stage(new ScreenViewport());
        this.table = new Table();
        this.titleLabel = new Label(LocalizationManager.get(TextKey.HINT_MENU), customLabelStyle);

        Gdx.input.setInputProcessor(stage);

        table.setFillParent(true);
        table.top().padTop(50);
        titleLabel.setFontScale(2);
        table.add(titleLabel).center();
        table.row().padTop(30);

        addHintButton("Heroes Info",
            LocalizationManager.get(TextKey.HEROES_INFO));
        addHintButton("Control Keys", LocalizationManager.get(TextKey.CONTROL_KEYS));
        addHintButton("Cheat Codes", LocalizationManager.get(TextKey.CHEAT_CODES_DESC));
        addHintButton("Ability Effects",
            LocalizationManager.get(TextKey.ABILITY_EFFECTS));
        TextButton backButton = new TextButton("Back", skin);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handleBackButton();
            }
        });

        table.row().padTop(40);
        table.add(backButton).center().pad(10);
        stage.addActor(table);
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        stage.act(Math.min(delta, 1 / 30f));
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

    private void addHintButton(String title, final String message) {
        TextButton button = new TextButton(title, skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                showDialog(title, message);
            }
        });
        table.row().pad(10);
        table.add(button).fillX().expandX().padLeft(200).padRight(200);
    }

    private void showDialog(String title, String message) {
        Dialog dialog = new Dialog(title, skin);
        dialog.text(message);
        dialog.button("OK", true);
        dialog.show(stage);
    }
}
