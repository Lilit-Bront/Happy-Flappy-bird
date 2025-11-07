package com.mygdx.game.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.Random;

public class Tube {
    public float x, gapY, gapHeight, width, height;
    public float distanceBetweenTubes;
    float speed = 3f;
    Texture textureUpperTube;
    Texture textureDownTube;
    Random random;
    int padding = 100;
    int SCR_WIDTH = 1280;
    int SCR_HEIGHT = 720;
    public boolean isPassed = false;

    public Tube(float x, float gapY, float gapHeight, float width, float height, int tubeCount, int tubeIdx) {
        random = new Random();

        int maxGapY = (int)(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        this.gapY = gapHeight / 2 + padding + random.nextInt(maxGapY);

        this.distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        this.x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tube_flipped.png");
        textureDownTube = new Texture("tube.png");
        this.gapHeight = gapHeight;
        this.width = width;
        this.height = height;
    }

    public boolean isHit(Bird bird) {
        if (bird.y <= gapY - gapHeight / 2 &&
                bird.x + bird.birdWidth >= x &&
                bird.x <= x + width)
            return true;

        if (bird.y + bird.birdHeight >= gapY + gapHeight / 2 &&
                bird.x + bird.birdWidth >= x &&
                bird.x <= x + width)
            return true;

        return false;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            x = SCR_WIDTH + distanceBetweenTubes;
            int maxGapY = (int)(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
            gapY = gapHeight / 2 + padding + random.nextInt(maxGapY);
            isPassed = false;
        }
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}