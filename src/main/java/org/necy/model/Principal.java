package org.necy.model;

public class Principal extends Staff{
    public Principal(String name, String age, String gender) {
        super(name, age, gender);
    }

    @Override
   public  String getTypeOfPerson() {
        return "Administrator";
    }
}
