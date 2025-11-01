package com.example.escuelita;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnOpenSchoolControl, btnProfessors, btnStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnOpenSchoolControl = findViewById(R.id.buttonControl);
        btnProfessors = findViewById(R.id.buttonProfessors);
        btnStudents = findViewById(R.id.buttonStudents);

        btnOpenSchoolControl.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuSchoolControl.class);
            startActivity(intent);
        });

        btnProfessors.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, newGrades.class);
            startActivity(intent);
        });

        btnStudents.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SearchStudents.class);
            startActivity(intent);
        });
    }
}