package com.example.escuelita;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class MenuSchoolControl extends AppCompatActivity {
    MaterialCardView btnNewStudent;
    MaterialCardView btnNewSubject;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_school_control);

        btnNewStudent = findViewById(R.id.cardStudents);
        btnNewSubject = findViewById(R.id.cardSubjects);

        btnNewStudent.setOnClickListener(v -> {
            Intent intent = new Intent(MenuSchoolControl.this, newStudents.class);
            startActivity(intent);
        });

        btnNewSubject.setOnClickListener(v -> {
            Intent intent = new Intent(MenuSchoolControl.this, newSubject.class);
            startActivity(intent);
        });
    }
}