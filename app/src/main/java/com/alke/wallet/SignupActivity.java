package com.alke.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de registro.
 * El usuario completa sus datos para crear una cuenta nueva.
 * Tiene 5 campos: nombre, apellido, correo, contraseña y confirmar contraseña.
 * Al registrarse exitosamente, redirige al inicio de sesión.
 */
public class SignupActivity extends AppCompatActivity {

    // Botón principal para completar el registro
    private Button btnSignup;

    // Botón secundario para volver al login si ya tiene cuenta
    private Button btnYaTengo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Conectamos los botones con el XML
        btnSignup = findViewById(R.id.btnSignup);
        btnYaTengo = findViewById(R.id.btnYaTengo);

        // Al registrarse, redirige al inicio de sesión
        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);

                // Cierra el registro para no volver atrás
                finish();
            }
        });

        // Si ya tiene cuenta, va directamente al inicio de sesión
        btnYaTengo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}