package com.tilldawn.Model;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class TentacleMonster implements Enemy {
    private Vector2 position;
    private Animation<TextureRegion> walkAnimation;
    private float animationTime;
    private float speed = 50f;
    private CollisionRect collisionRect;
    private float width = 64;
    private float height = 64;
    private float HP = 25f;
    private Vector2 knockbackDirection = new Vector2();
    private float knockbackTime = 0f;
    private float knockbackDuration = 0.1f; // short burst
    private float knockbackForce = 80f;


    public TentacleMonster(Vector2 spawnPosition, Animation<TextureRegion> walkAnimation) {
        this.position = spawnPosition;
        this.walkAnimation = walkAnimation;
        this.animationTime = 0f;
        this.collisionRect = new CollisionRect(position.x, position.y, width, height);
    }


    public void update(float delta, Vector2 playerPosition) {
        animationTime += delta;

        if (knockbackTime > 0) {
            float knockbackStep = knockbackForce * delta;
            position.add(knockbackDirection.x * knockbackStep, knockbackDirection.y * knockbackStep);
            knockbackTime -= delta;
        } else {
            Vector2 direction = new Vector2(playerPosition).sub(position);
            if (!direction.isZero()) {
                direction.nor();
                position.add(direction.scl(speed * delta));
            }
        }
        collisionRect.move(position.x, position.y);
    }


    public void draw(SpriteBatch batch, float offsetX, float offsetY) {
        TextureRegion frame = walkAnimation.getKeyFrame(animationTime, true);
        batch.draw(frame, position.x, position.y);
    }

    public Vector2 getPosition() {
        return position;
    }

    public CollisionRect getCollisionRect() {
        return collisionRect;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public void takeDamage(float damage, Vector2 bulletPosition) {
        HP -= damage;

        knockbackDirection.set(position.x - bulletPosition.x, position.y - bulletPosition.y).nor();
        knockbackTime = knockbackDuration;
    }

    public boolean isDead() {
        return HP <= 0;
    }

}
