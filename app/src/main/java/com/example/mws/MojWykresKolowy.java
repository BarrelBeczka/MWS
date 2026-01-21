package com.example.mws;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

// Własny widok (Custom View) służący do rysowania wykresu
public class MojWykresKolowy extends View {

    private Paint pedzel;

    public MojWykresKolowy(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        inicjuj();
    }

    // Inicjalizacja narzędzi malarskich
    private void inicjuj() {
        pedzel = new Paint();
        pedzel.setColor(Color.parseColor("#009688")); // Kolor morski (Teal)
        pedzel.setStyle(Paint.Style.FILL); // Styl wypełnienia
        pedzel.setAntiAlias(true); // Wygładzanie krawędzi
    }

    // Metoda odpowiedzialna za rysowanie na ekranie
    @Override
    protected void onDraw(Canvas plotno) {
        super.onDraw(plotno);
        
        // Obliczanie środka widoku
        float srodekX = getWidth() / 2f;
        float srodekY = getHeight() / 2f;
        // Obliczanie promienia koła (80% mniejszej krawędzi)
        float promien = Math.min(srodekX, srodekY) * 0.8f;

        // Rysowanie koła na płótnie (wersja beta wykresu)
        plotno.drawCircle(srodekX, srodekY, promien, pedzel);
    }
}
