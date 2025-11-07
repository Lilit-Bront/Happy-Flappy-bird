package com.mygdx.game.screens;

import com.mygdx.game.characters.Bird;
import com.mygdx.game.characters.Tube;
import com.mygdx.game.components.MovingBackground;
import com.mygdx.game.components.PointCounter;
import com.mygdx.game.MyGdxGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.mygdx.game.components.TextButton;

public class ScreenMenu implements Screen{

    MyGdxGame myGdxGame;
    TextButton buttonStart;
    TextButton buttonMenu;
    TextButton buttonExit;
    MovingBackground background;
    Texture texture;
    public int score;

    public ScreenMenu(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        buttonStart = new TextButton(100, 400, "Start");
        buttonExit = new TextButton(700, 400, "Exit");
        buttonMenu = new TextButton(800, 500, "Exit");
        buttonMenu.font.getData().setScale(1f);
        background = new MovingBackground("restart_bg.png", 0);
    }

    @Override
    public void show() {}


    @Override
    public void render(float delta) {
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        buttonStart.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);
        myGdxGame.batch.end();

        if (Gdx.input.justTouched()) {
            int touchX = Gdx.input.getX();
            int touchY = Gdx.input.getY();

            if (buttonStart.isTouched(touchX, Gdx.graphics.getHeight() - touchY)) {
                myGdxGame.setScreen(new ScreenGame(myGdxGame, score));
            } else if (buttonExit.isTouched(touchX, Gdx.graphics.getHeight() - touchY)){
                Gdx.app.exit();
            }
        }
    }


    @Override
    public void resize(int width, int height) {}


    @Override
    public void pause() {}


    @Override
    public void resume() {}


    @Override
    public void hide() {}


    @Override
    public void dispose() {
        background.dispose();
        buttonStart.dispose();
        buttonExit.dispose();
    }

}
