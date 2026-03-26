package com.example.appcursosuveg;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageButton;
import android.widget.Toast;
import android.widget.EditText; // Necesario para campos de texto de registro

public class RegistroActivity extends AppCompatActivity {

    // Declaración de variables para botones sociales (ImageButton)
    private ImageButton btnGoogleLogin;
    private ImageButton btnFacebookLogin;
    private ImageButton btnAppleLogin;

    // Declaración de variables para el formulario principal
    private Button btnRegistroMain;    // El botón principal que dice "Registrarse"
    private TextView tvSwitchLogin;    // El enlace para volver a Login ("¿Ya tienes cuenta? Iniciar Sesión")

    // (Añadir aquí las variables EditText para Nombre, Email, Contraseña, etc.)
    // private EditText etEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro); // Layout del formulario de registro

        btnRegistroMain = findViewById(R.id.btn_registro_main);
        if (btnRegistroMain != null) {
            btnRegistroMain.setOnClickListener(v -> {

                // Aquí iría la lógica de validación de campos.
                Toast.makeText(RegistroActivity.this, "Registro Exitoso.", Toast.LENGTH_SHORT).show();

                // *** 🔑 LÍNEA DE NAVEGACIÓN A MAINACTIVITY 🔑 ***
                startActivity(new Intent(RegistroActivity.this, Mainactivity.class));

                // Cierra la Activity de Registro para que el usuario no pueda volver con el botón Atrás.
                finish();
            });
        }
    }
}