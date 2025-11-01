package com.example.escuelita;

public class StudentModel{
    int id;
    String firstName, lastName, gender, birthdate;

    public StudentModel(int id, String firstName, String lastName, String gender, String birthdate){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthdate = birthdate;
    }
}
