package com.alke.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de inicio (Splash).
 * Se muestra por 2 segundos al abrir la app y luego
 * redirige automáticamente a la pantalla de bienvenida.
 */
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Espera 2 segundos y luego abre la pantalla de bienvenida
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Navega a la pantalla de Login/Registro
                Intent intent = new Intent(SplashActivity.this, LoginSignupActivity.class);
                startActivity(intent);

                // Cierra el Splash para que al presionar "atrás" no vuelva a aparecer
                finish();
            }
        }, 2000); // 2000 milisegundos = 2 segundos
    }
}