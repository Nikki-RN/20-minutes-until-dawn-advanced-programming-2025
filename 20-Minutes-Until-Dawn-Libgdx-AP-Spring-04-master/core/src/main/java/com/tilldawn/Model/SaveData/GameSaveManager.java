package com.tilldawn.Model.SaveData;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;

public class GameSaveManager {
    private static final String SAVE_FILE = "savegame.json";

    public static void saveGame(GameSaveData data) {
        Json json = new Json();
        String saveData = json.prettyPrint(data);
        Gdx.files.local(SAVE_FILE).writeString(saveData, false);
        System.out.println("Game saved.");
    }

    public static GameSaveData loadGame() {
        try {
            String saved = Gdx.files.local(SAVE_FILE).readString();
            Json json = new Json();
            return json.fromJson(GameSaveData.class, saved);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void deleteSave() {
        if (Gdx.files.local(SAVE_FILE).exists()) {
            Gdx.files.local(SAVE_FILE).delete();
        }
    }
}
