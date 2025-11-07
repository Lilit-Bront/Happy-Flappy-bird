package com.mygdx.game.screens;

import com.mygdx.game.characters.Bird;
import com.mygdx.game.characters.Tube;
import com.mygdx.game.components.MovingBackground;
import com.mygdx.game.components.PointCounter;
import com.mygdx.game.MyGdxGame;
import com.mygdx.game.screens.ScreenRestart;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.mygdx.game.components.TextButton;


public class ScreenGame implements Screen {
    public SpriteBatch batch;
    MovingBackground background;
    MovingBackground background1;
    Bird bird;
    TextButton buttonMenu;
    Tube[] tubes;
    FitViewport viewport;
    public BitmapFont font;
    PointCounter pointCounter;
    public boolean isGameOver = false;
    public int tubeCount = 3;
    public int score;
    MyGdxGame myGdxGame;

    public ScreenGame(MyGdxGame myGdxGame, int score) {
        this.myGdxGame = myGdxGame;
        this.score = score;
        buttonMenu = new TextButton(1150, 650, "Menu");
        buttonMenu.texture = new Texture("button1_bg.png");
        buttonMenu.buttonWidth = 100;
        buttonMenu.buttonHeight = 40;
    }



    @Override
    public void show() {
        batch = new SpriteBatch();
        background = new MovingBackground("game_bg.png", 1);
        background1 = new MovingBackground("game_bg.png", 2);
        font = new BitmapFont();
        pointCounter = new PointCounter(40, 680);

        Texture[] birdFrames = new Texture[]{
                new Texture("bird0.png"),
                new Texture("bird1.png"),
                new Texture("bird2.png"),
                new Texture("bird1.png")
        };

        bird = new Bird(100, 360, birdFrames);
        viewport = new FitViewport(1280, 720);

        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(0, 0, 200, 100, 500, tubeCount, i);
        }
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.5f, 0.7f, 1.0f, 1);

        if (!isGameOver) {
            if (Gdx.input.justTouched()) {
                bird.flap();
            }

            bird.update();
            background.move();
            for (Tube tube : tubes) {
                tube.move();
            }
            for (Tube tube : tubes) {
                if (tube.x + tube.width < bird.x && !tube.isPassed) {
                    score++;
                    tube.isPassed = true;
                }
            }
            for (Tube tube : tubes) {
                if (tube.isHit(bird)) {
                    isGameOver = true;
                    break;
                }
            }

            if (!bird.isInField()) {
                isGameOver = true;
            }
        }

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        // ВСЯ ОТРИСОВКА
        batch.begin();
        background.draw(batch);

        for (Tube tube : tubes) {
            tube.draw(batch);
        }

        bird.draw(batch);
        pointCounter.draw(batch, score);

        if (isGameOver) {
            font.draw(batch, "GAME OVER!", 530, 400);
            font.draw(batch, "Final Score: " + score, 550, 350);
        } else {
            buttonMenu.draw(batch);
        }

        batch.end();


        if (Gdx.input.justTouched()) {
            int touchX = Gdx.input.getX();
            int touchY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (isGameOver) {
                myGdxGame.setScreen(new ScreenRestart(myGdxGame, score));
            } else if (buttonMenu.isTouched(touchX, touchY)) {
                myGdxGame.setScreen(new ScreenMenu(myGdxGame));
            }
        }
    }


    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        background.dispose();
        bird.dispose();
        font.dispose();
        pointCounter.dispose();
        for (Tube tube : tubes) {
            tube.dispose();
        }
    }
}