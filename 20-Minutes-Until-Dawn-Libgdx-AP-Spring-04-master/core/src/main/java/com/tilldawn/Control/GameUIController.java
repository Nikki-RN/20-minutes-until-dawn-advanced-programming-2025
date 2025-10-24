package com.tilldawn.Control;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Main;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.Player;
import com.tilldawn.Model.TextKey;

public class GameUIController {
    private Stage stage;
    private Skin skin;
    private Label livesLabel;
    private Label XPLabel;
    private Label timeLabel;
    private Label killsLabel;
    private Label bulletsLabel;
    private Label levelLabel;
    private ProgressBar xpProgressBar;
    private float levelUpDisplayTime = 0;
    private final float LEVEL_UP_DURATION = 2f;
    private int previousLevel = 1;
    private Table table;


    public GameUIController(Skin skin) {
        this.skin = skin;
        this.stage = new Stage(new ScreenViewport());

        table = new Table();
        table.top().left();
        table.setFillParent(true);

        livesLabel = new Label(LocalizationManager.get(TextKey.LIVES) + ": 3", skin);
        XPLabel = new Label(LocalizationManager.get(TextKey.XP) + ": 0", skin);
        timeLabel = new Label(LocalizationManager.get(TextKey.TIME) + ": 00:00", skin);
        killsLabel = new Label(LocalizationManager.get(TextKey.KILLS) + ": 0", skin);
        bulletsLabel = new Label(LocalizationManager.get(TextKey.AMMO) + ": 30", skin);
        levelLabel = new Label(LocalizationManager.get(TextKey.LEVEL) + ": 1", skin);

        xpProgressBar = new ProgressBar(0, 100, 1, false, skin);
        xpProgressBar.setAnimateDuration(0.25f);
        xpProgressBar.setValue(0);
        xpProgressBar.setColor(Color.GREEN);
        xpProgressBar.setWidth(200);

        table.add(livesLabel).left().pad(5);
        table.row();
        table.add(XPLabel).left().pad(5);
        table.row();
        table.add(timeLabel).left().pad(5);
        table.row();
        table.add(killsLabel).left().pad(5);
        table.row();
        table.add(bulletsLabel).left().pad(5);
        table.row();
        table.add(levelLabel).left().pad(5);
        table.row();
        table.add(xpProgressBar).left().pad(5).width(200);

        stage.addActor(table);
    }

    public void render() {
        stage.draw();
    }

    public void update(Player player, String remainingTimeSeconds, WeaponController weaponController) {
        livesLabel.setText(LocalizationManager.get(TextKey.LIVES) + ": " + player.getPlayerHealth());
        XPLabel.setText(LocalizationManager.get(TextKey.XP) + ": " + player.getXp());
        timeLabel.setText(LocalizationManager.get(TextKey.TIME) + ": " + remainingTimeSeconds);
        killsLabel.setText(LocalizationManager.get(TextKey.KILLS) + ": " + player.getKills());
        levelLabel.setText(LocalizationManager.get(TextKey.LEVEL) + ": " + player.getLevel());
        bulletsLabel.setText(LocalizationManager.get(TextKey.AMMO) + ": " + weaponController.getWeapon().getAmmo());

        float xpPercent = (float) player.getXp() / (player.getLevel() * 20) * 100f;
        xpProgressBar.setValue(xpPercent);

        if (player.getLevel() > previousLevel) {
            previousLevel = player.getLevel();
            levelUpDisplayTime = LEVEL_UP_DURATION;
        }

        if (levelUpDisplayTime > 0) {
            levelUpDisplayTime -= Gdx.graphics.getDeltaTime();
        }
    }


    public Stage getStage() {
        return stage;
    }

    public void dispose() {
        stage.dispose();
    }

    public Table getTable() {
        return table;
    }

    public Skin getSkin() {
        return skin;
    }
}
