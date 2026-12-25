
package com.ehostelcare.model;

public class Department {

    private int departID;
    private String departName;

    // Default Constructor
    public Department() {
    }

    // Parameterized Constructor
    public Department(int departID, String departName) {
        this.departID = departID;
        this.departName = departName;
    }

    // Getter and Setter for departID
    public int getDepartID() {
        return departID;
    }

    public void setDepartID(int departID) {
        this.departID = departID;
    }

    // Getter and Setter for departName
    public String getDepartName() {
        return departName;
    }

    public void setDepartName(String departName) {
        this.departName = departName;
    }
}
