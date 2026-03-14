package com.alke.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de bienvenida.
 * Permite al usuario elegir si quiere crear una cuenta nueva
 * o si ya tiene una y quiere iniciar sesión.
 */
public class LoginSignupActivity extends AppCompatActivity {

    // Botón principal: crear cuenta nueva
    private Button btnCrearCuenta;

    // Botón secundario: ya tengo cuenta (ir al login)
    private Button btnYaTieneCuenta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_signup);

        // Conectamos los botones con sus IDs definidos en el XML
        btnCrearCuenta = findViewById(R.id.btnCrearCuenta);
        btnYaTieneCuenta = findViewById(R.id.btnYaTieneCuenta);

        // Al tocar "Crear nueva cuenta" se va a la pantalla de registro
        btnCrearCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginSignupActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });

        // Al tocar "Ya tengo cuenta" se va a la pantalla de inicio de sesión
        btnYaTieneCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginSignupActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}