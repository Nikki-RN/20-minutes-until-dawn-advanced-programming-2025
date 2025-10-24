package com.tilldawn.Model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class GameAssetManager {
    private static GameAssetManager gameAssetManager;
    private final Skin skin = new Skin(Gdx.files.internal("skin/pixthulhu-ui.json"));

    private final Texture[] character1_walk_textures = new Texture[]{
        new Texture("1/Walk_0.png"),
        new Texture("1/Walk_1.png"),
        new Texture("1/Walk_2.png"),
        new Texture("1/Walk_3.png"),
        new Texture("1/Walk_4.png"),
        new Texture("1/Walk_5.png")
    };

    private final Animation<Texture> character1_walk_frames = new Animation<>(0.1f, character1_walk_textures);

    private final Texture[] character2_walk_textures = new Texture[]{
        new Texture("2/Walk_0.png"), new Texture("2/Walk_1.png"),
        new Texture("2/Walk_2.png"), new Texture("2/Walk_3.png"),
        new Texture("2/Walk_4.png"), new Texture("2/Walk_5.png")
    };
    private final Animation<Texture> character2_walk_frames = new Animation<>(0.1f, character2_walk_textures);

    private final Texture[] character3_walk_textures = new Texture[]{
        new Texture("3/Walk_0.png"), new Texture("3/Walk_1.png"),
        new Texture("3/Walk_2.png"), new Texture("3/Walk_3.png"),
        new Texture("3/Walk_4.png"), new Texture("3/Walk_5.png")
    };
    private final Animation<Texture> character3_walk_frames = new Animation<>(0.1f, character3_walk_textures);

    private final Texture[] character4_walk_textures = new Texture[]{
        new Texture("4/Walk_0.png"), new Texture("4/Walk_1.png"),
        new Texture("4/Walk_2.png"), new Texture("4/Walk_3.png"),
        new Texture("4/Walk_4.png"), new Texture("4/Walk_5.png")
    };
    private final Animation<Texture> character4_walk_frames = new Animation<>(0.1f, character4_walk_textures);

    private final Texture[] character5_walk_textures = new Texture[]{
        new Texture("5/Walk_0.png"), new Texture("5/Walk_1.png"),
        new Texture("5/Walk_2.png"), new Texture("5/Walk_3.png"),
        new Texture("5/Walk_4.png"), new Texture("5/Walk_5.png")
    };
    private final Animation<Texture> character5_walk_frames = new Animation<>(0.1f, character5_walk_textures);


    private Animation<TextureRegion> treeWalkAnimation;
    private Animation<TextureRegion> tentacleWalkAnimation;
    private Animation<TextureRegion> brianWalkAnimation;
    private Animation<TextureRegion> finalBossWalkAnimation;

    private Animation<TextureRegion> enemyDeathAnimation;

    private final String smg = "smg/weapon_1.png";
    private final Texture smgTexture = new Texture(smg);

    private final String bullet = "bullet.png";

    private final Texture dropTexture = new Texture("Heart.png");

    private final Texture lightMask = new Texture("T_Circle.png");

    private GameAssetManager() {
        TextureRegion[] frames = new TextureRegion[]{
            new TextureRegion(new Texture("Tree Monster/TreeMonster_0.png")),
            new TextureRegion(new Texture("Tree Monster/TreeMonster_1.png")),
            new TextureRegion(new Texture("Tree Monster/TreeMonster_2.png")),
            new TextureRegion(new Texture("Tree Monster/TreeMonster_3.png"))
        };
        treeWalkAnimation = new Animation<>(0.2f, frames);

        TextureRegion[] frames2 = new TextureRegion[]{
            new TextureRegion(new Texture("Tentacle Monster/TentacleIdle0.png")),
            new TextureRegion(new Texture("Tentacle Monster/TentacleIdle1.png")),
            new TextureRegion(new Texture("Tentacle Monster/TentacleIdle2.png")),
            new TextureRegion(new Texture("Tentacle Monster/TentacleIdle3.png"))
        };
        tentacleWalkAnimation = new Animation<>(0.2f, frames2);

        TextureRegion[] frames3 = new TextureRegion[]{
            new TextureRegion(new Texture("Brain Monster/BrainMonster_0.png")),
            new TextureRegion(new Texture("Brain Monster/BrainMonster_1.png")),
            new TextureRegion(new Texture("Brain Monster/BrainMonster_2.png")),
            new TextureRegion(new Texture("Brain Monster/BrainMonster_3.png"))
        };
        brianWalkAnimation = new Animation<>(0.2f, frames3);

        TextureRegion[] frames4 = new TextureRegion[]{
            new TextureRegion(new Texture("Enemy explosion/EnemyExplosion_1.png")),
            new TextureRegion(new Texture("Enemy explosion/EnemyExplosion_2.png")),
            new TextureRegion(new Texture("Enemy explosion/EnemyExplosion_3.png"))
        };
        enemyDeathAnimation = new Animation<>(0.2f, frames4);

        TextureRegion[] frames5 = new TextureRegion[]{
            new TextureRegion(new Texture("Final Boss/finalBoss_0.png")),
            new TextureRegion(new Texture("Final Boss/finalBoss_1.png")),
            new TextureRegion(new Texture("Final Boss/finalBoss_2.png")),
            new TextureRegion(new Texture("Final Boss/finalBoss_3.png")),
            new TextureRegion(new Texture("Final Boss/finalBoss_4.png")),
            new TextureRegion(new Texture("Final Boss/finalBoss_5.png"))
        };
        finalBossWalkAnimation = new Animation<>(0.2f, frames5);
    }

    public static GameAssetManager getGameAssetManager() {
        if (gameAssetManager == null) {
            gameAssetManager = new GameAssetManager();
        }
        return gameAssetManager;
    }

    public Skin getSkin() {
        return skin;
    }

    public Animation<Texture> getCharacter1_walk_frames() {
        return character1_walk_frames;
    }

    public Animation<Texture> getCharacter3_walk_frames() {
        return character3_walk_frames;
    }

    public Animation<Texture> getCharacter2_walk_frames() {
        return character2_walk_frames;
    }

    public Animation<Texture> getCharacter4_walk_frames() {
        return character4_walk_frames;
    }

    public Animation<Texture> getCharacter5_walk_frames() {
        return character5_walk_frames;
    }

    public String getSmg() {
        return smg;
    }

    public String getBullet() {
        return bullet;
    }

    public Animation<Texture> getAvatarAnimation(String avatarId) {
        switch (avatarId) {
            case "hero1":
                return GameAssetManager.getGameAssetManager().getCharacter1_walk_frames();
            case "hero2":
                return GameAssetManager.getGameAssetManager().getCharacter2_walk_frames();
            case "hero3":
                return GameAssetManager.getGameAssetManager().getCharacter3_walk_frames();
            case "hero4":
                return GameAssetManager.getGameAssetManager().getCharacter4_walk_frames();
            case "hero5":
                return GameAssetManager.getGameAssetManager().getCharacter5_walk_frames();
            default:
                return GameAssetManager.getGameAssetManager().getCharacter1_walk_frames(); // fallback
        }
    }

    public Texture getAvatarTexture(String avatarId) {
        switch (avatarId) {
            case "hero1":
                return new Texture("1/Portrait.png");
            case "hero2":
                return new Texture("2/Portrait.png");
            case "hero3":
                return new Texture("3/Portrait.png");
            case "hero4":
                return new Texture("4/Portrait.png");
            case "hero5":
                return new Texture("5/Portrait.png");
            default:
                return new Texture("1/Walk_0.png");
        }
    }

    public Animation<TextureRegion> getTentacleWalkAnimation() {
        return tentacleWalkAnimation;
    }

    public Animation<TextureRegion> getTreeWalkAnimation() {
        return treeWalkAnimation;
    }

    public Animation<TextureRegion> getBrianWalkAnimation() {
        return brianWalkAnimation;
    }

    public Animation<TextureRegion> getFinalBossWalkAnimation() {
        return finalBossWalkAnimation;
    }

    public Animation<TextureRegion> getEnemyDeathAnimation() {
        return enemyDeathAnimation;
    }

    public Texture getDropTexture() {
        return dropTexture;
    }

    public Texture getLightMask() {
        return lightMask;
    }


}
