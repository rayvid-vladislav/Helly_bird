package ru.samsung.gamestudio.screens;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.Config;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.objects.Hero;
import ru.samsung.gamestudio.objects.MovingBackground;
import ru.samsung.gamestudio.objects.Tube;
import ru.samsung.gamestudio.utils.PointCounter;
import com.badlogic.gdx.Screen;

public class GameScreen implements Screen {
    PointCounter pointCounter;
    MyGdxGame myGdxGame;
    Hero hero;
    MovingBackground movingBackground;
    public int tubeCount = 3, gamePoints;
    public Tube[] tubes;
    ShapeRenderer shapeRenderer;
    boolean debugMode = false;
    public GameScreen(MyGdxGame myGdxGame) {
        shapeRenderer = new ShapeRenderer();
        this.myGdxGame = myGdxGame;
        hero = new Hero(0, Config.SCR_HEIGHT / 2f);
        initTubes();
        pointCounter = new PointCounter(Config.SCR_WIDTH - Config.POINT_COUNTER_MARGIN_RIGHT, Config.SCR_HEIGHT - Config.POINT_COUNTER_MARGIN_TOP);
        movingBackground = new MovingBackground("Background.jpg");
    }
    @Override
    public void show() {
        gamePoints = 0;

    }
    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        if (Gdx.input.justTouched()) {
            hero.fly();
            System.out.println("Just touched");
        }
        if (isGameOver()) {
            myGdxGame.restartScreen.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.restartScreen);
        }
        for(Tube tube : tubes){
            if (!isGameOver() && tube.needAddPoint(hero)) {
                gamePoints += 1;
                System.out.println(gamePoints);
                tube.setPointReceived();
            }
        }
        for (Tube tube : tubes) tube.move();
        hero.update(delta);
        movingBackground.move();
        myGdxGame.batch.begin();
        movingBackground.draw(myGdxGame.batch);
        for (Tube tube : tubes) tube.draw(myGdxGame.batch);
        hero.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);
        myGdxGame.batch.end();
        if (debugMode) {
            shapeRenderer.setProjectionMatrix(myGdxGame.camera.combined);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(0, 1, 0, 1);
            shapeRenderer.circle(hero.bounds.x, hero.bounds.y, hero.bounds.radius);
            shapeRenderer.setColor(1, 0, 0, 1);
            for (Tube tube : tubes) {
                shapeRenderer.rect(tube.boundsDownTube.x, tube.boundsDownTube.y,
                        tube.boundsDownTube.width, tube.boundsDownTube.height);
                shapeRenderer.rect(tube.boundsUpperTube.x, tube.boundsUpperTube.y,
                        tube.boundsUpperTube.width, tube.boundsUpperTube.height);
            }
            shapeRenderer.end();
        }
        if (isGameOver()) {
            myGdxGame.setScreen(myGdxGame.restartScreen);
        }
    }
    public boolean isGameOver(){
        if (hero.bounds.y - hero.bounds.radius <= 0 || hero.bounds.y + hero.bounds.radius >= Config.SCR_HEIGHT) {
            System.out.println("hit");
            return true;
        }
        for (Tube tube : tubes){
            if (Intersector.overlaps(hero.bounds, tube.boundsDownTube) || Intersector.overlaps(hero.bounds, tube.boundsUpperTube)) {
                System.out.println("hit");
                return true;
            }
        }
        return false;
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
        hero.dispose();
        for (Tube tube : tubes) {
            tube.dispose();
        }
        pointCounter.dispose();
        movingBackground.dispose();
    }
    public void initTubes() {
        tubes = new Tube[tubeCount];

        for (int i = 0; i < tubeCount; i ++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }
}
