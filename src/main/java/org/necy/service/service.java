package org.necy.service;

import org.necy.model.Courses;

public interface service {

    //principal's function
    public void admitApplicant();
    public void expelStudent();

    //Teachers function
    public void teachCourse(Courses course);

    //Student's function
    private <courses> void learn(Courses course) {}

    //Applicants' function
    public Boolean applicantsWriteExam();

    //Non-Academic staff
    void secureSchool();

    void cleanSchool();

}
