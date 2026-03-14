package com.alke.wallet;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de inicio cuando el usuario aún no tiene transacciones.
 * Muestra un mensaje indicando que todavía no hay movimientos
 * y los mismos botones para empezar a operar.
 */
public class HomeEmptyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_empty);
    }
}