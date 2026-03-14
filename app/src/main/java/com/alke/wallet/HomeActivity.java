package com.alke.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla principal de la billetera.
 * Muestra el saldo disponible del usuario y sus transacciones recientes.
 * Desde aquí puede enviar o ingresar plata.
 */
public class HomeActivity extends AppCompatActivity {

    // Botón para ir a la pantalla de envío de plata
    private Button btnEnviar;

    // Botón para ir a la pantalla de ingreso de plata
    private Button btnIngresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Conectamos los botones con el XML
        btnEnviar = findViewById(R.id.btnEnviar);
        btnIngresar = findViewById(R.id.btnIngresar);

        // "Enviar plata" abre la pantalla de envío
        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, SendMoneyActivity.class);
                startActivity(intent);
            }
        });

        // "Ingresar plata" abre la pantalla de solicitud
        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, RequestMoneyActivity.class);
                startActivity(intent);
            }
        });
    }
}