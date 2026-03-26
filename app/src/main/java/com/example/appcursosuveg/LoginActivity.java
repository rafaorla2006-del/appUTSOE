package com.example.appcursosuveg;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    // Declaración de Variables
    private ImageButton btnGoogleLogin;
    private ImageButton btnFacebookLogin;
    private ImageButton btnAppleLogin;

    private Button btnMainAction;
    private TextView tvForgotPassword;
    private TextView tvSwitchAuth; // Para el enlace "Crear Cuenta" / "Iniciar Sesión"

    // La variable indica el estado actual: TRUE = Registro, FALSE = Login
    private boolean isSignUpMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        btnMainAction = findViewById(R.id.action_button);

        // 2. Asignar el Listener de Acción Principal (Login/Registro)
        if (btnMainAction != null) {
            btnMainAction.setOnClickListener(v -> {

                    Toast.makeText(LoginActivity.this, "Credenciales correctas. Navegando...", Toast.LENGTH_SHORT).show();

                    // *** 🔑 LÍNEA DE NAVEGACIÓN A MAINACTIVITY 🔑 ***
                    startActivity(new Intent(LoginActivity.this, Mainactivity.class));

                    // Cierra LoginActivity
                    finish();
            });
        }
    }
}