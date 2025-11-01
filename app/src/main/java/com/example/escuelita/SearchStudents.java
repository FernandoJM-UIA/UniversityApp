package com.example.escuelita;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class SearchStudents extends AppCompatActivity {

    private DBHelper dbHelper;
    private AutoCompleteTextView dropdownField;
    private TextInputEditText inputSearch;
    private MaterialButton btnSearch, btnClean;
    private RecyclerView recyclerSubjects;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_students);

        dbHelper = new DBHelper(this);

        dropdownField = findViewById(R.id.dropdownField);
        inputSearch = findViewById(R.id.inputSearch);
        btnSearch = findViewById(R.id.btnSearch);
        btnClean = findViewById(R.id.btnClean);
        recyclerSubjects = findViewById(R.id.recyclerSubjects);

        recyclerSubjects.setLayoutManager(new LinearLayoutManager(this));

        // Hide studen and card intially
        findViewById(R.id.cardStudentInfo).setVisibility(View.GONE);
        findViewById(R.id.cardAverageGrade).setVisibility(View.GONE);
        recyclerSubjects.setVisibility(View.GONE);

        setupDropdown();
        setupButtons();
    }

    private void setupDropdown() {
        String[] options = {"StudentId", "Name"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                R.layout.dropdown_item, options);
        dropdownField.setAdapter(adapter);

        dropdownField.setOnItemClickListener((parent, view, position, id) -> {
            String selected = (String) parent.getItemAtPosition(position);
            if (selected.equals("Name")) {
                showNameSelectionDialog();
            }
        });
    }

    private void showNameSelectionDialog() {
        Cursor cursor = dbHelper.getAllStudents();
        ArrayList<String> studentList = new ArrayList<>();
        ArrayList<Integer> studentIds = new ArrayList<>();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_FIRST_NAME));
                String lastName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_LAST_NAME));
                studentList.add(name + " " + lastName);
                studentIds.add(id);
            } while (cursor.moveToNext());
            cursor.close();
        }

        String[] studentsArray = studentList.toArray(new String[0]);
        new AlertDialog.Builder(this)
                .setTitle("Select Student")
                .setItems(studentsArray, (dialog, which) -> inputSearch.setText(String.valueOf(studentIds.get(which))))
                .show();
    }

    private void setupButtons() {
        btnSearch.setOnClickListener(v -> performSearch());
        btnClean.setOnClickListener(v -> {
            inputSearch.setText("");
            dropdownField.setText("");

            findViewById(R.id.cardStudentInfo).setVisibility(View.GONE);
            findViewById(R.id.cardAverageGrade).setVisibility(View.GONE);

            recyclerSubjects.setAdapter(null);
            recyclerSubjects.setVisibility(View.GONE);
        });
    }

    private void performSearch() {
        String field = dropdownField.getText().toString().trim();
        String value = inputSearch.getText().toString().trim();

        if (field.isEmpty() || value.isEmpty()) {
            Toast.makeText(this, "Please select a search field and enter a value", Toast.LENGTH_SHORT).show();
            return;
        }

        Cursor cursor = dbHelper.getAllStudents();
        if (cursor != null && cursor.moveToFirst()) {
            boolean found = false;
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_ID));
                String firstName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_FIRST_NAME));
                String lastName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_LAST_NAME));
                String gender = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GENDER));
                String birthday = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_BIRTHDATE));

                if ((field.equals("StudentId") && String.valueOf(id).equals(value))
                        || (field.equals("Name") && String.valueOf(id).equals(value))) {

                    // Show student info card
                    findViewById(R.id.cardStudentInfo).setVisibility(View.VISIBLE);
                    ((TextView) findViewById(R.id.tvStudentName)).setText(firstName + " " + lastName);
                    ((TextView) findViewById(R.id.tvStudentId)).setText("ID: " + id);
                    ((TextView) findViewById(R.id.tvGender)).setText("Gender: " + gender);
                    ((TextView) findViewById(R.id.tvBirthday)).setText("Birthday: " + birthday);

                    // Load subjects and grades
                    loadStudentSubjects(id);
                    found = true;
                    break;
                }
            } while (cursor.moveToNext());
            cursor.close();

            if (!found) {
                Toast.makeText(this, "Student not found", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void loadStudentSubjects(int studentId) {
        List<SearchStudentModel> list = new ArrayList<>();
        Cursor cursor = dbHelper.getGradesByStudent(studentId);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String subjectName = cursor.getString(cursor.getColumnIndexOrThrow("subject"));
                String subjectCode = cursor.getString(cursor.getColumnIndexOrThrow("code"));
                double grade = cursor.getDouble(cursor.getColumnIndexOrThrow("grade"));

                list.add(new SearchStudentModel(subjectName, subjectCode, grade));
            } while (cursor.moveToNext());
            cursor.close();
        }

        // Set adapter with the correct list
        SearchStudentAdapter adapter = new SearchStudentAdapter(this, list);
        recyclerSubjects.setAdapter(adapter);

        if (!list.isEmpty()) {
            recyclerSubjects.setVisibility(View.VISIBLE);

            // Calculate average grade
            double sum = 0;
            for (SearchStudentModel sg : list) sum += sg.getGrade();
            double avg = sum / list.size();
            avg = Math.round(avg * 100.0) / 100.0;

            findViewById(R.id.cardAverageGrade).setVisibility(View.VISIBLE);
            ((TextView) findViewById(R.id.tvAverageGrade)).setText("Average Grade: " + avg);
        } else {
            recyclerSubjects.setVisibility(View.GONE);
            findViewById(R.id.cardAverageGrade).setVisibility(View.GONE);
        }
    }
}
