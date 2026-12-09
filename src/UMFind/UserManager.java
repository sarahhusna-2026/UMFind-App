/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class UserManager {

    private User[] users = new User[100];
    private int userCount = 0;

    // Register new student (backward-compatible overload)
    public void registerUser(String name, String username, String password) {
        registerUser(name, username, password, "", "");
    }

    // Register new student with phone number and matric number
    public void registerUser(String name, String username, String password,
                             String phoneNumber, String matricNumber) {
        String cleanName = name == null ? "" : name.trim();
        String cleanUsername = username == null ? "" : username.trim();
        String cleanPassword = password == null ? "" : password;
        String cleanPhone = phoneNumber == null ? "" : phoneNumber.trim();
        String cleanMatric = matricNumber == null ? "" : matricNumber.trim();

        // Check if username already exists
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equalsIgnoreCase(cleanUsername)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        // Check empty input
        if (cleanName.isEmpty() || cleanUsername.isEmpty() || cleanPassword.isEmpty()
                || cleanPhone.isEmpty() || cleanMatric.isEmpty()) {
            System.out.println("Please fill in all fields!");
            return;
        }

        if (userCount >= users.length) {
            System.out.println("User storage is full!");
            return;
        }

        // Create new user
        User newUser = new User(userCount + 1, cleanName, cleanUsername, 
                cleanPassword, cleanPhone, cleanMatric, "STUDENT");
        users[userCount] = newUser;
        userCount++;
        System.out.println("Registration successful!");
    }

    // Login
    public User login(String username, String password) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUsername().equals(username) && users[i].getPassword().equals(password)) {
                System.out.println("Login successful!");
                return users[i];
            }
        }
        System.out.println("Invalid username or password!");
        return null;
    }

    // Display all users
    public void displayUsers() {
        for (int i = 0; i < userCount; i++) {
            users[i].displayUser();
        }
    }

    // Get number of users
    public int getUserCount() {
        return userCount;
    }

    // Get user from array
    public User getUserAt(int index) {
        return users[index];
    }

    public void addLoadedUser(User user) {
        if (userCount < users.length) {
            users[userCount] = user;
            userCount++;
        }
    }
    // Inside UserManager.java

public static String getStudentKey(User user) {
    if (user == null) {
        return "";
    }
    if (user.getMatricNumber() != null && !user.getMatricNumber().trim().isEmpty()) {
        return user.getMatricNumber().trim().toUpperCase();
    }
    return user.getName() == null ? "" : user.getName().trim();
}

public User findByMatricNumber(String matricNumber) {
    if (matricNumber == null || matricNumber.trim().isEmpty()) {
        return null;
    }
    String target = matricNumber.trim();
    for (int i = 0; i < userCount; i++) {
        User u = users[i];
        if (u != null && u.getMatricNumber() != null
                && u.getMatricNumber().trim().equalsIgnoreCase(target)) {
            return u;
        }
    }
    return null;
}
}