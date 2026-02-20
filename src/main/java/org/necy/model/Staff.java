package org.necy.model;

public abstract class Staff extends Person {
    public Staff(String name, String age, String gender) {
        super(name, age, gender);
    }
    String staffId;
    public String getStaffId() {
        return staffId;
    }
    public void setStaffId(String staffId) {}
}
