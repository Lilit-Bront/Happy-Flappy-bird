package com.mygdx.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.MyGdxGame;
import com.mygdx.game.components.MovingBackground;
import com.mygdx.game.components.TextButton;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.mygdx.game.screens.ScreenGame;

public class ScreenRestart implements Screen {
    MyGdxGame myGdxGame;
    TextButton buttonRestart;
    MovingBackground background;
    TextButton buttonExit;
    BitmapFont font;
    Texture texture;
    public int score;


    public ScreenRestart(MyGdxGame myGdxGame, int score) {
        this.myGdxGame = myGdxGame;
        this.score = score;
        buttonExit = new TextButton(700, 400, "Exit");
        buttonRestart = new TextButton(100, 400, "Restart");
        background = new MovingBackground("restart_bg.png", 0);
        font = new BitmapFont();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);

        font.draw(myGdxGame.batch, "GAME OVER", 585, 400);
        font.draw(myGdxGame.batch, "Final Score: " + score, 585, 380);


        myGdxGame.batch.end();


        if (Gdx.input.justTouched()) {
            int touchX = Gdx.input.getX();
            int touchY = Gdx.input.getY();

            if (buttonRestart.isTouched(touchX, Gdx.graphics.getHeight() - touchY)) {
                myGdxGame.setScreen(new ScreenGame(myGdxGame, score));
            } else if (buttonExit.isTouched(touchX, Gdx.graphics.getHeight() - touchY)){
                Gdx.app.exit();
            }
        }
    }

    @Override
    public void show() {}

    @Override
    public void resize(int width, int height) {
        myGdxGame.camera.setToOrtho(false, width, height);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
    }
}