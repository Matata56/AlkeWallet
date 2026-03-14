package com.alke.wallet;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla para enviar plata a otro usuario.
 * Similar a SendMoneyActivity, pero muestra la inicial del
 * destinatario en lugar de una foto y el borde del campo es verde.
 */
public class RequestMoneyActivity extends AppCompatActivity {

    // Flecha para volver a la pantalla anterior
    private ImageView ivBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_money);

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