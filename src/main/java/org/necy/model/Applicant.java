package org.necy.model;

public class Applicant extends Person{
    public Applicant(String name, String age, String gender) {
        super(name, age, gender);
    }

    @Override
    public String getTypeOfPerson() {
        return "Applicant";
    }
    private String ApplicantNumber;

    public String getApplicantNumber()
    {
        return ApplicantNumber;
    }
}
