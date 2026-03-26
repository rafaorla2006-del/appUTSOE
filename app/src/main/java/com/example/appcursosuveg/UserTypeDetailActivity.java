package com.example.appcursosuveg;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class UserTypeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_type_detail);

        String userType = getIntent().getStringExtra("userType");

        TextView txt = findViewById(R.id.txtUserType);
        txt.setText("Mostrando cursos para: " + userType);
    }
}
