package org.necy.model;

public class Student extends Person{
    public Student(String name, String age, String gender) {
        super(name, age, gender);
    }

    @Override
    public String getTypeOfPerson() {
        return "student";
    }
    private String RegistrationNumber;

    public String getRegistrationNumber() {
        return RegistrationNumber;
    }
}
