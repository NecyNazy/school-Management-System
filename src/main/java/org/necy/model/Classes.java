package org.necy.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Classes {
    private String className;
    List<Student> student;
    List<Courses> courses;

    public Classes(String className, List <Student> student, List<Courses> courses) {
        this.className = className;
        this.student = student;
        this.courses = courses;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Student getStudent() {
        return (Student) student;
    }

    public void setStudent(Student student) {
        this.student = Collections.singletonList(student);
    }

    public Courses getCourses() {
        return (Courses) courses;
    }

    public void setCourses(Courses courses) {
        this.courses = Collections.singletonList(courses);
    }
}
