package com.ehostelcare.model;

// MODEL (JavaBean): simpan data SATU tiket. Attribute private, akses guna getter/setter.
public class Ticket implements java.io.Serializable {
    private int complaintID, techID, departID;
    private String student, category, priority, department, location, description, technician, status;

    public int getComplaintID() { return complaintID; }
    public void setComplaintID(int v) { complaintID = v; }
    public int getTechID() { return techID; }
    public void setTechID(int v) { techID = v; }
    public int getDepartID() { return departID; }
    public void setDepartID(int v) { departID = v; }
    public String getStudent() { return student; }
    public void setStudent(String v) { student = v; }
    public String getCategory() { return category; }
    public void setCategory(String v) { category = v; }
    public String getPriority() { return priority; }
    public void setPriority(String v) { priority = v; }
    public String getDepartment() { return department; }
    public void setDepartment(String v) { department = v; }
    public String getLocation() { return location; }
    public void setLocation(String v) { location = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public String getTechnician() { return technician; }
    public void setTechnician(String v) { technician = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }
}
