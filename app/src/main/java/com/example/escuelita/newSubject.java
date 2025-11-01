package com.example.escuelita;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

public class newSubject extends AppCompatActivity {

    TextInputEditText inputCode, inputName, inputCredits;
    MaterialButton btnSave, btnUpdate, btnDelete, btnClean;
    DBHelper dbHelper;
    int selectedId = -1;
    RecyclerView recyclerView;
    ArrayList<SubjectModel> subjectList;
    SubjectAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_subject);

        // DBHelper
        dbHelper = new DBHelper(this);

        inputCode = findViewById(R.id.inputCode);
        inputName = findViewById(R.id.inputName);
        inputCredits = findViewById(R.id.inputCredits);

        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnClean = findViewById(R.id.btnClean);
        recyclerView = findViewById(R.id.recyclerSubjects);

        loadSubjects();

        btnSave.setOnClickListener(v -> {
            String code = inputCode.getText().toString();
            String name = inputName.getText().toString();
            int credits = Integer.parseInt(inputCredits.getText().toString());

            boolean inserted = dbHelper.insertSubject(code, name, credits);
            if(inserted){
                Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
                clearFields();
                loadSubjects();
            }else{
                Toast.makeText(this, "Error saving!", Toast.LENGTH_SHORT).show();
            }
        });

        btnUpdate.setOnClickListener(v-> {
            if(selectedId != -1){
                String code = inputCode.getText().toString();
                String name = inputName.getText().toString();
                int credits = Integer.parseInt(inputCredits.getText().toString());

                boolean updated = dbHelper.updateSubject(selectedId, code, name, credits);
                Toast.makeText(this, updated ? "Updated!" : "Error updating", Toast.LENGTH_SHORT).show();
                loadSubjects();
            }
        });

        btnDelete.setOnClickListener(v->{
            if(selectedId != -1){
                boolean deleted = dbHelper.deleteSubject(selectedId);
                Toast.makeText(this, deleted ? "Deleted!" : "Error deleting", Toast.LENGTH_SHORT).show();
                clearFields();
                loadSubjects();
            }
        });

        btnClean.setOnClickListener(v->{
            clearFields();
        });
    }

    private void clearFields(){
        inputCode.setText("");
        inputName.setText("");
        inputCredits.setText("");
        selectedId = -1;
    }

    private void loadSubjects(){
        subjectList = new ArrayList<>();
        Cursor cursor = dbHelper.getAllSubjects();

        while(cursor.moveToNext()){
            int id = cursor.getInt(0);
            String code = cursor.getString(1);
            String name = cursor.getString(2);
            int credits = cursor.getInt(3);
            subjectList.add(new SubjectModel(id, code, name, credits));
        }

        cursor.close();

        adapter = new SubjectAdapter(subjectList, subject -> {
            selectedId = subject.getId();
            inputCode.setText(subject.getCode());
            inputName.setText(subject.getName());
            inputCredits.setText(String.valueOf(subject.getCredits()));
        });

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}

