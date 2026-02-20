package org.necy.service;

import org.necy.model.*;

public class serviceImpl implements service {
    final int minimumAdmissionAge = 17;
    final Person person;
    final Applicant applicant = null;
    final Student student;
    final Teacher teacher;


    public serviceImpl(Person person, Student student, Teacher teacher) {
        this.person = person;
        this.student = student;
        this.teacher = teacher;
    }


    @Override
    public void admitApplicant() {
        if (!(applicant == null) && minimumAdmissionAge > 17) {
            System.out.println("Sorry, We can't admit you. Minimum admission age is " + minimumAdmissionAge);
        }
    }

    @Override
    public void expelStudent() {
    if(person.getTypeOfPerson().equals("Administrator")) {
        System.out.println("Student with registrationNumber" + " " + student.getRegistrationNumber() +" " + " has been expelled.");
    }else{
        System.out.println("only admins can expel students");
    }
    }

    @Override
    public void teachCourse(Courses course) {
        System.out.println("courses you teach: " + course.getCourseName());

    }

    @Override
    public Boolean applicantsWriteExam() {
        if(false){
            System.out.println("Failed! Try next year");
        }else
            {
            System.out.println("Success! if your age meets criteria, you will be admitted");
            }
        return true;
    }

    @Override
    public void secureSchool() {
        System.out.println("school is secured 24/7");
    }

    @Override
    public void cleanSchool() {
        System.out.println("school is cleaned");
    }
}
