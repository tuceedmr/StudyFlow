package com.example.studyflow.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.studyflow.R;
import com.example.studyflow.database.DatabaseHelper;
import com.example.studyflow.models.Course;

public class AddCourseActivity extends AppCompatActivity {

    private EditText etCourseName, etCourseDay, etCourseTime;
    private Button btnSave, btnSaveNew;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);

        db = new DatabaseHelper(this);

        etCourseName = findViewById(R.id.etCourseName);
        etCourseDay = findViewById(R.id.etCourseDay);
        etCourseTime = findViewById(R.id.etCourseTime);
        btnSave = findViewById(R.id.btnSave);
        btnSaveNew = findViewById(R.id.btnSaveNew);

        // 🔹 Kaydet ve çık
        btnSave.setOnClickListener(v -> {
            saveCourse();
            finish(); // ProgramActivity'ye geri dön
        });

        // 🔹 Kaydet ve yeni ders ekle
        btnSaveNew.setOnClickListener(v -> {
            saveCourse();
            clearFields();
        });
    }

    private void saveCourse() {
        String name = etCourseName.getText().toString().trim();
        String day = etCourseDay.getText().toString().trim();
        String time = etCourseTime.getText().toString().trim();

        if (name.isEmpty() || day.isEmpty() || time.isEmpty()) {
            Toast.makeText(this, "Lütfen tüm alanları doldurun", Toast.LENGTH_SHORT).show();
        } else {
            Course course = new Course(name, day, time);
            long id = db.addCourse(course);

            if (id != -1) {
                Toast.makeText(this, "Ders kaydedildi!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Ders eklenemedi!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void clearFields() {
        etCourseName.setText("");
        etCourseDay.setText("");
        etCourseTime.setText("");
    }
}
