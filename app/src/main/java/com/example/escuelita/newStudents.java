package com.example.escuelita;

import android.app.DatePickerDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.AutoCompleteTextView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Calendar;

public class newStudents extends AppCompatActivity {

    DBHelper dbHelper;
    TextInputEditText firstName, lastName;
    EditText birthdate;
    AutoCompleteTextView gender;
    MaterialButton btnSave, btnUpdate, btnDelete, btnClean;
    RecyclerView recyclerStudents;

    ArrayList<StudentModel> studentList;
    StudentAdapter adapter;
    int selectedStudentId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_students);

        dbHelper = new DBHelper(this);

        firstName = findViewById(R.id.inputFirstName);
        lastName = findViewById(R.id.inputLastName);
        birthdate = findViewById(R.id.inputBirthdate);
        birthdate.setOnClickListener(v -> showDataPicker());
        gender = findViewById(R.id.dropdownGender);

        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnClean = findViewById(R.id.btnClean);

        recyclerStudents = findViewById(R.id.recyclerStudents);

        // Setup RecyclerView
        recyclerStudents.setLayoutManager(new LinearLayoutManager(this));
        studentList = new ArrayList<>();
        adapter = new StudentAdapter(studentList, this::selectStudent);
        recyclerStudents.setAdapter(adapter);

        // Setup Gender dropdown
        ArrayAdapter<String> genderAdapter = new ArrayAdapter<>(this,
                R.layout.dropdown_item,
                new String[]{"Male", "Female", "Other"});
        gender.setAdapter(genderAdapter);

        // Button listeners
        btnSave.setOnClickListener(v -> saveStudent());
        btnUpdate.setOnClickListener(v -> updateStudent());
        btnDelete.setOnClickListener(v -> deleteStudent());
        btnClean.setOnClickListener(v -> cleanFields());

        loadStudents();
    }

    private void saveStudent() {
        String fName = firstName.getText().toString();
        String lName = lastName.getText().toString();
        String gen = gender.getText().toString();
        String bDate = birthdate.getText().toString();

        if (fName.isEmpty() || lName.isEmpty() || gen.isEmpty() || bDate.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dbHelper.insertStudent(fName, lName, gen, bDate)) {
            Toast.makeText(this, "Student saved!", Toast.LENGTH_SHORT).show();
            loadStudents();
            cleanFields();
        } else {
            Toast.makeText(this, "Error saving student.", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateStudent() {
        if (selectedStudentId == -1) {
            Toast.makeText(this, "Select a student first", Toast.LENGTH_SHORT).show();
            return;
        }

        String fName = firstName.getText().toString();
        String lName = lastName.getText().toString();
        String gen = gender.getText().toString();
        String bDate = birthdate.getText().toString();

        if (fName.isEmpty() || lName.isEmpty() || gen.isEmpty() || bDate.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dbHelper.updateStudent(selectedStudentId, fName, lName, gen, bDate)) {
            Toast.makeText(this, "Student updated!", Toast.LENGTH_SHORT).show();
            loadStudents();
            cleanFields();
            selectedStudentId = -1;
        } else {
            Toast.makeText(this, "Error updating student.", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteStudent() {
        if (selectedStudentId == -1) {
            Toast.makeText(this, "Select a student first", Toast.LENGTH_SHORT).show();
            return;
        }

        if (dbHelper.deleteStudent(selectedStudentId)) {
            Toast.makeText(this, "Student deleted!", Toast.LENGTH_SHORT).show();
            loadStudents();
            cleanFields();
            selectedStudentId = -1;
        } else {
            Toast.makeText(this, "Error deleting student.", Toast.LENGTH_SHORT).show();
        }
    }

    private void cleanFields() {
        firstName.setText("");
        lastName.setText("");
        gender.setText("");
        birthdate.setText("");
        selectedStudentId = -1;
    }

    private void loadStudents() {
        studentList.clear();
        Cursor cursor = dbHelper.getAllStudents();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_ID));
                String fName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_FIRST_NAME));
                String lName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_LAST_NAME));
                String gen = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GENDER));
                String bDate = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTHDATE));

                studentList.add(new StudentModel(id, fName, lName, gen, bDate));
            } while (cursor.moveToNext());
        }

        if (cursor != null) {
            cursor.close();
        }

        adapter.notifyDataSetChanged();
    }

    private void selectStudent(StudentModel student) {
        selectedStudentId = student.id;
        firstName.setText(student.firstName);
        lastName.setText(student.lastName);
        gender.setText(student.gender, false);
        //gender.showDropDown();
        birthdate.setText(student.birthdate);
    }

    private void showDataPicker(){
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    birthdate.setText(date);
                },
                year, month, day
        );
        datePickerDialog.show();
    }
}
