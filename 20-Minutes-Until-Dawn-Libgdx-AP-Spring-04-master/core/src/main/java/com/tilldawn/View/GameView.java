package com.tilldawn.View;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.tilldawn.Control.AbilitySelectListener;
import com.tilldawn.Control.GameController;
import com.tilldawn.Control.GameUIController;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;

public class GameView implements Screen, InputProcessor, AbilitySelectListener {
    private Stage stage;
    private GameController controller;
    private GameUIController uiController;


    public GameView(GameController controller, Skin skin) {
        this.controller = controller;
        this.uiController = new GameUIController(skin);
        controller.setView(this);
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        stage.addActor(uiController.getTable());
        InputMultiplexer multiplexer = new InputMultiplexer();
        multiplexer.addProcessor(stage);
        multiplexer.addProcessor(this);
        Gdx.input.setInputProcessor(multiplexer);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        controller.updateGame(delta);
        uiController.update(
            controller.getPlayerController().getPlayer(),
            controller.getFormattedTimeLeft(),
            controller.getWeaponController()
        );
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

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.R) {
            controller.getWeaponController().startReloading();
            return true;
        }
        if (keycode == Input.Keys.Q) {
            controller.getWorldController().killAllMonsters();
            return true;
        }
        if (keycode == Input.Keys.M) {
            controller.setElapsedTime((float) Main.getUser().getGameDurationInSeconds() / 2);
            controller.getWorldController().goToBossFight();
            return true;
        }
        if (keycode == Input.Keys.T) {
            controller.setElapsedTime(Math.min(controller.getElapsedTime() + 60, Main.getUser().getGameDurationInSeconds()));
            controller.getWorldController().setElapsedTime(Math.min(controller.getElapsedTime() + 60, Main.getUser().getGameDurationInSeconds()));
        }
        if (keycode == Input.Keys.P) {
            Main.getMain().setScreen(new PauseMenuView(
                uiController.getSkin(),
                controller,
                this
            ));
            return true;
        }
        if (keycode == Input.Keys.V) {
            float health = controller.getPlayerController().getPlayer().getPlayerHealth();
            if (health < 100) controller.getPlayerController().getPlayer().setPlayerHealth(health + 100);
            return true;
        }
        if (keycode == Input.Keys.L) {
            controller.getPlayerController().getPlayer().addLevel(1);
            controller.getWorldController().triggerLevelUp(GameAssetManager.getGameAssetManager().getSkin());
            return true;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            controller.getWorldController().setAutoAimEnabled(!controller.getWorldController().isAutoAimEnabled());
            ;
            return true;
        }
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        controller.getWeaponController().handleWeaponShoot(screenX, screenY);
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        controller.getWeaponController().handleWeaponRotation(screenX, screenY);
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        return false;
    }

    public GameUIController getUiController() {
        return uiController;
    }

    @Override
    public void restoreGameInput() {
        Gdx.input.setInputProcessor(
            controller.getWorldController().getInputMultiplexer()
        );
    }

    public Stage getStage() {
        return stage;
    }

    public GameController getController() {
        return controller;
    }
}
