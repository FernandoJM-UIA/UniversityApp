package com.example.escuelita;

public class SearchStudentModel {
    private String subjectName;
    private String subjectCode;
    private double grade;

    public SearchStudentModel(String subjectName, String subjectCode, double grade) {
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
        this.grade = grade;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public double getGrade() {
        return grade;
    }
}
