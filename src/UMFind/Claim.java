/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class Claim {
    private int claimID;
    private int itemID;
    private String matricNumber;
    private String proof;
    private String status;

    public Claim(int claimID, int itemID, String matricNumber, String proof) {
        this.claimID = claimID;
        this.itemID = itemID;
        this.matricNumber = matricNumber;
        this.proof = proof;
        this.status = "PENDING";
    }

    public int getClaimID() {
        return claimID;
    }

    public int getItemID() {
        return itemID;
    }

    public String getMatricNumber() {
        return matricNumber;
    }

    public String getProof() {
        return proof;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayClaim() {
        System.out.println("Claim ID: " + claimID);
        System.out.println("Item ID: " + itemID);
        System.out.println("Matrics ID: " + matricNumber);
        System.out.println("Proof: " + proof);
        System.out.println("Status: " + status);
        System.out.println("----------------------");
    }
}
