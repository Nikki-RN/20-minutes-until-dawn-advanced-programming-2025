package com.tilldawn.Model;

public class GameSettings {
    private static GameSettings instance;
    public float volume = 1f;
    public boolean sfxEnabled = false;
    public boolean reloadEnabled = false;
    public String musicTrack = "Songs/1.mp3";
    public String keyBinding = "WASD";
    public String gameColor = "Color";
    private boolean grayScaleEnabled;


    private GameSettings() {
    }

    public static GameSettings getInstance() {
        if (instance == null) {
            instance = new GameSettings();
        }
        return instance;
    }

    public float getVolume() {
        return volume;
    }

    public void setVolume(float volume) {
        this.volume = volume;
    }

    public boolean isSfxEnabled() {
        return sfxEnabled;
    }

    public void setSfxEnabled(boolean sfxEnabled) {
        this.sfxEnabled = sfxEnabled;
    }

    public boolean isReloadEnabled() {
        return reloadEnabled;
    }

    public void setReloadEnabled(boolean reloadEnabled) {
        this.reloadEnabled = reloadEnabled;
    }

    public String getMusicTrack() {
        return musicTrack;
    }

    public void setMusicTrack(String musicTrack) {
        this.musicTrack = musicTrack;
    }

    public String getKeyBinding() {
        return keyBinding;
    }

    public void setKeyBinding(String keyBinding) {
        this.keyBinding = keyBinding;
    }

    public boolean isGrayScaleEnabled() {
        return grayScaleEnabled;
    }

    public void setGrayScaleEnabled(boolean grayScaleEnabled) {
        this.grayScaleEnabled = grayScaleEnabled;
    }
}
