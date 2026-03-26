package com.example.appcursosuveg;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

public class PaymentActivity extends AppCompatActivity {

    private ImageButton backButton;
    private Button payButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        // 1. Inicializar las vistas
        backButton = findViewById(R.id.back_button);
        payButton = findViewById(R.id.button_pay);

        // 2. Configurar el listener para el botón de "Atrás"
        backButton.setOnClickListener(v -> {
            // Cierra la actividad actual para regresar a la anterior (LoginRegistro)
            finish();
        });

        // 3. Configurar el listener para el botón de "Pagar"
        payButton.setOnClickListener(v -> {
            // Navegar a la nueva PayActivity
            Intent intent = new Intent(PaymentActivity.this, PayActivity.class);
            startActivity(intent);
        });
    }
}
