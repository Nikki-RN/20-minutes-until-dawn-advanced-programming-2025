package com.tilldawn.Model.SaveData;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;

import java.util.ArrayList;
import java.util.List;

public class UserDataManager {
    private static final String FILE_NAME = "users.json";

    private List<User> users;
    private final Json json;

    public UserDataManager() {
        json = new Json();
        json.setOutputType(JsonWriter.OutputType.json); // Pretty JSON
        users = loadUsers();
    }

    public List<User> getUsers() {
        return users;
    }

    public boolean userExists(String username) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }

    public User getUserByUsername(String username) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return u;
            }
        }
        return null;
    }

    public void addUser(User user) {
        users.add(user);
        saveUsers();
    }

    public void saveUsers() {
        FileHandle file = Gdx.files.local(FILE_NAME);
        file.writeString(json.prettyPrint(users), false);
    }

    public List<User> loadUsers() {
        FileHandle file = Gdx.files.local(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        return json.fromJson(ArrayList.class, User.class, file.readString());
    }

    public boolean deleteUser(String username) {
        boolean removed = users.removeIf(user -> user.getUsername().equalsIgnoreCase(username));
        if (removed) {
            saveUsers();
        }
        return removed;
    }

    public void updateUser(User updatedUser) {
        deleteUser(updatedUser.getUsername());
        addUser(updatedUser);
    }

}
