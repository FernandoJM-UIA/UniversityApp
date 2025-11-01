package com.example.escuelita;

public class GradeModel {
    private int id;
    private String subject;
    private String student;
    private double grade;

    public GradeModel(int id, String subject, String student, double grade){
        this.id = id;
        this.subject = subject;
        this.student = student;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getSubject(){ return subject; }
    public String getStudent(){ return student; }
    public double getGrade() { return grade; }

}
