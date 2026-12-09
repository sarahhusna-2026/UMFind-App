/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LostItem extends ItemReport {

    private String reportDate;
    private String reportTime;
    private String photoPath;

    // Old constructor
    public LostItem(int itemID, String itemName, String category, String description, String location) {
        this(itemID, itemName, category, description, location, "Unknown");
    }

    // New constructor
    public LostItem(int itemID, String itemName, String category, String description, String location, String reportedBy) {
        super(itemID, itemName, category, description, location, reportedBy);
        this.reportDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        this.reportTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        this.photoPath = "";
    }

    @Override
    public String getReportType() {
        return "LOST";
    }

    public String getReportDate() {
        return reportDate;
    }

    public void setReportDate(String reportDate) {
        this.reportDate = reportDate;
    }

    public String getReportTime() {
        return reportTime;
    }

    public void setReportTime(String reportTime) {
        this.reportTime = reportTime;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }
}