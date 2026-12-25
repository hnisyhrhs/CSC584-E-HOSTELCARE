
package com.ehostelcare.model;

public class ComplaintCategory {

    private int catID;
    private String catName;
    private String defaultPriority;
    private int departID;

    public ComplaintCategory() {
    }

    public ComplaintCategory(int catID, String catName,
                             String defaultPriority, int departID) {
        this.catID = catID;
        this.catName = catName;
        this.defaultPriority = defaultPriority;
        this.departID = departID;
    }

    public int getCatID() {
        return catID;
    }

    public void setCatID(int catID) {
        this.catID = catID;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getDefaultPriority() {
        return defaultPriority;
    }

    public void setDefaultPriority(String defaultPriority) {
        this.defaultPriority = defaultPriority;
    }

    public int getDepartID() {
        return departID;
    }

    public void setDepartID(int departID) {
        this.departID = departID;
    }
}
