package com.example.studyflow.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.studyflow.R;

public class MainActivity extends AppCompatActivity {

    Button btnAddCourse, btnProgram;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAddCourse = findViewById(R.id.btnAddCourse);
        btnProgram = findViewById(R.id.btnProgram);

        btnAddCourse.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddCourseActivity.class);
            startActivity(intent);
        });

        btnProgram.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProgramActivity.class);
            startActivity(intent);
        });
    }
}
