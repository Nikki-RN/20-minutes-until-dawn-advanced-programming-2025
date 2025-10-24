package com.tilldawn;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.tilldawn.Control.LoginMenuController;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.GameSettings;
import com.tilldawn.Model.SaveData.User;
import com.tilldawn.View.*;
import com.tilldawn.Model.SaveData.DataBaseManager;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
public class Main extends Game {
    private static Main main;
    private static SpriteBatch batch;
    private static User user;
    private static Music music;
    private static ShaderProgram grayscaleShader;
    private static ShaderProgram defaultShader;
    private static ShapeRenderer shapeRenderer;
    private static ProfileMenuView profileMenuView;
    private static Screen currentScreen;


    @Override
    public void create() {
        DataBaseManager.initializeDatabase();

        main = this;
        batch = new SpriteBatch();

        shapeRenderer = new ShapeRenderer();

        ShaderProgram.pedantic = false;
        grayscaleShader = new ShaderProgram(
            Gdx.files.internal("shaders/grayscale.vert"),
            Gdx.files.internal("shaders/grayscale.frag")
        );

        if (!grayscaleShader.isCompiled()) {
            throw new GdxRuntimeException("Grayscale Shader Compile Error: " + grayscaleShader.getLog());
        }

        defaultShader = null;

        setCustomCursor();

        getMain().setScreen(new LoginMenuView(new LoginMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
        if (grayscaleShader != null) grayscaleShader.dispose();
    }

    public static Main getMain() {
        return main;
    }

    public static void setMain(Main main) {
        Main.main = main;
    }

    public static SpriteBatch getBatch() {
        if (GameSettings.getInstance().isGrayScaleEnabled()) {
            batch.setShader(grayscaleShader);
        } else {
            batch.setShader(defaultShader);
        }
        return batch;
    }

    public static User getUser() {
        return user;
    }

    public static void setUser(User user) {
        Main.user = user;
    }

    public void setMusic(String trackName) {
        if (music != null) {
            music.stop();
            music.dispose();
        }

        String path = trackName.equals("Track 1") ? "Songs/1.mp3" : "Songs/2.mp3";
        music = Gdx.audio.newMusic(Gdx.files.internal(path));
        music.setLooping(true);
        music.setVolume(GameSettings.getInstance().volume);
        music.play();
    }

    public void updateVolume() {
        if (music != null) {
            music.setVolume(GameSettings.getInstance().volume);
        }
    }

    private void setCustomCursor() {
        Pixmap cursorPixmap = new Pixmap(Gdx.files.internal("T_CursorSprite.png"));
        Cursor customCursor = Gdx.graphics.newCursor(cursorPixmap, 0, 0);
        Gdx.graphics.setCursor(customCursor);
        cursorPixmap.dispose();
    }

    public static ShapeRenderer getShapeRenderer() {
        return shapeRenderer;
    }

    public static void setProfileMenuView(ProfileMenuView view) {
        profileMenuView = view;
    }

    @Override
    public void setScreen(Screen screen) {
        super.setScreen(screen);
        currentScreen = screen;
    }


}
