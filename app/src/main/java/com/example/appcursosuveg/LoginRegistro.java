package com.example.appcursosuveg;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class LoginRegistro extends AppCompatActivity {

    // Variables para las vistas
    TabLayout tabLayout;
    LinearLayout registerForm, loginForm;
    Button actionButton;

    // Variables para los campos de texto
    EditText registerUser, registerEmail, registerPassword;
    EditText loginUserOrEmail, loginPassword;

    // Variables de Firebase
    FirebaseDatabase database;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // --- INICIALIZACIÓN DE VISTAS (Vinculación con IDs del XML) ---
        tabLayout = findViewById(R.id.tab_layout);
        // Nota: En tu XML los IDs de los contenedores son register_form y login_form
        registerForm = findViewById(R.id.register_form);
        loginForm = findViewById(R.id.login_form);
        actionButton = findViewById(R.id.action_button);

        // --- VINCULAR CAMPOS DE TEXTO (REGISTRO) ---
        // IDs tomados de tu activity_login.xml
        registerUser = findViewById(R.id.register_user);
        registerEmail = findViewById(R.id.register_email);
        registerPassword = findViewById(R.id.register_password);

        // --- VINCULAR CAMPOS DE TEXTO (LOGIN) ---
        // IDs tomados de tu activity_login.xml
        // Usamos login_email como campo principal para el usuario
        loginUserOrEmail = findViewById(R.id.login_email);
        loginPassword = findViewById(R.id.login_password);

        // --- LÓGICA DEL BOTÓN PRINCIPAL ---
        actionButton.setOnClickListener(v -> {
            int selectedTabPosition = tabLayout.getSelectedTabPosition();

            if (selectedTabPosition == 1) {
                // --- ESTAMOS EN LA PESTAÑA "REGISTRARSE" ---
                if (validateSignUpFields()) {
                    registrarUsuario();
                }
            } else {
                // --- ESTAMOS EN LA PESTAÑA "INICIAR SESIÓN" ---
                if (validateLoginFields()) {
                    iniciarSesionUsuario();
                }
            }
        });

        // --- LÓGICA DEL TABLAYOUT (CAMBIO DE PESTAÑAS) ---
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    // Muestra Login
                    loginForm.setVisibility(View.VISIBLE);
                    registerForm.setVisibility(View.GONE);
                    actionButton.setText("Iniciar Sesión");
                } else {
                    // Muestra Registro
                    loginForm.setVisibility(View.GONE);
                    registerForm.setVisibility(View.VISIBLE);
                    actionButton.setText("Registrarse");
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) { }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });

        // Seleccionar "Registrarse" por defecto al iniciar (Posición 1)
        TabLayout.Tab tab = tabLayout.getTabAt(1);
        if (tab != null) {
            tab.select();
        }
    }

    // =========================================================================
    // MÉTODOS DE REGISTRO
    // =========================================================================

    private void registrarUsuario() {
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("users");

        // Obtener valores de los EditText
        String username = registerUser.getText().toString().trim();
        String email = registerEmail.getText().toString().trim();
        String password = registerPassword.getText().toString().trim();
        // Usamos el username también como nombre ya que el XML no tiene campo 'Nombre' separado
        String name = username;

        // Crear objeto HelperClass y guardar en Firebase
        HelperClass helperClass = new HelperClass(name, email, username, password);

        // Guardar usando el username como llave única
        reference.child(username).setValue(helperClass);

        Toast.makeText(this, "¡Registro Exitoso!", Toast.LENGTH_SHORT).show();

        // Cambiar automáticamente a la pestaña de Login
        TabLayout.Tab loginTab = tabLayout.getTabAt(0);
        if (loginTab != null) {
            loginTab.select();
        }
    }

    private Boolean validateSignUpFields() {
        String valUser = registerUser.getText().toString();
        String valEmail = registerEmail.getText().toString();
        String valPass = registerPassword.getText().toString();

        if (valUser.isEmpty() || valEmail.isEmpty() || valPass.isEmpty()) {
            Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    // =========================================================================
    // MÉTODOS DE INICIO DE SESIÓN
    // =========================================================================

    private void iniciarSesionUsuario() {
        // En tu XML el campo es 'login_email', pero la lógica del PDF usa Username.
        // El usuario deberá ingresar su USUARIO aquí.
        String userUsername = loginUserOrEmail.getText().toString().trim();
        String userPassword = loginPassword.getText().toString().trim();

        DatabaseReference reference = FirebaseDatabase.getInstance().getReference("users");

        // Buscamos por el nodo "username"
        Query checkUserDatabase = reference.orderByChild("username").equalTo(userUsername);

        checkUserDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    loginUserOrEmail.setError(null);

                    // Obtener contraseña de la base de datos
                    String passwordFromDB = snapshot.child(userUsername).child("password").getValue(String.class);

                    if (passwordFromDB.equals(userPassword)) {
                        loginUserOrEmail.setError(null);

                        // Obtener datos del usuario
                        String nameFromDB = snapshot.child(userUsername).child("name").getValue(String.class);
                        String emailFromDB = snapshot.child(userUsername).child("email").getValue(String.class);
                        String usernameFromDB = snapshot.child(userUsername).child("username").getValue(String.class);

                        Toast.makeText(LoginRegistro.this, "Acceso Correcto", Toast.LENGTH_SHORT).show();

                        // Navegar a Mainactivity
                        Intent intent = new Intent(LoginRegistro.this, PaymentActivity.class);
                        intent.putExtra("name", nameFromDB);
                        intent.putExtra("email", emailFromDB);
                        intent.putExtra("username", usernameFromDB);

                        startActivity(intent);
                        finish();

                    } else {
                        loginPassword.setError("Credenciales incorrectas");
                        loginPassword.requestFocus();
                    }
                } else {
                    loginUserOrEmail.setError("El usuario no existe");
                    loginUserOrEmail.requestFocus();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(LoginRegistro.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private Boolean validateLoginFields() {
        String valUser = loginUserOrEmail.getText().toString();
        String valPass = loginPassword.getText().toString();

        if (valUser.isEmpty()) {
            loginUserOrEmail.setError("El usuario es requerido");
            return false;
        } else if (valPass.isEmpty()) {
            loginPassword.setError("La contraseña es requerida");
            return false;
        } else {
            loginUserOrEmail.setError(null);
            loginPassword.setError(null);
            return true;
        }
    }
}