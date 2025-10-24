package com.tilldawn.Model;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class FinalBossMonster implements Enemy {
    private Vector2 position;
    private Vector2 velocity = new Vector2();
    private Animation<TextureRegion> walkAnimation;
    private float animationTime;
    private float speed = 50f;
    private CollisionRect collisionRect;
    private float width = 64;
    private float height = 64;
    private float HP = 400f;
    private boolean isAlive = true;
    private float dashCooldown = 5f;
    private float dashTimer = 0f;
    private float dashSpeed = 800f;
    private Vector2 knockbackDirection = new Vector2();
    private float knockbackTime = 0f;
    private float knockbackDuration = 0.1f;
    private float knockbackForce = 80f;

    public FinalBossMonster(Vector2 spawnPosition, Animation<TextureRegion> walkAnimation) {
        this.position = new Vector2(spawnPosition);
        this.walkAnimation = walkAnimation;
        this.animationTime = 0f;
        this.collisionRect = new CollisionRect(position.x, position.y, width, height);
    }

    public void update(float delta, Vector2 playerPosition) {
        if (!isAlive) return;
        animationTime += delta;
        dashTimer += delta;
        if (dashTimer >= dashCooldown) {
            dashTimer = 0f;
            Vector2 direction = new Vector2(playerPosition).sub(position).nor();
            velocity.set(direction.scl(dashSpeed));
        }
        if (knockbackTime > 0) {
            knockbackTime -= delta;
            velocity.add(new Vector2(knockbackDirection).scl(knockbackForce * delta));
        }
        position.add(velocity.cpy().scl(delta));
        velocity.scl(0.9f);
        collisionRect.move(position.x, position.y);
    }

    public void draw(SpriteBatch batch, float offsetX, float offsetY) {
        if (!isAlive) return;
        TextureRegion frame = walkAnimation.getKeyFrame(animationTime, true);
        batch.draw(frame, position.x + offsetX, position.y + offsetY, width, height);
    }

    public void takeDamage(float damage, Vector2 bulletPosition) {
        if (!isAlive) return;
        HP -= damage;
        if (HP <= 0) {
            HP = 0;
            isAlive = false;
        }
        knockbackDirection.set(position.x - bulletPosition.x, position.y - bulletPosition.y).nor();
        knockbackTime = knockbackDuration;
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


    public boolean isDead() {
        return !isAlive;
    }

    public boolean isAlive() {
        return isAlive;
    }

}
