package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Consumer;

public class LevelUpView implements Screen {
    private Stage stage;
    private Table table;
    private final Consumer<String> onAbilitySelected;
    private Skin skin;

    public LevelUpView(Skin skin, Consumer<String> onAbilitySelected) {
        this.skin = skin;
        this.onAbilitySelected = onAbilitySelected;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        table = new Table();
        table.setFillParent(true);
        table.center();

        Label label = new Label(LocalizationManager.get(TextKey.CHOOSE_ABILITY), skin);
        label.setFontScale(2f);
        table.add(label).padBottom(40).row();

        ArrayList<String> abilities = new ArrayList<>(Arrays.asList(
            LocalizationManager.get(TextKey.VITALITY), LocalizationManager.get(TextKey.DAMAGER), LocalizationManager.get(TextKey.PROCREASE), LocalizationManager.get(TextKey.AMOCREASE), LocalizationManager.get(TextKey.SPEEDY)
        ));

        Collections.shuffle(abilities);
        for (int i = 0; i < 3; i++) {
            addAbilityButton(abilities.get(i));
        }

        stage.addActor(table);
    }

    private void addAbilityButton(String ability) {
        TextButton button = new TextButton(ability, skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onAbilitySelected.accept(ability);  // Call back with selected ability
            }
        });
        table.add(button).pad(10).row();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.1f, 1);
        stage.act(delta);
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
        stage.dispose();
    }
}
