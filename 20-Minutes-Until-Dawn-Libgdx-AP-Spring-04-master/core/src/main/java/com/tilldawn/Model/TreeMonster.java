package com.tilldawn.Model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

public class TreeMonster {
    private Vector2 position;
    private Animation<TextureRegion> walkAnimation;
    private float animationTime;
    private float speed = 50f;
    private CollisionRect collisionRect;
    private float width = 64;
    private float height = 64;


    public TreeMonster(Vector2 spawnPosition, Animation<TextureRegion> walkAnimation) {
        this.position = spawnPosition;
        this.walkAnimation = walkAnimation;
        this.animationTime = 0f;
        this.collisionRect = new CollisionRect(position.x, position.y, width, height);
    }

    public void update(float delta, Vector2 playerPosition) {
        animationTime += delta;
        collisionRect.move(position.x, position.y);
    }


    public void draw(SpriteBatch batch, float offsetX, float offsetY) {
        TextureRegion frame = walkAnimation.getKeyFrame(animationTime, true);
        batch.draw(frame, position.x, position.y);
    }

    public CollisionRect getCollisionRect() {
        return collisionRect;
    }
}
