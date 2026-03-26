package com.example.appcursosuveg; // Asegúrate de que el paquete sea el correcto

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

public class RestablecerPasswordActivity extends AppCompatActivity {

    private EditText etResetEmail;
    private Button btnSendResetLink;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.restablecer_password); // ¡Asegúrate de que este nombre sea correcto!

        // 1. Inicializar las vistas
        etResetEmail = findViewById(R.id.et_reset_email);
        btnSendResetLink = findViewById(R.id.btn_send_reset_link);
        tvBackToLogin = findViewById(R.id.tv_back_to_login);

        // 2. Listener para el botón de envío
        btnSendResetLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendResetLink();
            }
        });

        // 3. Listener para volver al inicio de sesión
        tvBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Opción 1: Simplemente finalizar esta actividad y volver a la anterior (AuthActivity)
                finish();

                // Opción 2 (Si prefieres un Intent explícito):
                // Intent intent = new Intent(ResetPasswordActivity.this, AuthActivity.class);
                // startActivity(intent);
                // finish();
            }
        });
    }

    private void sendResetLink() {
        String email = etResetEmail.getText().toString().trim();

        if (email.isEmpty()) {
            etResetEmail.setError("El correo electrónico es requerido.");
            return;
        }

        // Aquí iría la lógica real para enviar el correo
        // (Por ejemplo, usando Firebase Authentication o una API)

        Toast.makeText(this, "Instrucciones de restablecimiento enviadas a: " + email, Toast.LENGTH_LONG).show();

        // Opcional: Después de un envío exitoso, volver a la pantalla de inicio de sesión
        // finish();
    }
}