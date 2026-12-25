
package com.ehostelcare.model;

public class Student {

    private int studID;
    private String studName;
    private String studEmail;
    private String studPassword;

    public Student() {
    }

    public Student(int studID, String studName,
                   String studEmail, String studPassword) {
        this.studID = studID;
        this.studName = studName;
        this.studEmail = studEmail;
        this.studPassword = studPassword;
    }

    public int getStudID() {
        return studID;
    }

    public void setStudID(int studID) {
        this.studID = studID;
    }

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public String getStudEmail() {
        return studEmail;
    }

    public void setStudEmail(String studEmail) {
        this.studEmail = studEmail;
    }

    public String getStudPassword() {
        return studPassword;
    }

    public void setStudPassword(String studPassword) {
        this.studPassword = studPassword;
    }
}