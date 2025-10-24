package com.tilldawn.Control;

import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Texture;
import com.tilldawn.Main;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.Player;
import com.tilldawn.Model.SaveData.GameSaveManager;
import com.tilldawn.Model.SaveData.UserDataManager;
import com.tilldawn.Model.Weapon;
import com.tilldawn.View.GameOverScreen;
import com.tilldawn.View.GameView;
import com.tilldawn.Model.SaveData.UserDAO;


public class GameController {
    private GameView view;
    private PlayerController playerController;
    private WorldController worldController;
    private WeaponController weaponController;
    private GameUIController gameUIController;
    private float elapsedTime = 0;
    private boolean gameEnded = false;


    private boolean playerDied = false;
    private float deathTimer = 0f;
    private final float DEATH_DELAY_DURATION = 1f;

    public void setView(GameView view) {
        this.view = view;
        this.gameUIController = view.getUiController();
        playerController = new PlayerController(new Player());
        String avatar = Main.getUser().getAvatar();
        switch (avatar) {
            case "hero1":
                playerController.getPlayer().setPlayerHealth(400);
                playerController.getPlayer().setSpeed(4);
                break;
            case "hero2":
                playerController.getPlayer().setPlayerHealth(700);
                playerController.getPlayer().setSpeed(1);
                break;
            case "hero3":
                playerController.getPlayer().setPlayerHealth(300);
                playerController.getPlayer().setSpeed(5);
                break;
            case "hero4":
                playerController.getPlayer().setPlayerHealth(500);
                playerController.getPlayer().setSpeed(3);
                break;
            case "hero5":
                playerController.getPlayer().setPlayerHealth(200);
                playerController.getPlayer().setSpeed(10);
                break;
        }

        worldController = new WorldController(playerController);
        weaponController = new WeaponController(new Weapon(Main.getUser().getWeapon()), playerController.getPlayer(), worldController.camera);
        worldController.setWeaponController(weaponController);
        worldController.setAbilitySelectListener(view);
        InputProcessor stage = view.getStage();
        InputProcessor gameView = view;

        InputProcessor playerInput = playerController instanceof InputProcessor ? (InputProcessor) playerController : null;

        if (playerInput != null) {
            worldController.initializeInputProcessors(stage, gameView, playerInput);
        } else {
            worldController.initializeInputProcessors(stage, gameView);
        }
    }

    public void updateGame(float deltaTime) {
        if (view != null && !gameEnded) {

            elapsedTime += deltaTime;
            if (elapsedTime >= Main.getUser().getGameDurationInSeconds()) {
                gameOver();
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new GameOverScreen(Main.getUser().getUsername(),  Float.toString(elapsedTime), playerController.getPlayer().getKills(), true));
                return;
            }

            if(playerController.getPlayer().getPlayerHealth() <= 0){
                gameOver();
                Main.getMain().getScreen().dispose();
                Main.getMain().setScreen(new GameOverScreen(Main.getUser().getUsername(),  Float.toString(elapsedTime), playerController.getPlayer().getKills(), false));
                return;
            }

            Main.getBatch().begin();
            worldController.update(deltaTime);
            playerController.update();
            weaponController.update(deltaTime);
            gameUIController.update(playerController.getPlayer(), getFormattedTimeLeft(), weaponController);



            Texture lightMask = GameAssetManager.getGameAssetManager().getLightMask();
            Player player = playerController.getPlayer();


            float scale = 2.0f;
            float maskWidth = lightMask.getWidth() * scale;
            float maskHeight = lightMask.getHeight() * scale;
            float offsetX = +20f;
            float offsetY = +30f;
            Main.getBatch().setColor(1, 1, 1, 0.25f);
            Main.getBatch().draw(lightMask,
                player.getPosX() - maskWidth / 2f + offsetX,
                player.getPosY() - maskHeight / 2f + offsetY,
                maskWidth,
                maskHeight
            );
            Main.getBatch().setColor(1, 1, 1, 1);
            Main.getBatch().end();
            gameUIController.render();
        }
    }

    public void gameOver() {
        gameEnded = true;
        Main.getUser().setScore(Main.getUser().getScore() + (int) (playerController.getPlayer().getKills() * elapsedTime));
        Main.getUser().setKillCount(Main.getUser().getKillCount() + playerController.getPlayer().getKills());
        if(Main.getUser().getMostSurvivalTime() < elapsedTime){
            Main.getUser().setMostSurvivalTime(elapsedTime);
        }
        UserDataManager userDataManager = new UserDataManager();
        userDataManager.deleteUser(Main.getUser().getUsername());
        userDataManager.addUser(Main.getUser());
        new UserDAO().updateUser(Main.getUser());
        GameSaveManager.deleteSave();
    }

    public void dispose() {
        if (weaponController != null) weaponController.dispose();
    }

    public String getFormattedTimeLeft() {
        int totalGameTime = Main.getUser().getGameDurationInSeconds(); // total in seconds
        int timeLeft = Math.max(totalGameTime - (int) worldController.getElapsedTime(), 0); // avoid negative time

        int minutes = timeLeft / 60;
        int seconds = timeLeft % 60;

        return String.format("%02d:%02d", minutes, seconds);
    }

    public void setElapsedTime(float elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public float getElapsedTime() {
        return elapsedTime;
    }

    public PlayerController getPlayerController() {
        return playerController;
    }

    public WeaponController getWeaponController() {
        return weaponController;
    }

    public WorldController getWorldController() {
        return worldController;
    }

}
