package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.PreGameMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

public class PreGameMenuView implements Screen {

    private Stage stage;
    private final Label gameTitle;
    private final TextButton playButton;
    private final SelectBox selectHero;
    private final SelectBox selectWeapon;
    private final SelectBox selectTime;
    public Table table;
    private PreGameMenuController controller;

    public PreGameMenuView(PreGameMenuController controller, Skin skin) {
        this.gameTitle = new Label(LocalizationManager.get(TextKey.PREGAME_MENU), skin);
        this.selectHero = new SelectBox<>(skin);
        this.selectWeapon = new SelectBox<>(skin);
        this.selectTime = new SelectBox<>(skin);
        this.playButton = new TextButton(LocalizationManager.get(TextKey.PLAY), skin);
        this.table = new Table();
        this.controller = controller;
        controller.setView(this);
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        Array<String> hero = new Array<>();

        hero.add("hero1");
        hero.add("hero2");
        hero.add("hero3");
        hero.add("hero4");
        hero.add("hero5");

        Array<String> weapon = new Array<>();

        weapon.add("weapon1");
        weapon.add("weapon2");
        weapon.add("weapon3");

        Array<String> time = new Array<>();
        time.add("time1");
        time.add("time2");
        time.add("time3");
        time.add("time4");

        selectHero.setItems(hero);
        selectWeapon.setItems(weapon);
        selectTime.setItems(time);


        table.setFillParent(true);
        table.center();
        table.row().pad(10, 0, 10, 0);
        table.add(gameTitle);
        table.row().pad(10, 0, 10, 0);
        table.add(selectHero);
        table.row().pad(10, 0, 10, 0);
        table.add(selectWeapon);
        table.row().pad(10, 0, 10, 0);
        table.add(selectTime);
        table.row().pad(10, 0, 10, 0);
        table.add(playButton);

        stage.addActor(table);
        playButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handlePreGameMenuButtons();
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
        //controller.handlePreGameMenuButtons();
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

    public String getSelectHero() {
        return selectHero.getSelected().toString();
    }

    public String getSelectTime() {
        return selectTime.getSelected().toString();
    }

    public String getSelectWeapon() {
        return selectWeapon.getSelected().toString();
    }

}
