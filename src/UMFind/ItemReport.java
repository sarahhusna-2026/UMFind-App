/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public abstract class ItemReport {
    // Attributes

    protected int itemID;
    protected String itemName;
    protected String category;
    protected String description;
    protected String location;
    protected String status;
    protected String reportedBy;

    // Constructor
    public ItemReport(int itemID, String itemName, String category, String description, String location, String reportedBy) {

        this.itemID = itemID;
        this.itemName = itemName;
        this.category = category;
        this.description = description;
        this.location = location;
        this.reportedBy = reportedBy;
        //Every new report starts as ACTIVE
        this.status = "ACTIVE";
    }

    // Abstract method
    public abstract String getReportType();

    // Getter methods
    public int getItemID() {
        return itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public String getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(String reportedBy) {
        this.reportedBy = reportedBy;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    private String photoPath = "";

public String getPhotoPath() {
    return photoPath;
}

public void setPhotoPath(String photoPath) {
    this.photoPath = photoPath == null ? "" : photoPath;
}
}
