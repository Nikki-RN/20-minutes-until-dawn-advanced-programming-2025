package com.tilldawn.Model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector2;

public class Bullet {
    private Texture texture = new Texture(GameAssetManager.getGameAssetManager().getBullet());
    private Sprite sprite = new Sprite(texture);
    private int damage = 5;
    private Vector2 direction;
    private float speed = 400f;


    public Bullet(float originX, float originY, float targetX, float targetY) {
        sprite.setSize(20, 20);
        sprite.setPosition(originX, originY);

        direction = new Vector2(targetX - originX, targetY - originY).nor();
    }

    public Texture getTexture() {
        return texture;
    }

    public Sprite getSprite() {
        return sprite;
    }

    public int getDamage() {
        return damage;
    }

    public float getX() {
        return sprite.getX();
    }

    public float getY() {
        return sprite.getY();
    }

    public void update() {
        float delta = Gdx.graphics.getDeltaTime();
        sprite.translate(direction.x * speed * delta, direction.y * speed * delta);
    }


}
