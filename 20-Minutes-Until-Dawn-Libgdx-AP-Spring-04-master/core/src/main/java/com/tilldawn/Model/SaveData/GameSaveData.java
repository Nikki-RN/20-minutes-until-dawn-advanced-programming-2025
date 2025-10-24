package com.tilldawn.Model.SaveData;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;

public class GameSaveData {
    public float playerX, playerY;
    public float playerHp;
    public int playerXp;
    public int playerLevel;
    public int playerKills;
    public boolean shieldActive;
    public float shieldRadius;
    public float playerWidth;
    public float playerHeight;
    public int maxAmmo;
    public int ammo;
    public int projectile;
    public String weaponId;
    public float reloadTime;
    public int damage;
    public float damageMultiplier;
    public float damageBoostTimer;
    public float bossX;
    public float bossY;
    public String ability;
    public ArrayList<String> abilities;
    public float hitTimer;
    public float hitDuration;
    public boolean isHit;
    public boolean bossSpawned;
    public boolean bossAlive;
    public float elapsedTime;
    public float tentacleSpawnTimer;
    public float brainSpawnTimer;
    public float treeSpawnTimer;
    public float treeSpawnInterval;
    public boolean isGamePaused;
    public float speed;
    public float speedMultiplier;
    public float speedBoostTimer;
}
