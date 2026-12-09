/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.SwingUtilities;

public class UMFindApp {

    public static UserManager userManager = new UserManager();
    public static ReportManager reportManager = new ReportManager();
    public static ClaimManager claimManager = new ClaimManager();
    public static FileManager fileManager = new FileManager();
    public static AIMatcher aiMatcher = new AIMatcher();
    public static void main(String[] args) {

        // Load saved data
        fileManager.loadUsers(userManager);
        fileManager.loadReports(reportManager);
        fileManager.loadClaims(claimManager);
        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });

        // Check whether admin already exists
        boolean adminExists = false;
        for (int i = 0;
                i < userManager.getUserCount();
                i++) {
            if (userManager.getUserAt(i).getUsername().equals("admin")) {
                adminExists = true;
                break;
            }
        }

        // Create default admin if not found
        if (!adminExists) {
            User admin = new User(userManager.getUserCount() + 1, 
                    "System Admin", "admin", "admin123", "ADMIN");
            userManager.addLoadedUser(admin);
            fileManager.saveUsers(userManager);
        }
    }
}
