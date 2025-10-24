package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.MainMenuController;
import com.tilldawn.Main;
import com.tilldawn.Control.GameController;
import com.tilldawn.Model.GameAssetManager;
import com.tilldawn.Model.GameSettings;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.SaveData.GameSaveData;
import com.tilldawn.Model.SaveData.GameSaveManager;
import com.tilldawn.Model.TextKey;

import java.util.Set;

public class PauseMenuView implements Screen {

    private Stage stage;
    private Table table;
    private final Skin skin;
    private final GameController gameController; // To resume, save, etc.
    private final Screen returnToScreen;// To resume the game
    private BitmapFont customFont;
    private Label.LabelStyle customLabelStyle;


    public PauseMenuView(Skin skin, GameController controller, Screen returnToScreen) {
        this.skin = skin;
        this.gameController = controller;
        this.returnToScreen = returnToScreen;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        table = new Table();
        table.setFillParent(true);
        table.center();

        Label title = new Label(LocalizationManager.get(TextKey.PAUSED), customLabelStyle);
        title.setFontScale(2f);
        table.add(title).padBottom(40).row();

        addMenuButton(LocalizationManager.get(TextKey.RESUME), () -> Main.getMain().setScreen(returnToScreen));

        addMenuButton(LocalizationManager.get(TextKey.SHOW_CHEATS), () -> {
            Dialog cheatDialog = new Dialog(LocalizationManager.get(TextKey.CHEAT_CODES), skin);
            cheatDialog.text(
                LocalizationManager.get(TextKey.PRESS_L) + "\n" +
                    LocalizationManager.get(TextKey.PRESS_Q) + "\n" +
                    LocalizationManager.get(TextKey.PRESS_M) + "\n" +
                    LocalizationManager.get(TextKey.PRESS_T) + "\n" +
                    LocalizationManager.get(TextKey.PRESS_V) + "\n"
            );

            cheatDialog.button("OK"); // Adds an OK button to dismiss
            cheatDialog.show(stage);
        });

        addMenuButton(LocalizationManager.get(TextKey.SHOW_UNLOCKED_ABILITIES), () -> {
            Set<String> abilities = gameController.getPlayerController().getPlayer().getAbilities();
            Dialog abilityDialog = new Dialog(LocalizationManager.get(TextKey.UNLOCKED_ABILITIES), skin);

            // If no abilities unlocked yet
            if (abilities.isEmpty()) {
                Label emptyLabel = new Label(LocalizationManager.get(TextKey.NO_ABILITIES_UNLOCKED), skin);
                emptyLabel.setWrap(true);
                emptyLabel.setAlignment(Align.left);
                abilityDialog.getContentTable().add(emptyLabel).width(300).pad(10).row();
            } else {
                // Build a string from the set
                StringBuilder sb = new StringBuilder();
                for (String ability : abilities) {
                    sb.append("• ").append(ability).append("\n");
                }

                Label abilitiesLabel = new Label(sb.toString(), skin);
                abilitiesLabel.setWrap(true);
                abilitiesLabel.setAlignment(Align.left);

                abilityDialog.getContentTable().add(abilitiesLabel).width(300).pad(10).row();
            }

            abilityDialog.button("OK", true).pad(10);

            abilityDialog.show(stage);
        });

        addMenuButton(LocalizationManager.get(TextKey.TOGGLE_BLACK_WHITE), () -> {
            GameSettings.getInstance().setGrayScaleEnabled(true);
        });

        addMenuButton(LocalizationManager.get(TextKey.GIVE_UP_EXIT), () -> {
            gameController.gameOver();
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new GameOverScreen(Main.getUser().getUsername(),
                Float.toString(gameController.getElapsedTime()), gameController.getPlayerController().getPlayer().getKills(), false));
        });

        addMenuButton(LocalizationManager.get(TextKey.SAVE_EXIT), () -> {
            GameSaveData saveData = gameController.getWorldController().toSaveData(); // ← collect game state
            GameSaveManager.saveGame(saveData);
            Main.getMain().getScreen().dispose();
            Main.getMain().setScreen(new MainMenuView(new MainMenuController(), GameAssetManager.getGameAssetManager().getSkin()));
        });

        stage.addActor(table);
    }

    private void addMenuButton(String text, Runnable onClick) {
        TextButton button = new TextButton(text, skin);
        button.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                onClick.run();
            }
        });
        table.add(button).pad(10).row();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.1f, 1);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}
