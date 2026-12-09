package ru.samsung.gamestudio;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.screens.GameScreen;
import ru.samsung.gamestudio.screens.RestartScreen;

public class MyGdxGame extends Game {
	public SpriteBatch batch;
	public OrthographicCamera camera;
	public RestartScreen restartScreen;

	GameScreen gameScreen;

	@Override
	public void create() {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, Config.SCR_WIDTH, Config.SCR_HEIGHT);
		gameScreen = new GameScreen(this);
		setScreen(gameScreen);
		restartScreen = new RestartScreen(this);

	}

	@Override
	public void dispose() {
		gameScreen.dispose();
		batch.dispose();
	}
}
