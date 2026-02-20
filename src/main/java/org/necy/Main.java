package org.necy;

import org.necy.model.Classes;
import org.necy.model.Courses;
import org.necy.model.Student;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
     Student student1 = new Student("John", "20", "Male");
        Student student2 = new Student("Joy", "21", "Female");
        Student student3 = new Student("Jane", "22", "Female");

        // Put students into a list
        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);
        // Create courses
        Courses course1 = new Courses("Physics", "phy101");
        Courses course2 = new Courses("Mathematics", "math101");
        Courses course3 = new Courses("Chemistry", "chem101");

        // Put courses into a list
        List<Courses> year1Courses = new ArrayList<>();
        year1Courses.add(course1);
        year1Courses.add(course2);
        year1Courses.add(course3);

        Classes classes = new Classes("Year1", students, year1Courses);
        System.out.println("These are the members of " + classes.getClassName() + " class:" + students);
    }
}
