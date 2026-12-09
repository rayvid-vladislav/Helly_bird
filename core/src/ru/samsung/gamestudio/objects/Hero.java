package ru.samsung.gamestudio.objects;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Circle;

import ru.samsung.gamestudio.Config;

public class Hero {
    public Circle bounds;
    public final float x;
    public float y;
    public float velocityY;
    public int frameCounter = 0;
    public Texture[] framesArray;
    public float stateTime;

    public Hero(float x, float y) {
        this.x = x;
        this.y = y;
        this.velocityY = 0;
        this.stateTime = 0;
        framesArray = new Texture[]{
                new Texture("Hero/hero1.png"),
                new Texture("Hero/hero2.png"),
                new Texture("Hero/hero3.png"),
                new Texture("Hero/hero4.png")
        };
        bounds = new Circle(x + 150, y + 140, 50);
    }

    public void update(float delta) {
        velocityY -= Config.ACCELERATION_OF_GRAVITY * delta;
        y += velocityY * delta;
        stateTime += delta;
        bounds.setPosition(x + 150, y + 150);
    }

    public void fly() {
        velocityY = Config.JUMP_POWER;
    }

    public void draw(Batch batch) {
        int frameIndex = (int)(stateTime / 0.2f) % framesArray.length;
        batch.draw(framesArray[frameIndex], x, y, 300, 300);
    }

    public void dispose() {
        for (Texture frame : framesArray) {
            frame.dispose();
        }
    }
}