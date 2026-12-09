/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class ReportManager {

// Array to store reports
    private ItemReport[] reports = new ItemReport[100];

// Counter
    private int reportCount = 0;

// Add report
    public void addReport(ItemReport report)
            throws InvalidItemException {

        if (reportCount >= reports.length) {
            throw new InvalidItemException("Report storage is full!");
        }
        if (report.getItemName() == null || report.getItemName().trim().isEmpty()) {
            throw new InvalidItemException("Item name cannot be empty!");
        }
        if (report.getLocation() == null || report.getLocation().trim().isEmpty()) {
            throw new InvalidItemException("Location cannot be empty!");
        }
        reports[reportCount] = report;
        reportCount++;
        System.out.println("Report added successfully!");
    }

// Display all reports
    public void displayReports() {
        if (reportCount == 0) {
            System.out.println("No reports available.");
            return;
        }
        for (int i = 0; i < reportCount; i++) {

            displayOneReport(reports[i]);
        }
    }

// Display one report
    public void displayOneReport(ItemReport report) {

        System.out.println("-------------------");
        System.out.println("ID: " + report.getItemID());
        System.out.println("Name: " + report.getItemName());
        System.out.println("Category: " + report.getCategory());
        System.out.println("Description: " + report.getDescription());
        System.out.println("Location: " + report.getLocation());
        System.out.println("Type: " + report.getReportType());
        System.out.println("Status: " + report.getStatus());
    }

// Search by item name
    public void searchItem(String keyword) {

        boolean found = false;

        for (int i = 0; i < reportCount; i++) {

            if (reports[i].getItemName().toLowerCase().contains(keyword.toLowerCase())) {
                displayOneReport(reports[i]);
                found = true;
            }
        }
        if (found == false) {
            System.out.println("Item not found!");
        }
    }
// Search by ID
    public ItemReport findByID(int id) {
        for (int i = 0; i < reportCount; i++) {
            if (reports[i].getItemID() == id) {
                return reports[i];
            }
        }
        return null;
    }
// Get total reports
    public int getReportCount() {
        return reportCount;
    }

    public ItemReport getReportAt(int index) {
        return reports[index];
    }
// Update item status

    public void updateStatus(int id, String newStatus) {

        ItemReport report = findByID(id);

        if (report == null) {
            System.out.println("Item ID not found!");
            return;
        }

        report.setStatus(newStatus);

        System.out.println("Status updated successfully!");
    }

// Display active reports only
    public void displayActiveReports() {

        boolean found = false;

        for (int i = 0; i < reportCount; i++) {

            if (reports[i].getStatus().equals("ACTIVE")) {

                displayOneReport(reports[i]);

                found = true;
            }
        }

        if (found == false) {
            System.out.println("No active reports.");
        }
    }

    public int generateItemID() {

        int highestID = 0;

        for (int i = 0; i < reportCount; i++) {

            if (reports[i].getItemID() > highestID) {
                highestID = reports[i].getItemID();
            }
        }

        return highestID + 1;
    }
}
