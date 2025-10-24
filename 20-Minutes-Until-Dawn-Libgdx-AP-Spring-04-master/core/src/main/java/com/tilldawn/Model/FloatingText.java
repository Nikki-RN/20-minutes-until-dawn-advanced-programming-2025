package com.tilldawn.Model;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class FloatingText {
    private static final float DURATION = 1.0f;
    private static final float SPEED = 40f;

    private String text;
    private Vector2 position;
    private float timeElapsed = 0f;

    private BitmapFont font;

    public FloatingText(String text, Vector2 startPosition) {
        this.text = text;
        this.position = new Vector2(startPosition);
        this.font = new BitmapFont();
        this.font.getData().setScale(1.2f);
    }

    public void update(float delta) {
        timeElapsed += delta;
        position.y += SPEED * delta;
    }

    public void draw(SpriteBatch batch) {
        float alpha = 1f - (timeElapsed / DURATION);
        font.setColor(1f, 0f, 0f, alpha);
        font.draw(batch, text, position.x, position.y);
    }

    public boolean isFinished() {
        return timeElapsed >= DURATION;
    }
}
