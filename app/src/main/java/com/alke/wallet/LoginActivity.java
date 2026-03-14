package com.alke.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de inicio de sesión.
 * El usuario ingresa su correo y contraseña para acceder a la app.
 * Al presionar "Ingresar" se simula el acceso y se redirige al inicio.
 */
public class LoginActivity extends AppCompatActivity {

    // Botón principal para iniciar sesión
    private Button btnLogin;

    // Botón secundario para ir a crear una cuenta nueva
    private Button btnCrearCuenta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Conectamos los botones con el XML
        btnLogin = findViewById(R.id.btnLogin);
        btnCrearCuenta = findViewById(R.id.btnCrearCuenta);

        // Al presionar "Ingresar" simula el login y va al inicio
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                startActivity(intent);

                // Se cierra el Login para que no pueda volver con el botón atrás
                finish();
            }
        });

        // Al presionar "Crear una cuenta nueva" va al registro
        btnCrearCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });
    }
}