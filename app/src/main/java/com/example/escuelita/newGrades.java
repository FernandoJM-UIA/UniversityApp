package com.example.escuelita;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class newGrades extends AppCompatActivity {

    AutoCompleteTextView dropdownSubject, dropdownStudent;
    TextInputEditText inputGrade;
    MaterialButton btnSave, btnUpdate, btnDelete, btnClean;
    RecyclerView recyclerGrades;

    DBHelper dbHelper;
    GradesAdapter adapter;
    List<GradeModel> gradeList = new ArrayList<>();
    int selectedGradeId = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_grades);

        dbHelper = new DBHelper(this);

        dropdownSubject = findViewById(R.id.dropdownSubject);
        dropdownStudent = findViewById(R.id.dropdownStudent);
        inputGrade = findViewById(R.id.inputGrade);
        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnClean = findViewById(R.id.btnClean);
        recyclerGrades = findViewById(R.id.recyclerGrades);

        loadDropdowns();
        setupRecyclerView();

        btnSave.setOnClickListener(v -> saveGrade());
        btnUpdate.setOnClickListener(v -> updateGrade());
        btnDelete.setOnClickListener(v -> deleteGrade());
        btnClean.setOnClickListener(v -> cleanFields());
    }

    private void loadDropdowns(){
        // Subject
        Cursor subjects = dbHelper.getAllSubjects();
        List<String> subjectNames = new ArrayList<>();
        while(subjects.moveToNext()){
            subjectNames.add(subjects.getString(subjects.getColumnIndexOrThrow(DBHelper.COLUMN_NAME)));
        }
        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(this, R.layout.dropdown_item, subjectNames);
        dropdownSubject.setAdapter(subjectAdapter);

        // Students
        Cursor students = dbHelper.getAllStudents();
        List<String> studentNames = new ArrayList<>();
        while(students.moveToNext()){
            studentNames.add(students.getString(students.getColumnIndexOrThrow(DBHelper.COLUMN_FIRST_NAME)) + " " +
                    students.getString(students.getColumnIndexOrThrow(DBHelper.COLUMN_LAST_NAME)));
        }
        //ArrayAdapter<String> studentAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, studentNames);
        ArrayAdapter<String> studentAdapter = new ArrayAdapter<>(this,R.layout.dropdown_item, studentNames);
        dropdownStudent.setAdapter(studentAdapter);
    }

    private void setupRecyclerView(){
        recyclerGrades.setLayoutManager(new LinearLayoutManager(this));
        loadGrades();
    }

    private void loadGrades(){
        gradeList.clear();
        Cursor cursor = dbHelper.getAllGrades();
        while(cursor.moveToNext()){
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String subject = cursor.getString(cursor.getColumnIndexOrThrow("subject"));
            String student = cursor.getString(cursor.getColumnIndexOrThrow("student"));
            double grade = cursor.getDouble(cursor.getColumnIndexOrThrow("grade"));
            gradeList.add(new GradeModel(id, subject, student, grade));
        }
        adapter = new GradesAdapter(gradeList, grade -> {
            selectedGradeId = grade.getId();
            dropdownSubject.setText(grade.getSubject());
            dropdownStudent.setText(grade.getStudent());
            inputGrade.setText(String.valueOf(grade.getGrade()));
        });
        recyclerGrades.setAdapter(adapter);
    }

    private void saveGrade(){
        int subjectId = getSubjectId(dropdownSubject.getText().toString());
        int studentId = getStudentId(dropdownStudent.getText().toString());
        double grade = Double.parseDouble(inputGrade.getText().toString());
        if(dbHelper.insertGrade(subjectId, studentId, grade)){
            Toast.makeText(this, "Grade saved", Toast.LENGTH_SHORT).show();
            cleanFields();
            loadGrades();
        }
    }

    private void updateGrade(){
        if(selectedGradeId == -1) return;
        int subjectId = getSubjectId(dropdownSubject.getText().toString());
        int studentId = getStudentId(dropdownStudent.getText().toString());
        double grade = Double.parseDouble(inputGrade.getText().toString());
        if(dbHelper.updateGrade(selectedGradeId, subjectId, studentId, grade)){
            Toast.makeText(this, "Grade updated", Toast.LENGTH_SHORT).show();
            cleanFields();
            loadGrades();
            selectedGradeId = -1;
        }
    }

    private void deleteGrade(){
        if(selectedGradeId == -1) return;
        if(dbHelper.deleteGrade(selectedGradeId)){
            Toast.makeText(this, "Grade deleted", Toast.LENGTH_SHORT).show();
            cleanFields();
            loadGrades();
            selectedGradeId = -1;
        }
    }

    private void cleanFields(){
        dropdownSubject.setText("");
        dropdownStudent.setText("");
        inputGrade.setText("");
        selectedGradeId = -1;
    }

    private int getSubjectId(String subjectName){
        Cursor cursor = dbHelper.getAllSubjects();
        while(cursor.moveToNext()){
            if(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME)).equals(subjectName)){
                return cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID));
            }
        }
        return -1;
    }

    private int getStudentId(String studentName){
        Cursor cursor = dbHelper.getAllStudents();
        while(cursor.moveToNext()){
            String fullName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_FIRST_NAME)) + " " +
                    cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_LAST_NAME));
            if(fullName.equals(studentName)){
                return cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_ID));
            }
        }
        return -1;
    }
}