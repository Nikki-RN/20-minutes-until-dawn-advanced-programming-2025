package com.tilldawn.Control;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Array;
import com.tilldawn.Main;
import com.tilldawn.Model.*;
import com.tilldawn.Model.SaveData.GameSaveData;
import com.tilldawn.View.LevelUpView;

import java.util.ArrayList;
import java.util.Random;

public class WorldController {
    private PlayerController playerController;
    private WeaponController weaponController;
    private Texture backgroundTexture;
    private float backgroundX = 0;
    private float backgroundY = 0;
    private Array<TreeMonster> treeMonsters = new Array<>();
    private Array<TentacleMonster> tentacleMonsters = new Array<>();
    private Array<BrainMonster> brainMonsters = new Array<>();
    private FinalBossMonster boss;
    private boolean bossSpawned = false;
    private Circle shieldArea = new Circle();
    private boolean shieldActive = false;
    private float shieldShrinkRate = 20f;
    private float elapsedTime = 0f;
    private float tentacleSpawnTimer = 0f;
    private float brainSpawnTimer = 0f;
    private float treeSpawnTimer = 0f;
    private float treeSpawnInterval = 5f;
    private Random random = new Random();
    OrthographicCamera camera;
    private Array<Bullet> enemyBullets = new Array<>();
    private Array<DeathAnimation> deathAnimations = new Array<>();
    private Array<FloatingText> floatingTexts = new Array<>();
    private Array<Drop> drops = new Array<>();
    private LevelUpView levelUpView;
    private boolean isGamePaused = false;
    private AbilitySelectListener listener;
    private InputMultiplexer inputMultiplexer;
    private Sound damageSound;
    private Sound levelUpSound;
    private boolean autoAimEnabled = false;

    public void initializeInputProcessors(InputProcessor... additionalProcessors) {
        inputMultiplexer = new InputMultiplexer();

        for (InputProcessor processor : additionalProcessors) {
            if (processor != null) {
                inputMultiplexer.addProcessor(processor);
            }
        }
    }

    public WorldController(PlayerController playerController) {
        this.backgroundTexture = new Texture("background.png");
        this.playerController = playerController;
        this.camera = new OrthographicCamera();
        this.camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        damageSound = Gdx.audio.newSound(Gdx.files.internal("SFX/Explosion_Blood.wav"));
        levelUpSound = Gdx.audio.newSound(Gdx.files.internal("SFX/Drum Roll.wav"));

    }

    public void update(float delta) {
        boolean isSFXEnabled = GameSettings.getInstance().isSfxEnabled();

        if (isGamePaused && levelUpView != null) {
            levelUpView.render(delta);
            return;
        }
        Player player = playerController.getPlayer();
        player.update(delta);
        camera.position.set(player.getPosX(), player.getPosY(), 0);
        camera.update();
        Main.getBatch().setProjectionMatrix(camera.combined);
        Main.getBatch().draw(backgroundTexture, 0, 0);
        handleCollision();
        handleBossMonster(delta, player);
        updateMonsters(delta, player);

        elapsedTime += delta;
        treeSpawnTimer += delta;
        tentacleSpawnTimer += delta;
        brainSpawnTimer += delta;

        handleMonsterSpawn(player);
        shootPlayer(player, isSFXEnabled);
        if (autoAimEnabled) {
            aimAndShootNearestMonster();
        }
        handlePlayerShoot(player);
        showDeathAnimations(delta);
        for (Drop drop : drops) {
            drop.draw(Main.getBatch());
        }
        Rectangle playerBounds = player.getCollisionRect().toRectangle();
        collectDrops(playerBounds, player);
        showPlayerDamage(delta);
    }

    private void showPlayerDamage(float delta) {
        for (int i = floatingTexts.size - 1; i >= 0; i--) {
            FloatingText text = floatingTexts.get(i);
            text.update(delta);
            text.draw(Main.getBatch());

            if (text.isFinished()) {
                floatingTexts.removeIndex(i);
            }
        }
    }

    private void collectDrops(Rectangle playerBounds, Player player) {
        for (int i = drops.size - 1; i >= 0; i--) {
            Drop drop = drops.get(i);
            if (drop.getBounds().overlaps(playerBounds)) {
                if (player.addXP(3)) {
                    triggerLevelUp(GameAssetManager.getGameAssetManager().getSkin());
                }
                drops.removeIndex(i);
            }
        }
    }

    private void showDeathAnimations(float delta) {
        for (int i = deathAnimations.size - 1; i >= 0; i--) {
            DeathAnimation anim = deathAnimations.get(i);
            anim.update(delta);
            anim.draw(Main.getBatch());

            if (anim.isFinished()) {
                deathAnimations.removeIndex(i);
            }
        }
    }

    private void shootPlayer(Player player, boolean isSFXEnabled) {
        for (int i = enemyBullets.size - 1; i >= 0; i--) {
            Bullet bullet = enemyBullets.get(i);
            bullet.update();

            if (bulletCollidesWithPlayer(bullet) && !player.isHit()) {
                if (isSFXEnabled && damageSound != null) {
                    damageSound.play(GameSettings.getInstance().getVolume());
                }
                playerController.getPlayer().takeDamage(bullet.getDamage()); // You'll implement this

                floatingTexts.add(new FloatingText(
                    "-" + bullet.getDamage(),
                    new Vector2(player.getPosX(), player.getPosY() + 50)
                ));

                enemyBullets.removeIndex(i);
                continue;
            }

            if (isOffScreen(bullet)) {
                enemyBullets.removeIndex(i);
                continue;
            }

            bullet.getSprite().draw(Main.getBatch());
        }
    }

    private void handleMonsterSpawn(Player player) {
        if (treeSpawnTimer >= treeSpawnInterval) {
            treeSpawnTimer = 0;
            spawnTreeMonster();
        }

        if (tentacleSpawnTimer >= 3f) {
            tentacleSpawnTimer = 0f;

            int numberToSpawn = Math.min(Math.max((int) (elapsedTime / 30f), 1), 10);
            for (int i = 0; i < numberToSpawn; i++) {
                spawnTentacleMonster();
            }
        }

        if (elapsedTime >= (float) Main.getUser().getGameDurationInSeconds() / 4 && brainSpawnTimer >= 10f) {
            brainSpawnTimer = 0f;

            int numberToSpawn = Math.min(Math.max((int) ((((elapsedTime * 4) - ((float) Main.getUser().getGameDurationInSeconds()) / 4) + 30) / 30f), 1), 10);
            for (int i = 0; i < numberToSpawn; i++) {
                spawnBrainMonster();
            }
        }

        if (!bossSpawned && elapsedTime >= (float) Main.getUser().getGameDurationInSeconds() / 2f) {
            boss = new FinalBossMonster(new Vector2(player.getPosX() + 300, player.getPosY()), GameAssetManager.getGameAssetManager().getFinalBossWalkAnimation()); // Adjust spawn pos
            bossSpawned = true;
            shieldActive = true;
            shieldArea.set(new Vector2(player.getPosX(), player.getPosY()), 500f); // Initial shield radius
        }
    }

    private void updateMonsters(float delta, Player player) {
        for (TreeMonster monster : treeMonsters) {
            monster.update(delta, new Vector2(player.getPosX(), player.getPosY()));
            monster.draw(Main.getBatch(), 0, 0);
        }

        for (TentacleMonster monster : tentacleMonsters) {
            monster.update(delta, new Vector2(player.getPosX(), player.getPosY()));
            monster.draw(Main.getBatch(), 0, 0);
        }

        for (BrainMonster monster : brainMonsters) {
            monster.update(delta, new Vector2(player.getPosX(), player.getPosY()));
            monster.draw(Main.getBatch(), 0, 0);
        }

        if (bossSpawned && boss != null && !boss.isDead()) {
            boss.update(delta, new Vector2(player.getPosX(), player.getPosY()));
            boss.draw(Main.getBatch(), 0, 0);
        }
    }

    private void handleBossMonster(float delta, Player player) {
        if (shieldActive) {
            shieldArea.setPosition(player.getPosX(), player.getPosY());
            float distanceFromCenter = new Vector2(player.getPosX(), player.getPosY())
                .dst(shieldArea.x, shieldArea.y);
            float playerRadius = Math.max(player.getPlayerSprite().getWidth(), player.getPlayerSprite().getHeight()) / 2f;
            boolean shieldTouchingPlayer = shieldArea.radius <= (distanceFromCenter + playerRadius);
            if (!shieldTouchingPlayer && shieldArea.radius > 100f) {
                shieldArea.radius -= shieldShrinkRate * delta;
            }
            if (shieldTouchingPlayer || shieldArea.radius < 100f) {
                if (!player.isHit()) player.takeDamage(20); // You can increase the damage value as needed
                floatingTexts.add(new FloatingText(
                    "-Dmg", new Vector2(player.getPosX(), player.getPosY() + 50)
                ));
            }
            Main.getBatch().end();
            Main.getShapeRenderer().setProjectionMatrix(camera.combined);
            Main.getShapeRenderer().begin(ShapeRenderer.ShapeType.Line);
            Main.getShapeRenderer().setColor(Color.RED);
            Main.getShapeRenderer().circle(shieldArea.x, shieldArea.y, shieldArea.radius);
            Main.getShapeRenderer().end();
            Main.getBatch().begin();
        }

        if (boss != null && boss.isDead()) {
            shieldActive = false;
        }
    }

    private void handlePlayerShoot(Player player) {
        ArrayList<Bullet> playerBullets = weaponController.getBullets();

        for (int i = playerBullets.size() - 1; i >= 0; i--) {
            Bullet bullet = playerBullets.get(i);
            //bullet.update(); // Optional if needed here

            boolean hit = false;

            for (int j = tentacleMonsters.size - 1; j >= 0; j--) {
                TentacleMonster monster = tentacleMonsters.get(j);
                if (bullet.getSprite().getBoundingRectangle().overlaps(monster.getCollisionRect().toRectangle())) {
                    monster.takeDamage(weaponController.getWeapon().getDamage(), new Vector2(bullet.getX(), bullet.getY()));
                    hit = true;
                    if (monster.isDead()) {
                        tentacleMonsters.removeIndex(j);
                        deathAnimations.add(new DeathAnimation(
                            GameAssetManager.getGameAssetManager().getEnemyDeathAnimation(),
                            monster.getPosition()
                        ));
                        spawnDrop(monster.getPosition());
                        player.setKills(player.getKills() + 1);
                    }
                    break;
                }
            }

            for (int j = brainMonsters.size - 1; j >= 0; j--) {
                BrainMonster monster = brainMonsters.get(j);
                if (bullet.getSprite().getBoundingRectangle().overlaps(monster.getCollisionRect().toRectangle())) {
                    monster.takeDamage(weaponController.getWeapon().getDamage(), new Vector2(bullet.getX(), bullet.getY()));
                    hit = true;
                    if (monster.isDead()) {
                        brainMonsters.removeIndex(j);
                        deathAnimations.add(new DeathAnimation(
                            GameAssetManager.getGameAssetManager().getEnemyDeathAnimation(),
                            monster.getPosition()
                        ));
                        spawnDrop(monster.getPosition());
                        player.setKills(player.getKills() + 1);
                    }
                    break;
                }
            }

            if (boss != null && bullet.getSprite().getBoundingRectangle().overlaps(boss.getCollisionRect().toRectangle())) {
                boss.takeDamage(weaponController.getWeapon().getDamage(), new Vector2(bullet.getX(), bullet.getY()));
                hit = true;
                if (boss.isDead()) {
                    deathAnimations.add(new DeathAnimation(
                        GameAssetManager.getGameAssetManager().getEnemyDeathAnimation(),
                        boss.getPosition()
                    ));
                    spawnDrop(boss.getPosition());
                    player.setKills(player.getKills() + 1);
                }
            }

            if (hit || isOffScreen(bullet)) {
                playerBullets.remove(i);
            } else {
                bullet.getSprite().draw(Main.getBatch());
            }
        }
    }

    private boolean bulletCollidesWithPlayer(Bullet bullet) {
        return bullet.getSprite().getBoundingRectangle()
            .overlaps(playerController.getPlayer().getCollisionRect().toRectangle());
    }


    private boolean isOffScreen(Bullet bullet) {
        float x = bullet.getX();
        float y = bullet.getY();
        return x < 0 || x > backgroundTexture.getWidth()
            || y < 0 || y > backgroundTexture.getHeight();
    }


    private void spawnTreeMonster() {
        float backgroundWidth = backgroundTexture.getWidth();
        float backgroundHeight = backgroundTexture.getHeight();

        float x = random.nextFloat() * backgroundWidth;
        float y = random.nextFloat() * backgroundHeight;
        Animation<TextureRegion> walkAnimation = GameAssetManager.getGameAssetManager().getTreeWalkAnimation();
        treeMonsters.add(new TreeMonster(new Vector2(x, y), walkAnimation));
    }

    private void spawnTentacleMonster() {
        float backgroundWidth = backgroundTexture.getWidth();
        float backgroundHeight = backgroundTexture.getHeight();

        float x = random.nextFloat() * backgroundWidth;
        float y = random.nextFloat() * backgroundHeight;
        Animation<TextureRegion> walkAnimation = GameAssetManager.getGameAssetManager().getTentacleWalkAnimation();
        tentacleMonsters.add(new TentacleMonster(new Vector2(x, y), walkAnimation));
    }

    private void spawnBrainMonster() {
        float backgroundWidth = backgroundTexture.getWidth();
        float backgroundHeight = backgroundTexture.getHeight();

        float x = random.nextFloat() * backgroundWidth;
        float y = random.nextFloat() * backgroundHeight;
        Animation<TextureRegion> walkAnimation = GameAssetManager.getGameAssetManager().getBrianWalkAnimation();
        brainMonsters.add(new BrainMonster(new Vector2(x, y), walkAnimation, this));
    }

    public void addEnemyBullet(Bullet bullet) {
        enemyBullets.add(bullet);
    }

    public void setWeaponController(WeaponController weaponController) {
        this.weaponController = weaponController;
    }

    private void spawnDrop(Vector2 position) {
        // Choose the texture from assets
        Texture dropTexture = GameAssetManager.getGameAssetManager().getDropTexture();

        Drop drop = new Drop(dropTexture, position);
        drops.add(drop);
    }

    private void handleCollision() {
        if (playerController.getPlayer().isHit()) return;

        for (TreeMonster monster : treeMonsters) {
            if (playerController.getPlayer().getCollisionRect().collidesWith(monster.getCollisionRect())) {
                playerController.getPlayer().takeDamage(1);
            }
        }
        for (TentacleMonster monster : tentacleMonsters) {
            if (playerController.getPlayer().getCollisionRect().collidesWith(monster.getCollisionRect())) {
                playerController.getPlayer().takeDamage(1);
            }
        }
        for (BrainMonster monster : brainMonsters) {
            if (playerController.getPlayer().getCollisionRect().collidesWith(monster.getCollisionRect())) {
                playerController.getPlayer().takeDamage(1);
            }
        }
        if (boss != null && playerController.getPlayer().getCollisionRect().collidesWith(boss.getCollisionRect())) {
            playerController.getPlayer().takeDamage(1);
        }
    }

    public void killAllMonsters() {
        treeMonsters.clear();
        tentacleMonsters.clear();
        brainMonsters.clear();
        enemyBullets.clear();
    }

    public void goToBossFight() {
        elapsedTime = (float) Main.getUser().getGameDurationInSeconds() / 2;
        treeMonsters.clear();
        tentacleMonsters.clear();
        brainMonsters.clear();
        enemyBullets.clear();
    }

    public void setElapsedTime(float elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public float getElapsedTime() {
        return elapsedTime;
    }

    private void onAbilitySelected(String ability) {
        playerController.getPlayer().setAbility(ability);
        playerController.getPlayer().getAbilities().add(ability);

        activateAbility(ability);

        levelUpView.dispose();
        levelUpView = null;
        isGamePaused = false;
        if (listener != null) {
            listener.restoreGameInput();
        }
    }

    public void activateAbility(String abilityName) {
        switch (abilityName) {
            case "VITALITY":
                playerController.getPlayer().increaseHealth(100);
                break;
            case "DAMAGER":
                weaponController.getWeapon().activateDamageBoost();
                break;
            case "PROCREASE":
                weaponController.getWeapon().setProjectile(weaponController.getWeapon().getProjectile() + 1);
                break;
            case "AMOCREASE":
                weaponController.getWeapon().setMaxAmmo(weaponController.getWeapon().getMaxAmmo() + 5);
                break;
            case "SPEEDY":
                playerController.getPlayer().activateSpeedBoost();
                break;
        }
    }


    public void triggerLevelUp(Skin skin) {
        if (isGamePaused) return; // Already paused for level up
        isGamePaused = true;

        boolean isSFXEnabled = GameSettings.getInstance().isSfxEnabled();

        if (isSFXEnabled && levelUpSound != null) {
            levelUpSound.play(GameSettings.getInstance().getVolume());
        }

        levelUpView = new LevelUpView(skin, this::onAbilitySelected);
        levelUpView.show(); // Initializes the stage and UI
    }

    public void setAbilitySelectListener(AbilitySelectListener listener) {
        this.listener = listener;
    }

    public GameSaveData toSaveData() {
        GameSaveData data = new GameSaveData();

        data.playerX = playerController.getPlayer().getPosX();
        data.playerY = playerController.getPlayer().getPosY();
        data.playerHp = playerController.getPlayer().getPlayerHealth();
        data.playerXp = playerController.getPlayer().getXp();
        data.playerLevel = playerController.getPlayer().getLevel();
        data.playerKills = playerController.getPlayer().getKills();
        data.playerWidth = playerController.getPlayer().getCollisionRect().getWidth();
        data.playerHeight = playerController.getPlayer().getCollisionRect().getHeight();

        data.shieldActive = shieldActive;
        data.shieldRadius = shieldArea.radius;

        data.bossSpawned = bossSpawned;

        data.elapsedTime = elapsedTime;
        data.tentacleSpawnTimer = tentacleSpawnTimer;
        data.brainSpawnTimer = brainSpawnTimer;
        data.treeSpawnTimer = treeSpawnTimer;
        data.treeSpawnInterval = treeSpawnInterval;

        data.isGamePaused = isGamePaused;
        data.ability = playerController.getPlayer().getAbility();
        data.abilities = new ArrayList<>(playerController.getPlayer().getAbilities());

        data.speed = playerController.getPlayer().getSpeed();
        data.speedMultiplier = playerController.getPlayer().getSpeedMultiplier();
        data.speedBoostTimer = playerController.getPlayer().getSpeedBoostTimer();

        data.hitTimer = playerController.getPlayer().getHitTimer();
        data.hitDuration = playerController.getPlayer().getHitDuration();
        data.isHit = playerController.getPlayer().isHit();

        data.maxAmmo = weaponController.getWeapon().getMaxAmmo();
        data.ammo = weaponController.getWeapon().getAmmo();
        data.projectile = weaponController.getWeapon().getProjectile();
        data.weaponId = weaponController.getWeapon().getWeaponId();
        data.reloadTime = weaponController.getWeapon().getReloadTime();
        data.damage = weaponController.getWeapon().getDamage();
        data.damageMultiplier = weaponController.getWeapon().getDamageMultiplier();
        data.damageBoostTimer = weaponController.getWeapon().getDamageBoostTimer();

        if (bossSpawned) {
            data.bossX = boss.getPosition().x;
            data.bossY = boss.getPosition().y;
            data.bossAlive = boss.isAlive();
        }
        return data;
    }

    public void applySaveData(GameSaveData data) {
        playerController.getPlayer().setPosX(data.playerX);
        playerController.getPlayer().setPosY(data.playerY);
        playerController.getPlayer().setPlayerHealth(data.playerHp);
        playerController.getPlayer().setXp(data.playerXp);
        playerController.getPlayer().setLevel(data.playerLevel);
        playerController.getPlayer().setKills(data.playerKills);

        shieldActive = data.shieldActive;
        shieldArea.setRadius(data.shieldRadius);

        bossSpawned = data.bossSpawned;

        elapsedTime = data.elapsedTime;
        tentacleSpawnTimer = data.tentacleSpawnTimer;
        brainSpawnTimer = data.brainSpawnTimer;
        treeSpawnTimer = data.treeSpawnTimer;
        treeSpawnInterval = data.treeSpawnInterval;

        isGamePaused = data.isGamePaused;
        playerController.getPlayer().setAbility(data.ability);
        playerController.getPlayer().getAbilities().clear();
        playerController.getPlayer().getAbilities().addAll(data.abilities);
        playerController.getPlayer().setSpeed(data.speed);

        playerController.getPlayer().setSpeedMultiplier(data.speedMultiplier);
        playerController.getPlayer().setSpeedBoostTimer(data.speedBoostTimer);
        playerController.getPlayer().setPlayerTexture(
            GameAssetManager.getGameAssetManager()
                .getAvatarAnimation(Main.getUser().getAvatar())
                .getKeyFrame(0f)
        );

        Sprite newSprite = new Sprite(playerController.getPlayer().getPlayerTexture());
        newSprite.setSize(
            newSprite.getTexture().getWidth() * 3,
            newSprite.getTexture().getHeight() * 3
        );
        newSprite.setPosition(data.playerX, data.playerY);  // Optional: aligns sprite

        playerController.getPlayer().setPlayerSprite(newSprite);

        playerController.getPlayer().setRect(new CollisionRect(
            data.playerX,
            data.playerY,
            newSprite.getWidth(),
            newSprite.getHeight()
        ));

        playerController.getPlayer().setHitTimer(data.hitTimer);
        playerController.getPlayer().setHitDuration(data.hitDuration);
        playerController.getPlayer().setHit(data.isHit);

        weaponController.getWeapon().setProjectile(data.projectile);
        weaponController.getWeapon().setMaxAmmo(data.maxAmmo);
        weaponController.getWeapon().setAmmo(data.ammo);
        weaponController.getWeapon().setWeaponId(data.weaponId);
        weaponController.getWeapon().setReloadTime(data.reloadTime);
        weaponController.getWeapon().setDamage(data.damage);
        weaponController.getWeapon().setDamageMultiplier(data.damageMultiplier);
        weaponController.getWeapon().setDamageBoostTimer(data.damageBoostTimer);

        if (data.bossSpawned && data.bossAlive) {
            boss = new FinalBossMonster(new Vector2(data.bossX, data.bossY), GameAssetManager.getGameAssetManager().getFinalBossWalkAnimation());
        }
    }

    private Enemy getClosestEnemy() {
        Vector2 playerPos = new Vector2(playerController.getPlayer().getPosX(), playerController.getPlayer().getPosY());

        float minDistance = Float.MAX_VALUE;
        Enemy closest = null;

        for (TentacleMonster tm : tentacleMonsters) {
            float dist = tm.getPosition().dst(playerPos);
            if (dist < minDistance) {
                minDistance = dist;
                closest = tm;
            }
        }

        for (BrainMonster bm : brainMonsters) {
            float dist = bm.getPosition().dst(playerPos);
            if (dist < minDistance) {
                minDistance = dist;
                closest = bm;
            }
        }

        if (bossSpawned && boss != null && !boss.isDead()) {
            float dist = boss.getPosition().dst(playerPos);
            if (dist < minDistance) {
                minDistance = dist;
                closest = boss;
            }
        }

        return closest;
    }


    private void aimAndShootNearestMonster() {
        if (GameSettings.getInstance().isReloadEnabled() && weaponController.isReloading()) return;
        if (weaponController.getWeapon().getAmmo() <= 0) return;

        Enemy nearest = getClosestEnemy();
        if (nearest == null) return;

        Vector2 playerPos = new Vector2(playerController.getPlayer().getPosX(), playerController.getPlayer().getPosY());
        Vector2 monsterPos = nearest.getPosition();

        // Project monster position to screen space
        camera.update();
        Vector3 screenPos = camera.project(new Vector3(monsterPos.x, monsterPos.y, 0));
        int screenX = (int) screenPos.x;
        int screenY = (int) screenPos.y;

        //Gdx.input.setCursorPosition(screenX, screenY);
        int flippedY = Gdx.graphics.getHeight() - screenY;
        Gdx.input.setCursorPosition(screenX, flippedY);
        weaponController.handleWeaponShoot(screenX, flippedY);
    }

    public void setAutoAimEnabled(boolean autoAimEnabled) {
        this.autoAimEnabled = autoAimEnabled;
    }

    public boolean isAutoAimEnabled() {
        return autoAimEnabled;
    }

    public InputMultiplexer getInputMultiplexer() {
        return inputMultiplexer;
    }

}
