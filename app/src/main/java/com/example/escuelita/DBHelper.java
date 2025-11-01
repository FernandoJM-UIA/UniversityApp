package com.example.escuelita;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "university.db";
    private static final int DATABASE_VERSION = 7;

    // Subjects
    public static final String TABLE_SUBJECTS = "subjects";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_CODE = "code";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_CREDITS = "credits";

    // Students
    public static final String TABLE_STUDENTS = "students";
    public static final String COLUMN_STUDENT_ID = "id";
    public static final String COLUMN_FIRST_NAME = "first_name";
    public static final String COLUMN_LAST_NAME = "last_name";
    public static final String COLUMN_GENDER = "gender";
    public static final String COLUMN_BIRTHDATE = "birthdate";

    // Grades table
    public static final String TABLE_GRADES = "grades";
    public static final String COLUMN_GRADE_ID = "id";
    public static final String COLUMN_GRADE_SUBJECT_ID = "subject_id";
    public static final String COLUMN_GRADE_STUDENT_ID = "student_id";
    public static final String COLUMN_GRADE_VALUE = "grade";


    public DBHelper(Context context){
        super(context, DATABASE_NAME,null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        // Subjects table
        String createTable = "CREATE TABLE " + TABLE_SUBJECTS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_CODE + " TEXT, "
                + COLUMN_NAME + " TEXT, "
                + COLUMN_CREDITS + " INTEGER)";
        db.execSQL(createTable);

        // Students Table
        String createStudentsTable = "CREATE TABLE " + TABLE_STUDENTS + " ("
                + COLUMN_STUDENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_FIRST_NAME + " TEXT, "
                + COLUMN_LAST_NAME + " TEXT, "
                + COLUMN_GENDER + " TEXT, "
                + COLUMN_BIRTHDATE + " TEXT)";
        db.execSQL(createStudentsTable);

        // Grades table
        String createGradesTable = "CREATE TABLE " + TABLE_GRADES + " ("
                + COLUMN_GRADE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_GRADE_SUBJECT_ID + " INTEGER, "
                + COLUMN_GRADE_STUDENT_ID + " INTEGER, "
                + COLUMN_GRADE_VALUE + " REAL, "
                + "FOREIGN KEY(" + COLUMN_GRADE_SUBJECT_ID + ") REFERENCES " + TABLE_SUBJECTS + "(" + COLUMN_ID + "), "
                + "FOREIGN KEY(" + COLUMN_GRADE_STUDENT_ID + ") REFERENCES " + TABLE_STUDENTS + "(" + COLUMN_STUDENT_ID + "))";
        db.execSQL(createGradesTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        // Drop and recreate table if updated
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUBJECTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        onCreate(db);
    }

    // Insert a subject
    public boolean insertSubject(String code, String name, int credits){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CODE, code);
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_CREDITS, credits);

        long result = db.insert(TABLE_SUBJECTS, null, values);
        return result != -1;
    }

    // Update a subject
    public boolean updateSubject(int id, String code, String name, int credits){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CODE, code);
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_CREDITS, credits);

        int result = db.update(TABLE_SUBJECTS, values, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Delete a subject
    public boolean deleteSubject(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_SUBJECTS, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Get all subjects
    public Cursor getAllSubjects(){
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_SUBJECTS, null);
    }

    // Insert Student
    public boolean insertStudent(String firstName, String lastName, String gender, String birthdate){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FIRST_NAME, firstName);
        values.put(COLUMN_LAST_NAME, lastName);
        values.put(COLUMN_GENDER, gender);
        values.put(COLUMN_BIRTHDATE, birthdate);

        long result = db.insert(TABLE_STUDENTS, null, values);
        return result != -1;
    }

    // Update a student
    public boolean updateStudent(int id, String firstName, String lastName, String gender, String birthdate){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FIRST_NAME, firstName);
        values.put(COLUMN_LAST_NAME, lastName);
        values.put(COLUMN_GENDER, gender);
        values.put(COLUMN_BIRTHDATE, birthdate);

        int result = db.update(TABLE_STUDENTS, values, COLUMN_STUDENT_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Delete a student
    public boolean deleteStudent(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_STUDENTS, COLUMN_STUDENT_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Get all students
    public Cursor getAllStudents(){
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_STUDENTS, null);
    }

    // Insert grade
    public boolean insertGrade(int subjectId, int studentId, double grade){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_GRADE_SUBJECT_ID, subjectId);
        values.put(COLUMN_GRADE_STUDENT_ID, studentId);
        values.put(COLUMN_GRADE_VALUE, grade);
        long result = db.insert(TABLE_GRADES, null, values);
        return result != 1;
    }

    // Update grade
    public boolean updateGrade(int id, int subjectId, int studentId, double grade){
        SQLiteDatabase  db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_GRADE_SUBJECT_ID, subjectId);
        values.put(COLUMN_GRADE_STUDENT_ID, studentId);
        values.put(COLUMN_GRADE_VALUE, grade);
        int result = db.update(TABLE_GRADES, values, COLUMN_GRADE_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Delete grade
    public boolean deleteGrade(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_GRADES, COLUMN_GRADE_ID + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    // Get all grades with subject and student names
    public Cursor getAllGrades() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT g.id, s.name AS subject, st.first_name || ' ' || st.last_name AS student, g.grade " +
                "FROM " + TABLE_GRADES + " g " +
                "INNER JOIN " + TABLE_SUBJECTS + " s ON g.subject_id = s.id " +
                "INNER JOIN " + TABLE_STUDENTS + " st ON g.student_id = st.id";
        return db.rawQuery(query, null);
    }

    // Get grades By student
    public Cursor getGradesByStudent(int studentId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT g.id, s.name AS subject, s.code AS code, g.grade " +
                "FROM " + TABLE_GRADES + " g " +
                "INNER JOIN " + TABLE_SUBJECTS + " s ON g.subject_id = s.id " +
                "WHERE g.student_id = ?";
        return db.rawQuery(query, new String[]{String.valueOf(studentId)});
    }
}
