package com.tilldawn.View;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.tilldawn.Control.ScoreBoardController;
import com.tilldawn.Model.LocalizationManager;
import com.tilldawn.Model.SaveData.User;
import com.tilldawn.Model.TextKey;

import java.util.List;

public class ScoreBoardView implements Screen {
    private final ScoreBoardController controller;
    private final Stage stage;
    private final Skin skin;
    private final Table mainTable, headerTable, userTable;
    private final Label titleLabel;
    private BitmapFont customFont;
    private Label.LabelStyle customLabelStyle;


    public ScoreBoardView(ScoreBoardController controller, Skin skin) {
        this.controller = controller;
        this.controller.setView(this);
        this.skin = skin;

        customFont = new BitmapFont(Gdx.files.internal("fonts/new.fnt"));
        customLabelStyle = new Label.LabelStyle();
        customLabelStyle.font = customFont;

        this.stage = new Stage(new ScreenViewport());
        this.mainTable = new Table();
        this.headerTable = new Table();
        this.userTable = new Table();
        this.titleLabel = new Label(LocalizationManager.get(TextKey.SCOREBOARD), customLabelStyle);

        Gdx.input.setInputProcessor(stage);
        mainTable.setFillParent(true);
        mainTable.top().padTop(20);

        titleLabel.setFontScale(2);
        mainTable.add(titleLabel).colspan(4).center();
        mainTable.row().padTop(20);

        Table sortTable = new Table();
        addSortButtons(sortTable);
        mainTable.add(sortTable).colspan(4).center();
        mainTable.row().padTop(10);

        Table headerRowTable = new Table();
        addHeaderRow(headerRowTable);
        mainTable.add(headerRowTable).colspan(4).fillX();
        mainTable.row().padTop(10);

        mainTable.add(userTable).colspan(4).fillX();
        stage.addActor(mainTable);

        populateUserList();
    }

    private void addHeaderRow(Table table) {
        table.add(new Label(LocalizationManager.get(TextKey.USERNAME), customLabelStyle)).expandX().pad(10);
        table.add(new Label(LocalizationManager.get(TextKey.SCORE), customLabelStyle)).expandX().pad(10);
        table.add(new Label(LocalizationManager.get(TextKey.KILLS), customLabelStyle)).expandX().pad(10);
        table.add(new Label(LocalizationManager.get(TextKey.SURVIVAL_TIME), customLabelStyle)).expandX().pad(10);
    }

    private void addSortButtons(Table table) {
        TextButton sortByUsername = new TextButton(LocalizationManager.get(TextKey.SORT_USERNAME), skin);
        sortByUsername.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.sortByUsername();
            }
        });

        TextButton sortByScore = new TextButton(LocalizationManager.get(TextKey.SORT_SCORE), skin);
        sortByScore.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.sortByScore();
            }
        });

        TextButton sortByKills = new TextButton(LocalizationManager.get(TextKey.SORT_KILLS), skin);
        sortByKills.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.sortByKills();
            }
        });

        TextButton sortByTime = new TextButton(LocalizationManager.get(TextKey.SORT_TIME), skin);
        sortByTime.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.sortBySurvivalTime();
            }
        });

        table.add(sortByUsername).pad(5);
        table.add(sortByScore).pad(5);
        table.add(sortByKills).pad(5);
        table.add(sortByTime).pad(5);
    }


    public void populateUserList() {
        userTable.clear();
        List<User> users = controller.getTopUsers();
        String currentUsername = controller.getCurrentUsername();

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            Label name = new Label(user.getUsername(), customLabelStyle);
            Label score = new Label(String.valueOf(user.getScore()), customLabelStyle);
            Label kills = new Label(String.valueOf(user.getKillCount()), customLabelStyle);
            Label time = new Label(user.getMostSurvivalTime() + "s", customLabelStyle);

            if (i == 0) name.setColor(Color.MAGENTA);
            else if (i == 1) name.setColor(Color.PINK);
            else if (i == 2) name.setColor(Color.PURPLE);

            if (user.getUsername().equals(currentUsername)) {
                name.setColor(Color.GREEN);
                score.setColor(Color.GREEN);
                kills.setColor(Color.GREEN);
                time.setColor(Color.GREEN);
            }

            userTable.row().pad(5);
            userTable.add(name).expandX();
            userTable.add(score).expandX();
            userTable.add(kills).expandX();
            userTable.add(time).expandX();
        }

        userTable.row().padTop(30);
        TextButton backButton = new TextButton(LocalizationManager.get(TextKey.BACK), skin);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                controller.handleBackButton();
            }
        });
        userTable.add(backButton).colspan(4).center();
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        stage.act(Math.min(delta, 1 / 30f));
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
    }
}
