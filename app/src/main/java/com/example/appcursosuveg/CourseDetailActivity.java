package com.example.appcursosuveg;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
// Imports estándar
import android.content.Intent;
import android.net.Uri;
import android.view.View; // ¡Añadido!
import android.widget.Button; // ¡Añadido!
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;
import java.text.DecimalFormat; // Necesario para el formato de precio

public class CourseDetailActivity extends AppCompatActivity {

    private TextView detailTitle, detailOwner, detailStars, detailPrice;
    private VideoView detailVideoView;
    private TextView detailDescription;
    private Button enrollButton;
    private CourseDomain currentCourse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_masinformacion); // Usando el nombre de tu layout

        initViews();

        if (getIntent().hasExtra("course")) { // <--- CLAVE CORREGIDA
            // Guardamos el curso en currentCourse para usarlo en el botón.
            currentCourse = (CourseDomain) getIntent().getSerializableExtra("course"); // <--- CLAVE CORREGIDA

            if (currentCourse != null) {
                populateViews(currentCourse);

                // 🚨 LLAMADA CORRECTA: Activamos el botón aquí, después de obtener el curso.
                setupEnrollButton(currentCourse);
            }
        }
    }

    private void initViews() {
        detailTitle = findViewById(R.id.detailTitleTxt);
        detailOwner = findViewById(R.id.detailOwnerTxt);
        detailStars = findViewById(R.id.detailStarsTxt);
        detailPrice = findViewById(R.id.detailPriceTxt); // Inicializado aquí
        detailVideoView = findViewById(R.id.detailVideoView);
        detailDescription = findViewById(R.id.detailDescriptionTxt);
        enrollButton = findViewById(R.id.enrollButton); // Inicializado aquí
    }

    private void populateViews(CourseDomain course) {
        // Establecer el título
        detailTitle.setText(course.getTitle());

        // Establecer el instructor
        detailOwner.setText("Instructor: " + course.getOwner());

        // 🚨 CORRECCIÓN: Separar precio y estrellas (usando IDs del layout optimizado)
        // Estrellas
        detailStars.setText(String.format("%.1f", course.getStar()));

        // Precio (Usamos un formato para que se vea bien)
        DecimalFormat formatter = new DecimalFormat("###,###,##0.00");
        detailPrice.setText("$" + formatter.format(course.getPrice()));


        // 🚨 CORRECCIÓN: Solo reproducir el video usando el campo correcto
        playCourseVideo(course.getVideoPath());

        // Establecer la descripción
        detailDescription.setText(course.getDescription());

        // El código que usa Glide para la imagen (que no está en la vista) fue eliminado.
    }

    // ----------------------------------------------------------------------
    // MÉTODOS DE LA CLASE
    // ----------------------------------------------------------------------

    private void setupEnrollButton(CourseDomain course) {
        // 🚨 CORRECCIÓN DE SINTAXIS: Usando la clase anónima (para evitar errores de Lambda)
        enrollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CourseDetailActivity.this, LoginRegistro.class);
                intent.putExtra("course", course); // <-- CLAVE CORREGIDA
                startActivity(intent);
            }
        });
    }

    private void playCourseVideo(String videoFileName) {
        // ... (Tu código de VideoView es correcto aquí) ...
        int videoResourceId = getResources().getIdentifier(
                videoFileName,
                "raw",
                getPackageName()
        );

        if (videoResourceId != 0) {
            String path = "android.resource://" + getPackageName() + "/" + videoResourceId;
            Uri uri = Uri.parse(path);

            MediaController mediaController = new MediaController(this);
            detailVideoView.setMediaController(mediaController);
            mediaController.setAnchorView(detailVideoView);

            detailVideoView.setVideoURI(uri);
            detailVideoView.start();
        }
    }
}