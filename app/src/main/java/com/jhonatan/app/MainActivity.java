package com.jhonatan.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int toques = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout tela = new LinearLayout(this);
        tela.setOrientation(LinearLayout.VERTICAL);
        tela.setGravity(Gravity.CENTER);

        TextView texto = new TextView(this);
        texto.setText("Olá, Jhonatan!");
        texto.setTextSize(28);
        texto.setGravity(Gravity.CENTER);

        Button botao = new Button(this);
        botao.setText("Toque aqui");
        botao.setOnClickListener(v -> {
            toques++;
            texto.setText("Toques: " + toques);
        });

        tela.addView(texto);
        tela.addView(botao);
        setContentView(tela);
    }
}