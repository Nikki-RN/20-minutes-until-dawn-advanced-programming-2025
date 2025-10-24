package com.tilldawn.Model;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;

public class Shield {
    private Rectangle bounds;
    private float shrinkRate = 5f;

    public void update(float delta) {
        bounds.set(bounds.x + shrinkRate * delta / 2,
            bounds.y + shrinkRate * delta / 2,
            bounds.width - shrinkRate * delta,
            bounds.height - shrinkRate * delta);
    }

    public void render(ShapeRenderer renderer) {
        renderer.setColor(1, 0, 0, 0.3f); // red translucent
        renderer.rect(bounds.x, bounds.y, bounds.width, bounds.height);
    }
}
