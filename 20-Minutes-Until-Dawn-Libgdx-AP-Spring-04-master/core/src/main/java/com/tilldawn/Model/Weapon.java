package com.tilldawn.Model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Weapon {
    private final Texture smgTexture = new Texture(GameAssetManager.getGameAssetManager().getSmg());
    private Sprite smgSprite = new Sprite(smgTexture);
    private int maxAmmo;
    private int ammo;
    private int projectile;
    private String weaponId;
    private float reloadTime;
    private int damage;
    private float damageMultiplier = 1.0f;
    private float damageBoostTimer = 0f;


    public Weapon(String weaponId) {
        this.weaponId = weaponId;
        String texturePath;
        switch (weaponId) {
            case "weapon1":
                texturePath = "smg/weapon_1.png";
                maxAmmo = 6;
                ammo = 6;
                projectile = 1;
                reloadTime = 1f;
                damage = 20;
                break;
            case "weapon2":
                texturePath = "smg/weapon_2.png";
                maxAmmo = 2;
                ammo = 2;
                projectile = 4;
                reloadTime = 1f;
                damage = 10;
                break;
            case "weapon3":
                texturePath = "smg/weapon_3.png";
                maxAmmo = 24;
                ammo = 24;
                projectile = 1;
                reloadTime = 2f;
                damage = 8;
                break;
            default:
                texturePath = "smg/weapon_1.png";
                maxAmmo = 6;
                ammo = 6;
                projectile = 1;
                reloadTime = 1f;
                damage = 20;
                break;
        }

        Texture texture = new Texture(texturePath);
        smgSprite = new Sprite(texture);
        smgSprite.setSize(50, 50);
        smgSprite.setPosition(Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f);
    }

    public void update(float delta) {
        if (damageBoostTimer > 0) {
            damageBoostTimer -= delta;
            if (damageBoostTimer <= 0) {
                damageMultiplier = 1.0f; // reset boost
                damageBoostTimer = 0f;
            }
        }
    }

    public Sprite getSmgSprite() {
        return smgSprite;
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo){
        this.ammo = ammo;
    }

    public int getMaxAmmo() {
        return maxAmmo;
    }

    public void setMaxAmmo(int maxAmmo) {
        this.maxAmmo = maxAmmo;
    }

    public int getProjectile() {
        return projectile;
    }

    public void setProjectile(int projectile) {
        this.projectile = projectile;
    }

    public String getWeaponId() {
        return weaponId;
    }

    public float getReloadTime() {
        return reloadTime;
    }

    public int getDamage() {
        return (int)(damage * damageMultiplier);
    }
    public void activateDamageBoost() {
        damageMultiplier = 1.25f;
        damageBoostTimer = 10f;
    }

    public float getDamageMultiplier() {
        return damageMultiplier;
    }

    public float getDamageBoostTimer() {
        return damageBoostTimer;
    }

    public void setWeaponId(String weaponId) {
        this.weaponId = weaponId;
    }

    public void setReloadTime(float reloadTime) {
        this.reloadTime = reloadTime;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDamageMultiplier(float damageMultiplier) {
        this.damageMultiplier = damageMultiplier;
    }

    public void setDamageBoostTimer(float damageBoostTimer) {
        this.damageBoostTimer = damageBoostTimer;
    }


}
