package com.tilldawn.Model.SaveData;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.Weapon;

public class User implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;
    private String avatar;
    private String weapon;
    private String time;
    private int score;
    private String answerToSecurityQuestion;
    private int killCount;
    private float mostSurvivalTime;
    private boolean hasUploadedAvatar;
    private String uploadedAvatarPath;

    public User() {}

    public User(String username, String password, String avatar, String weapon, String time, String answerToSecurityQuestion) {
        this.username = username;
        this.password = password;
        this.avatar = avatar;
        this.weapon = weapon;
        this.time = time;
        this.score = 0;
        this.killCount = 0;
        this.mostSurvivalTime = 0f;
        this.answerToSecurityQuestion = answerToSecurityQuestion;
        this.hasUploadedAvatar = false;
        this.uploadedAvatarPath = "";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getAnswerToSecurityQuestion() {
        return answerToSecurityQuestion;
    }

    public String getTime() {
        return time;
    }

    public String getWeapon() {
        return weapon;
    }

    public int getKillCount() {
        return killCount;
    }

    public float getMostSurvivalTime() {
        return mostSurvivalTime;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public int getGameDurationInSeconds() {
        switch (time) {
            case "time1":
                return 2 * 60;
            case "time2":
                return 5 * 60;
            case "time3":
                return 10 * 60;
            case "time4":
                return 20 * 60;
            default:
                return 5 * 60;
        }
    }

    public void setKillCount(int killCount) {
        this.killCount = killCount;
    }

    public void setMostSurvivalTime(float mostSurvivalTime) {
        this.mostSurvivalTime = mostSurvivalTime;
    }

    public String getUploadedAvatarPath() {
        return uploadedAvatarPath;
    }

    public void setUploadedAvatarPath(String uploadedAvatarPath) {
        this.uploadedAvatarPath = uploadedAvatarPath;
    }

    public void setHasUploadedAvatar(boolean hasUploadedAvatar) {
        this.hasUploadedAvatar = hasUploadedAvatar;
    }

    public boolean isHasUploadedAvatar() {
        return hasUploadedAvatar;
    }
}
