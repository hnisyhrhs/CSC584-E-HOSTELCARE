
package com.ehostelcare.model;

import java.sql.Timestamp;

public class Complaint {

    private int complaintID;
    private int studID;
    private int catID;
    private Integer techID;
    private Integer adminID;
    private String block;
    private String roomNumber;
    private String description;
    private Timestamp startTime;
    private Timestamp endTime;
    private String complaintStatus;
    private String complaintImage;

    public Complaint() {
    }

    public Complaint(int complaintID, int studID, int catID,
                     int techID, int adminID, String block,
                     String roomNumber, String description,
                     Timestamp startTime, Timestamp endTime,
                     String complaintStatus, String complaintImage) {

        this.complaintID = complaintID;
        this.studID = studID;
        this.catID = catID;
        this.techID = techID;
        this.adminID = adminID;
        this.block = block;
        this.roomNumber = roomNumber;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.complaintStatus = complaintStatus;
        this.complaintImage = complaintImage;
    }

    public int getComplaintID() {
        return complaintID;
    }

    public void setComplaintID(int complaintID) {
        this.complaintID = complaintID;
    }

    public int getStudID() {
        return studID;
    }

    public void setStudID(int studID) {
        this.studID = studID;
    }

    public int getCatID() {
        return catID;
    }

    public void setCatID(int catID) {
        this.catID = catID;
    }

    public Integer getTechID() {
        return techID;
    }

    public void setTechID(Integer techID) {
        this.techID = techID;
    }

    public Integer getAdminID() {
        return adminID;
    }

    public void setAdminID(Integer adminID) {
        this.adminID = adminID;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getStartTime() {
        return startTime;
    }

    public void setStartTime(Timestamp startTime) {
        this.startTime = startTime;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }

    public String getComplaintStatus() {
        return complaintStatus;
    }

    public void setComplaintStatus(String complaintStatus) {
        this.complaintStatus = complaintStatus;
    }

    public String getComplaintImage() {
        return complaintImage;
    }

    public void setComplaintImage(String complaintImage) {
        this.complaintImage = complaintImage;
    }
}
