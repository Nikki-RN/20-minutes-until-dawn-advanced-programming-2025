package com.tilldawn.Model;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class DeathAnimation {
    private Animation<TextureRegion> animation;
    private float timer = 0f;
    private Vector2 position;

    public DeathAnimation(Animation<TextureRegion> animation, Vector2 position) {
        this.animation = animation;
        this.position = new Vector2(position); // Copy position
    }

    public void update(float delta) {
        timer += delta;
    }

    public boolean isFinished() {
        return animation.isAnimationFinished(timer);
    }

    public void draw(SpriteBatch batch) {
        TextureRegion frame = animation.getKeyFrame(timer);
        batch.draw(frame, position.x, position.y);
    }
}
