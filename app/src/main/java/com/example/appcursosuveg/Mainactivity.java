package com.example.appcursosuveg;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Mainactivity extends AppCompatActivity implements
        CourseAdapter.OnItemClickListener,
        UserTypeAdapter.OnUserTypeItemClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initCourseRecycler();
        initUserTypeRecycler();
    }

    private void initCourseRecycler() {
        ArrayList<CourseDomain> itemsArrayList = new ArrayList<>();

        itemsArrayList.add(new CourseDomain("Aprende Frances", "Luis Torres", 700, 4.6, "frances", "¡Desbloquea las puertas de la cultura y los negocios internacionales! Sumérgete en el idioma del amor y la diplomacia con nuestro curso completo de francés. Aprende desde los conceptos básicos hasta conversaciones fluidas y prepárate para viajar, estudiar o trabajar en un entorno francófono.", "intro_frances"));
        itemsArrayList.add(new CourseDomain("Ciberseguridad", "Mayra Valencia", 5600, 4.0, "curso_ciberseguridad", "En el mundo digital, la defensa es tu mejor activo. Este curso te proporcionará las habilidades fundamentales para proteger sistemas, redes y datos contra ciberataques. Explorarás temas como hacking ético, criptografía y seguridad en la nube para convertirte en un guardián digital.", "intro_ciber"));
        itemsArrayList.add(new CourseDomain("Bases de Datos Aplicadas", "José Razo", 1000, 4.7, "pic3", "El corazón de toda aplicación moderna es su base de datos. Con este curso, dominarás el diseño, implementación y gestión de bases de datos relacionales y NoSQL. Aprenderás a optimizar consultas y a garantizar la integridad de los datos para construir aplicaciones robustas y escalables.", "intro_database"));
        itemsArrayList.add(new CourseDomain("Ingles Basico", "José Razo", 600, 4.7, "ingles", "Tu primer paso hacia la comunicación global. Este curso de inglés básico está diseñado para llevarte de cero a un nivel de conversación funcional. Aprenderás vocabulario esencial, gramática y frases comunes para desenvolverte en situaciones cotidianas y empezar tu viaje bilingüe.", "intro_ingles"));

        RecyclerView recyclerViewCourses = findViewById(R.id.view);
        recyclerViewCourses.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        CourseAdapter adapterCourses = new CourseAdapter(itemsArrayList, this);
        recyclerViewCourses.setAdapter(adapterCourses);
    }

    private void initUserTypeRecycler() {
        RecyclerView recyclerViewUserTypes = findViewById(R.id.rvCarruselUsuarios);
        recyclerViewUserTypes.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        ArrayList<UserTypeDomain> list = new ArrayList<>();
        list.add(new UserTypeDomain("Estudiantes", "Cursos para estudiantes", "ic_alumno"));
        list.add(new UserTypeDomain("Docentes", "Cursos para docentes", "ic_docente"));
        list.add(new UserTypeDomain("Operativo", "Cursos para personal operativo", "ic_operativo"));
        list.add(new UserTypeDomain("Administrativos", "Cursos para administrativos", "ic_administrador"));
        list.add(new UserTypeDomain("Institucional", "Cursos institucionales", "ic_handyman"));

        UserTypeAdapter adapterUserTypes = new UserTypeAdapter(list, this);
        recyclerViewUserTypes.setAdapter(adapterUserTypes);
    }

    @Override
    public void onItemClick(CourseDomain item) {
        Intent intent = new Intent(Mainactivity.this, CourseDetailActivity.class);
        intent.putExtra("course", item);
        startActivity(intent);
    }

    @Override
    public void onUserTypeItemClick(UserTypeDomain item) {
        Intent intent;
        switch (item.getTitle()) {
            case "Estudiantes":
                intent = new Intent(this, EstudiantesActivity.class);
                break;
            case "Docentes":
                intent = new Intent(this, DocentesActivity.class);
                break;
            case "Operativo":
                intent = new Intent(this, OperativoActivity.class);
                break;
            case "Administrativos":
                intent = new Intent(this, AdministrativosActivity.class);
                break;
            case "Institucional":
                intent = new Intent(this, InstitucionalActivity.class);
                break;
            default:
                return;
        }
        startActivity(intent);
    }
}