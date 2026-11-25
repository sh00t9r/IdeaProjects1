package ru.samsa;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class life_counter {
    int x, y;
    BitmapFont font;

    life_counter(int x, int y) {
        this.x = x;
        this.y = y;

        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
    }

    void draw(Batch batch, int countOflifes) {
        font.draw(batch, "Life left: " + countOflifes, x, y);
    }

    void dispose() {
        font.dispose();
    }
}

