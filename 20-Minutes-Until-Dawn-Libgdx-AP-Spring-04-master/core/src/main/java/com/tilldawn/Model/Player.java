package com.tilldawn.Model;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Vector2;
import com.tilldawn.Main;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Player {
    private Texture playerTexture;
    private Sprite playerSprite;
    private float posX = 0;
    private float posY = 0;
    private float playerHealth = 100;
    private int kills = 0;
    private int level = 1;
    private int xp = 0;
    private String ability;
    private Set<String> abilities = new HashSet<>();
    private CollisionRect rect;
    private float time = 0;
    private float speed = 5;
    public float getSpeed() {
        return speed * speedMultiplier;
    }
    private boolean isPlayerIdle = true;
    private boolean isPlayerRunning = false;
    private float hitTimer = 0f;
    private float hitDuration = 1f;
    private boolean isHit = false;
    private float speedMultiplier = 1f;
    private float speedBoostTimer = 0f;

    public Player() {
        this.playerTexture = GameAssetManager.getGameAssetManager().getAvatarAnimation(Main.getUser().getAvatar()).getKeyFrame(0f);
        this.playerSprite = new Sprite(playerTexture);
        playerSprite.setPosition((float) Gdx.graphics.getWidth() / 2, (float) Gdx.graphics.getHeight() / 2);
        playerSprite.setSize(playerTexture.getWidth() * 3, playerTexture.getHeight() * 3);
        rect = new CollisionRect((float) Gdx.graphics.getWidth() / 2, (float) Gdx.graphics.getHeight(), playerTexture.getWidth() * 3, playerTexture.getHeight() * 3);
    }

    public boolean addXP(int xp) {
        this.xp += xp;
        if(this.xp >= level * 20) {
            level++;
            this.xp = 0;
            return true;
        }
        return false;
    }

    public void takeDamage(int damage) {
        playerHealth -= damage;
        isHit = true;
    }

    public void update(float delta) {
        if (isHit) {
            hitTimer += delta;
            if (hitTimer > hitDuration) {
                isHit = false;
                hitTimer = 0f;
            }
        }
        if (speedBoostTimer > 0) {
            speedBoostTimer -= delta;
            if (speedBoostTimer <= 0) {
                speedMultiplier = 1f;
            }
        }
    }

    public void activateSpeedBoost() {
        speedMultiplier = 2f;
        speedBoostTimer = 10f;
    }


    public Texture getPlayerTexture() {
        return playerTexture;
    }

    public void setPlayerTexture(Texture playerTexture) {
        this.playerTexture = playerTexture;
    }

    public Sprite getPlayerSprite() {
        return playerSprite;
    }

    public void setPlayerSprite(Sprite playerSprite) {
        this.playerSprite = playerSprite;
    }

    public float getPosX() {
        return posX;
    }

    public void setPosX(float posX) {
        this.posX = posX;
    }

    public float getPosY() {
        return posY;
    }

    public void setPosY(float posY) {
        this.posY = posY;
    }

    public float getPlayerHealth() {
        return playerHealth;
    }

    public void setPlayerHealth(float playerHealth) {
        this.playerHealth = playerHealth;
    }

    public CollisionRect getCollisionRect() {
        return rect;
    }


    public void setRect(CollisionRect rect) {
        this.rect = rect;
    }


    public boolean isPlayerIdle() {
        return isPlayerIdle;
    }

    public float getTime() {
        return time;
    }

    public void setTime(float time) {
        this.time = time;
    }


    public int getKills() {
        return kills;
    }

    public int getLevel() {
        return level;
    }

    public float getHitTimer() {
        return hitTimer;
    }

    public float getHitDuration() {
        return hitDuration;
    }

    public boolean isHit() {
        return isHit;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public void addLevel(int level) {
        this.level += level;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    public void setHitTimer(float hitTimer) {
        this.hitTimer = hitTimer;
    }

    public void setHitDuration(float hitDuration) {
        this.hitDuration = hitDuration;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public String getAbility() {
        return ability;
    }

    public void setAbility(String ability) {
        this.ability = ability;
    }

    public void increaseHealth(int amount) {
        this.playerHealth += amount;
    }

    public Set<String> getAbilities() {
        return abilities;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public float getSpeedMultiplier() {
        return speedMultiplier;
    }

    public float getSpeedBoostTimer() {
        return speedBoostTimer;
    }

    public void setSpeedMultiplier(float speedMultiplier) {
        this.speedMultiplier = speedMultiplier;
    }

    public void setSpeedBoostTimer(float speedBoostTimer) {
        this.speedBoostTimer = speedBoostTimer;
    }
}
