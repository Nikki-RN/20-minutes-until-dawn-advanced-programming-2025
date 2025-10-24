package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.tilldawn.Control.MainMenuController;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.TextKey;

public class GameOverScreen implements Screen {
    private SpriteBatch batch;
    private BitmapFont font;
    private boolean win;
    private String username;
    private String aliveTime;
    private int kills;
    private float timer = 0f;
    private float delayDuration = 5f;

    public GameOverScreen(String username, String aliveTime, int kills, boolean win) {
        this.win = win;
        this.username = username;
        this.aliveTime = aliveTime;
        this.kills = kills;
        batch = new SpriteBatch();
        font = new BitmapFont(Gdx.files.internal("fonts/new.fnt")); // Your regenerated bitmap font
        font.setColor(Color.WHITE);
    }

    @Override
    public void render(float delta) {
        timer += delta;

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();

        float centerX = Gdx.graphics.getWidth() / 2f;
        float startY = Gdx.graphics.getHeight() / 2f + 120;
        float lineSpacing = 40;

        font.draw(batch, win ? LocalizationManager.get(TextKey.YOU_WON) : LocalizationManager.get(TextKey.GAME_OVER), centerX - 120, startY);
        font.draw(batch, LocalizationManager.get(TextKey.PLAYER_LABEL) + ": " + username, centerX - 120, startY - lineSpacing);
        font.draw(batch, LocalizationManager.get(TextKey.TIME_ALIVE_LABEL) + ": " + aliveTime, centerX - 120, startY - 2 * lineSpacing);
        font.draw(batch, LocalizationManager.get(TextKey.TOTAL_KILLS_LABEL) + ": " + kills, centerX - 120, startY - 3 * lineSpacing);

        float aliveSeconds = parseAliveTimeToSeconds(aliveTime);
        int points = (int) (kills * aliveSeconds);
        font.draw(batch, LocalizationManager.get(TextKey.TOTAL_POINTS_LABEL) + ": " + points, centerX - 120, startY - 4 * lineSpacing);
        if (win) {
            font.draw(batch, LocalizationManager.get(TextKey.YOU_WON), centerX - 100, startY - 5 * lineSpacing);
        } else {
            font.draw(batch, LocalizationManager.get(TextKey.YOU_ARE_DEAD), centerX - 100, startY - 5 * lineSpacing);
        }
        font.draw(batch, LocalizationManager.get(TextKey.RETURNING_TO_MENU), centerX - 160, startY - 6 * lineSpacing);
        batch.end();
        if (timer >= delayDuration) {
            Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
        }
    }

    @Override
    public void show() {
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
        batch.dispose();
        font.dispose();
    }

    private float parseAliveTimeToSeconds(String timeStr) {
        try {
            return Float.parseFloat(timeStr);
        } catch (NumberFormatException e) {
            return 0f;
        }
    }

    public String getUsername() {
        return username;
    }
}
