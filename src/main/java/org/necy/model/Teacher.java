package org.necy.model;

public class Teacher extends Staff {
    public Teacher(String name, String age, String gender) {
        super(name, age, gender);
    }

    @Override
    public String getTypeOfPerson() {
        return "Academic Staff";
    }
   private Courses courses;

    public Courses getCourses() {
        return courses;
    }

    public void setCourses(Courses courses) {
        this.courses = courses;
    }
}
