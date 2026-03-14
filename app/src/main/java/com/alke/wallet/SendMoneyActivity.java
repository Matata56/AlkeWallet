package com.alke.wallet;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla para ingresar plata a otro usuario.
 * Muestra los datos del destinatario, un campo para el monto
 * y otro para agregar una nota a la transferencia.
 * El campo de monto tiene borde celeste.
 */
public class SendMoneyActivity extends AppCompatActivity {

    // Flecha para volver a la pantalla anterior
    private ImageView ivBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_money);

        // Conectamos la flecha con el XML
        ivBack = findViewById(R.id.ivBack);

        // Al tocar la flecha, cierra esta pantalla y vuelve al inicio
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}