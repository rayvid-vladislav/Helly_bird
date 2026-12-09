package ru.samsung.gamestudio.objects;

import static com.badlogic.gdx.math.MathUtils.random;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

import ru.samsung.gamestudio.Config;

public class Tube {
    public Rectangle boundsDownTube, boundsUpperTube;
    public Texture textureUpperTube;
    public Texture textureDownTube;
    public int gap_height = 400;
    public boolean isPointReceived;
    int downTubeY = MathUtils.random(30, Config.SCR_HEIGHT - gap_height - 30), upperTubeY = downTubeY + gap_height;
    int x, width = 200, height = 700, distanceBetweenTubes, speed = 10;
    public Tube(int tubeCount, int tubeIdx) {
        distanceBetweenTubes = (Config.SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + Config.SCR_WIDTH;
        textureUpperTube = new Texture("Tubes/Fire_tube.png");
        textureDownTube = new Texture("Tubes/Lava_tube.png");
        boundsDownTube = new Rectangle(x, 0, width, downTubeY);
        boundsUpperTube = new Rectangle(x, upperTubeY, width, height);
    }
    public void move() {
        x -= speed;
        if (x < -width) {
            x = Config.SCR_WIDTH + distanceBetweenTubes;
            downTubeY = MathUtils.random(30, Config.SCR_HEIGHT - gap_height - 30);
            upperTubeY = downTubeY + gap_height;
            isPointReceived = false;
        }
        boundsDownTube.set(x, 0, width - 30, downTubeY);
        boundsUpperTube.set(x, upperTubeY, width - 30, height);
    }
    public void draw(Batch batch) {
        batch.draw(textureDownTube, x, 0, width, downTubeY);
        batch.draw(textureUpperTube, x, upperTubeY, width, Config.SCR_HEIGHT - upperTubeY);
    }
    public void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
    public boolean needAddPoint(Hero hero) {
        return hero.x > x + width / 2f && !isPointReceived;
    }
    public void setPointReceived() {
        isPointReceived = true;
    }
}