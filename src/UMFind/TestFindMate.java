/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class TestFindMate {

public static void main(String[] args) {

UserManager userManager = new UserManager();
FileManager fileManager = new FileManager();

// Register user
userManager.registerUser(
"Sarah",
"sarah123",
"1234"
);

// Save user
fileManager.saveUsers(userManager);

System.out.println("\n--- SIMULATING RESTART ---");

// Create a new empty UserManager
UserManager newUserManager = new UserManager();

// Load old users from file
fileManager.loadUsers(newUserManager);

// Login using old account
User loggedInUser = newUserManager.login(
"sarah123",
"1234"
);

if (loggedInUser != null) {

System.out.println("Welcome back, "
        + loggedInUser.getName());
}
}
}