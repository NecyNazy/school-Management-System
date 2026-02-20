package org.necy.model;

public class NonAcademicStaff extends Staff{
    public NonAcademicStaff(String name, String age, String gender) {
        super(name, age, gender);
    }

    @Override
   public String getTypeOfPerson() {
        return "Non-Academic Staff";
    }
}
