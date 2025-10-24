package com.tilldawn.Control;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.GameSettings;
import com.tilldawn.Model.Player;

public class PlayerController {
    private Player player;

    public PlayerController(Player player) {
        this.player = player;
    }

    public void update() {
        if (player.isPlayerIdle()) {
            idleAnimation();
        }

        handlePlayerInput();
        player.getPlayerSprite().setPosition(player.getPosX(), player.getPosY());
        player.getPlayerSprite().draw(Main.getBatch());
        player.setPosX(player.getPlayerSprite().getX());
        player.setPosY(player.getPlayerSprite().getY());
        player.getCollisionRect().move(player.getPosX(), player.getPosY());

    }


    public void handlePlayerInput() {
        String binding = GameSettings.getInstance().getKeyBinding();

        int up, down, left, right;

        if (binding.equals("Arrow Keys")) {
            up = Input.Keys.UP;
            down = Input.Keys.DOWN;
            left = Input.Keys.LEFT;
            right = Input.Keys.RIGHT;
        } else {
            up = Input.Keys.W;
            down = Input.Keys.S;
            left = Input.Keys.A;
            right = Input.Keys.D;
        }

        if (Gdx.input.isKeyPressed(up)) {
            player.setPosY(player.getPosY() + player.getSpeed());
        }
        if (Gdx.input.isKeyPressed(down)) {
            player.setPosY(player.getPosY() - player.getSpeed());
        }
        if (Gdx.input.isKeyPressed(right)) {
            player.setPosX(player.getPosX() + player.getSpeed());
        }
        if (Gdx.input.isKeyPressed(left)) {
            player.setPosX(player.getPosX() - player.getSpeed());
            player.getPlayerSprite().flip(true, false);
        }


    }


    public void idleAnimation() {
        Animation<Texture> animation = GameAssetManager.getGameAssetManager().getAvatarAnimation(Main.getUser().getAvatar());

        player.getPlayerSprite().setRegion(animation.getKeyFrame(player.getTime()));

        if (!animation.isAnimationFinished(player.getTime())) {
            player.setTime(player.getTime() + Gdx.graphics.getDeltaTime());
        } else {
            player.setTime(0);
        }

        animation.setPlayMode(Animation.PlayMode.LOOP);
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}
