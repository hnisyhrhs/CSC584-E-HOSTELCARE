
package com.ehostelcare.model;

public class Technician {

    private int techID;
    private String techName;
    private String techEmail;
    private String techPassword;
    private int departID;

    public Technician() {
    }

    public Technician(int techID, String techName,
                      String techEmail, String techPassword,
                      int departID) {
        this.techID = techID;
        this.techName = techName;
        this.techEmail = techEmail;
        this.techPassword = techPassword;
        this.departID = departID;
    }

    public int getTechID() {
        return techID;
    }

    public void setTechID(int techID) {
        this.techID = techID;
    }

    public String getTechName() {
        return techName;
    }

    public void setTechName(String techName) {
        this.techName = techName;
    }

    public String getTechEmail() {
        return techEmail;
    }

    public void setTechEmail(String techEmail) {
        this.techEmail = techEmail;
    }

    public String getTechPassword() {
        return techPassword;
    }

    public void setTechPassword(String techPassword) {
        this.techPassword = techPassword;
    }

    public int getDepartID() {
        return departID;
    }

    public void setDepartID(int departID) {
        this.departID = departID;
    }
}
