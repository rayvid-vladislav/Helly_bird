package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samsung.gamestudio.Config;

public class MovingBackground {
    Texture texture;
    public int speed = 2, texture1X, texture2X;
    public MovingBackground(String pathToTexture) {
        texture1X = 0;
        texture2X = Config.SCR_WIDTH;
        texture = new Texture(pathToTexture);
    }
    public void draw(Batch batch){
        batch.draw(texture, texture1X, 0, Config.SCR_WIDTH, Config.SCR_HEIGHT);
        batch.draw(texture, texture2X, 0, Config.SCR_WIDTH, Config.SCR_HEIGHT);
    }
    public void move() {
        texture1X -= speed;
        texture2X -= speed;
        if (texture1X <= -Config.SCR_WIDTH) {
            texture1X = Config.SCR_WIDTH;
        }
        if (texture2X <= -Config.SCR_WIDTH) {
            texture2X = Config.SCR_WIDTH;
        }
    }
    public void dispose(){
        texture.dispose();
    }
}
