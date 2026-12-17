package com.example.healthcare;

public class Patientmodel {

    public String name, age, gender, village, disease, emergency, email;

    public Patientmodel() {
        // Required for Firebase
    }

    public Patientmodel(String name, String age, String gender,
                   String village, String disease,
                   String emergency, String email) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.village = village;
        this.disease = disease;
        this.emergency = emergency;
        this.email = email;
    }
}