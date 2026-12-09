/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class User {

    private int userID;
    private String name;
    private String username;
    private String password;
    private String phoneNumber;
    private String matricNumber;
    private String role;

    public User(int userID, String name, String username, String password, String role) {
        this(userID, name, username, password, "", "", role);
    }

    public User(int userID, String name, String username, String password,
                String phoneNumber, String matricNumber, String role) {
        this.userID = userID;
        this.name = name;
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.matricNumber = matricNumber;
        this.role = role;
    }

    public int getUserID() {
        return userID;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getMatricNumber() {
        return matricNumber;
    }

    public String getRole() {
        return role;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPassword(String password){
        if(password != null && !password.isEmpty()){
            this.password = password;
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setMatricNumber(String matricNumber) {
        this.matricNumber = matricNumber;
    }

    public void displayUser() {
        System.out.println("User ID: " + userID);
        System.out.println("Name: " + name);
        System.out.println("Username: " + username);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Matric Number: " + matricNumber);
        System.out.println("Role: " + role);
        System.out.println("------------------");
    }
}