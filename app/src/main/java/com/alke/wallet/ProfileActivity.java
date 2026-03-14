package com.alke.wallet;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de perfil del usuario.
 * Muestra los datos personales: nombre, correo, teléfono y contraseña.
 * Cada dato tiene un ícono representativo y una flecha para editarlo.
 */
public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
    }
}