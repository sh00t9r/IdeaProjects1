package ru.samsa;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.Random;
public class restart_bg implements Screen {
    MyGdxgame myGdxGame;
    back_rt Back_rt;
    Button butt, butt_2;
    pointcounter pointCounter;
    restart_bg (MyGdxgame myGdxGame){
        this.myGdxGame = myGdxGame;
    }



    @Override
    public void show() {
        Back_rt = new back_rt();
        butt = new Button(50, 250, "restart");
        butt_2 = new Button(butt.x+butt.buttonWidth+150, 250, "exit");
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(1, 0, 0, 1);
        if (Gdx.input.justTouched()) {

            Vector3 touch = myGdxGame.camera.unproject(
                new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (butt.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }
            if (butt_2.isHit((int) touch.x, (int) touch.y)){
                Gdx.app.exit();
            }
        }
        myGdxGame.camera.update();
        myGdxGame.batch.begin();
        Back_rt.draw(myGdxGame.batch);
        Back_rt.move();
        butt.draw(myGdxGame.batch);
        butt_2.draw(myGdxGame.batch);
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.end();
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
        butt.dispose();
        butt_2.dispose();

    }
}
