package com.tilldawn.Model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Drop {
    private Sprite sprite;
    private Vector2 position;
    private Rectangle bounds;

    public Drop(Texture texture, Vector2 position) {
        this.sprite = new Sprite(texture);
        this.position = position.cpy();
        this.sprite.setPosition(position.x, position.y);
        this.bounds = new Rectangle(position.x, position.y, sprite.getWidth(), sprite.getHeight());
    }

    public void draw(SpriteBatch batch) {
        sprite.draw(batch);
    }

    public Rectangle getBounds() {
        return bounds;
    }
}
