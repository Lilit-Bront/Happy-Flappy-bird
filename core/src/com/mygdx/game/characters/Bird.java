package com.mygdx.game.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Bird {
    public float x, y;
    public float velocity = 0;
    public float gravity = 0.8f;
    public float jumpStrength = 10;
    public int frameCounter;
    public int birdWidth = 50;
    public int birdHeight = 50;
    public int animationDelay = 0;
    Texture[] framesArray;

    public Bird(float x, float y, Texture[] framesArray) {
        this.x = x;
        this.y = y;
        this.framesArray = framesArray;
    }

    public void update() {
        velocity -= gravity;
        y += velocity;

        if (y < 0) {
            y = 0;
            velocity = 0;
        }
        if (y > 665) {
            y = 665;
            velocity = 0;
        }
    }

    public void flap() {
        velocity = jumpStrength;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(framesArray[frameCounter], x, y, birdWidth, birdHeight);

        animationDelay++;
        if (animationDelay >= 9) {
            frameCounter++;
            if (frameCounter >= framesArray.length) {
                frameCounter = 0;
            }
            animationDelay = 0;
        }
    }

    public boolean isInField() {
        return y >= 0 && y <= 720;
    }

    public void dispose() {
        for(Texture texture : framesArray) {
            texture.dispose();
        }
    }
}