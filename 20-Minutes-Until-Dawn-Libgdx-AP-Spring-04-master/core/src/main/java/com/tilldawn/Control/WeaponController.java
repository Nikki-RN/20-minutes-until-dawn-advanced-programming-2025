package com.tilldawn.Control;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.tilldawn.Main;
import com.tilldawn.Model.Bullet;
import com.tilldawn.Model.GameSettings;
import com.tilldawn.Model.Player;
import com.tilldawn.Model.Weapon;

import java.util.ArrayList;

public class WeaponController {
    private Weapon weapon;
    private Sound fireSound;
    private ArrayList<Bullet> bullets = new ArrayList<>();
    private boolean reloading = false;
    private float reloadTime = 2.0f; // seconds
    private float reloadTimer = 0;
    private Player player;
    private Camera camera;

    public WeaponController(Weapon weapon, Player player, Camera camera) {
        this.weapon = weapon;
        this.player = player;
        this.camera = camera;
        this.reloadTime = weapon.getReloadTime();
        fireSound = Gdx.audio.newSound(Gdx.files.internal("SFX/gunShot.mp3"));
    }

    public void update(float delta) {
        if (reloading) {
            reloadTimer -= Gdx.graphics.getDeltaTime();
            if (reloadTimer <= 0) {
                finishReloading();
            }
        }

        weapon.update(delta);
        Sprite weaponSprite = weapon.getSmgSprite();
        weaponSprite.setPosition(player.getPosX(), player.getPosY());
        weaponSprite.draw(Main.getBatch());
        updateBullets();
    }

    private void finishReloading() {
        String texturePath = weapon.getSmgSprite().getTexture().toString();
        int defaultAmmo;

        if (texturePath.contains("weapon_1")) {
            defaultAmmo = weapon.getMaxAmmo();
        } else if (texturePath.contains("weapon_2")) {
            defaultAmmo = weapon.getMaxAmmo();
        } else if (texturePath.contains("weapon_3")) {
            defaultAmmo = weapon.getMaxAmmo();
        } else {
            defaultAmmo = weapon.getMaxAmmo();
        }

        weapon.setAmmo(defaultAmmo);
        reloading = false;
    }

    public void handleWeaponRotation(int x, int y) {
        Sprite weaponSprite = weapon.getSmgSprite();

        float weaponCenterX = (float) Gdx.graphics.getWidth() / 2;
        float weaponCenterY = (float) Gdx.graphics.getHeight() / 2;

        float angle = (float) Math.atan2(y - weaponCenterY, x - weaponCenterX);

        weaponSprite.setRotation((float) (3.14 - angle * MathUtils.radiansToDegrees));
    }

    public void handleWeaponShoot(int screenX, int screenY) {
        boolean reloadEnabled = GameSettings.getInstance().isReloadEnabled();
        boolean sfxEnabled = GameSettings.getInstance().isSfxEnabled();

        if (reloading) return;


        if (weapon.getAmmo() > 0) {
            Vector2 worldCoords = unprojectTo2D(screenX, screenY);


            float spread = 5f;
            float angle = MathUtils.atan2(worldCoords.y - player.getPosY(), worldCoords.x - player.getPosX());

            for (int i = 0; i < weapon.getProjectile(); i++) {
                float angleOffset = (i - (weapon.getProjectile() - 1) / 2f) * spread * MathUtils.degreesToRadians;
                float finalAngle = angle + angleOffset;

                float bulletSpeed = 500f;
                float dx = MathUtils.cos(finalAngle) * bulletSpeed;
                float dy = MathUtils.sin(finalAngle) * bulletSpeed;

                float targetX = player.getPosX() + dx;
                float targetY = player.getPosY() + dy;

                bullets.add(new Bullet(player.getPosX(), player.getPosY(), targetX, targetY));
            }
            weapon.setAmmo(weapon.getAmmo() - 1);
            if (sfxEnabled && fireSound != null) {
                fireSound.play(GameSettings.getInstance().getVolume());
            }
            if (weapon.getAmmo() == 0 && reloadEnabled) {
                startReloading();
            }
        }

    }

    public void updateBullets() {
        for (Bullet b : bullets) {
            b.update();
            b.getSprite().draw(Main.getBatch());
        }
    }


    public void dispose() {
        if (fireSound != null) fireSound.dispose();
    }

    public void startReloading() {
        if (!reloading) {
            reloading = true;
            reloadTimer = reloadTime;
        }
    }


    private Vector2 unprojectTo2D(int screenX, int screenY) {
        Vector3 projected = camera.unproject(new Vector3(screenX, screenY, 0));
        return new Vector2(projected.x, projected.y);
    }

    public ArrayList<Bullet> getBullets() {
        return bullets;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public boolean isReloading() {
        return reloading;
    }
}
