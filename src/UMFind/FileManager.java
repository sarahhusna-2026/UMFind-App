/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileManager {

    // Save reports into a text file
    public void saveReports(ReportManager manager) {
        try {
            FileWriter writer = new FileWriter("Items.txt");
            for (int i = 0; i < manager.getReportCount(); i++) {

                ItemReport report = manager.getReportAt(i);

                writer.write(
                        report.getReportType() + "|"
                                + report.getItemID() + "|"
                                + report.getItemName() + "|"
                                + report.getCategory() + "|"
                                + report.getDescription() + "|"
                                + report.getLocation() + "|"
                                + report.getStatus() + "|"
                                + report.getReportedBy()
                                + "\n"
                );
            }
            writer.close();
            System.out.println("Reports saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // Load reports from a text file
    public void loadReports(ReportManager manager) {
        try {
            File file = new File("Items.txt");

            // Check if file exists
            if (!file.exists()) {
                System.out.println("File does not exist yet.");
                return;
            }
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split("\\|", -1);
                String type = data[0];
                int id = Integer.parseInt(data[1]);
                String name = data[2];
                String category = data[3];
                String description = data[4];
                String location = data[5];
                String status = data[6];
                String reportedBy = data.length >= 8 ? data[7] : "Unknown";
                ItemReport report;

                if (type.equals("LOST")) {
                    report = new LostItem(id, name, category, description, location, reportedBy);
                } else {
                    report = new FoundItem(id, name, category, description, location, reportedBy);
                }
                // Restore the saved status
                report.setStatus(status);
                // Add report into array
                manager.addReport(report);
            }
            reader.close();
            System.out.println("Reports loaded successfully!");
        } catch (IOException e) {
            System.out.println("Error reading file!");
        } catch (InvalidItemException e) {
            System.out.println("Invalid data in file!");
        }
    }

    public void saveClaims(ClaimManager manager) {
        try {
            FileWriter writer = new FileWriter("Claims.txt");
            for (int i = 0; i < manager.getClaimCount(); i++) {
                Claim claim = manager.getClaimAt(i);
                writer.write(
                        claim.getClaimID() + "|"
                                + claim.getItemID() + "|"
                                + claim.getMatricNumber() + "|"
                                + claim.getProof() + "|"
                                + claim.getStatus() + "\n"                                
                );
            }
            writer.close();
            System.out.println("Claims saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving claims!");
        }
    }

    public void loadClaims(ClaimManager manager) {
        try {
            File file = new File("Claims.txt");
            if (!file.exists()) {
                return;
            }
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split("\\|", -1);
                int claimID = Integer.parseInt(data[0]);
                int itemID = Integer.parseInt(data[1]);
                String studentName = data[2];
                String proof = data[3];
                String status = data[4];
                Claim claim = new Claim(claimID, itemID, studentName, proof);
                claim.setStatus(status);
                manager.addClaim(claim);
            }
            scanner.close();
            System.out.println("Claims loaded successfully!");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading claims!");
        }
    }

    public void saveUsers(UserManager manager) {
        try {
            FileWriter writer = new FileWriter("Users.txt");
            for (int i = 0; i < manager.getUserCount(); i++) {
                User user = manager.getUserAt(i);
                writer.write(
                        user.getUserID() + "|"
                                + safe(user.getName()) + "|"
                                + safe(user.getUsername()) + "|"
                                + safe(user.getPassword()) + "|"
                                + safe(user.getPhoneNumber()) + "|"
                                + safe(user.getMatricNumber()) + "|"
                                + safe(user.getRole()) + "\n"
                );
            }
            writer.close();
            System.out.println("Users saved successfully!");
        } catch (IOException e) {

            System.out.println("Error saving users!");
        }
    }

    public void loadUsers(UserManager manager) {
        try {
            File file = new File("Users.txt");

            if (!file.exists()) {
                return;
            }
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split("\\|", -1);
                int userID = Integer.parseInt(data[0]);
                String name = data[1];
                String username = data[2];
                String password = data[3];

                User user;
                if (data.length >= 7) {
                    String phoneNumber = data[4];
                    String matricNumber = data[5];
                    String role = data[6];
                    user = new User(userID, name, username, password, phoneNumber, matricNumber, role);
                } else {
                    String role = data[4];
                    user = new User(userID, name, username, password, "", "", role);
                }

                manager.addLoadedUser(user);
            }
            scanner.close();

            System.out.println("Users loaded successfully!");

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error loading users!");
        }
    }

    private String safe(String value) {
        return value == null ? "" : value.replace("|", "/");
    }
}