package com.example.appcursosuveg;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class PayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pay_activity);

        Button finishButton = findViewById(R.id.finish_button);

        finishButton.setOnClickListener(v -> {
            // Navegar de vuelta a MainActivity, limpiando las actividades intermedias
            Intent intent = new Intent(PayActivity.this, Mainactivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish(); // Cierra la actividad actual
        });
    }
}
