/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class ClaimManager {

    private Claim[] claims = new Claim[100];
    private int claimCount = 0;

    public void addClaim(Claim claim) {

        if (claimCount >= claims.length) {
            System.out.println("Claim storage is full!");
            return;
        }

        claims[claimCount] = claim;
        claimCount++;

        System.out.println("Claim submitted successfully!");
    }

    public void displayClaims() {

        if (claimCount == 0) {
            System.out.println("No claims available.");
            return;
        }

        for (int i = 0; i < claimCount; i++) {
            claims[i].displayClaim();
        }
    }

    public Claim findClaim(int id) {

        for (int i = 0; i < claimCount; i++) {

            if (claims[i].getClaimID() == id) {
                return claims[i];
            }
        }

        return null;
    }

    public void reviewClaim(int claimID, String decision, ReportManager manager) {

        Claim claim = findClaim(claimID);
        if (claim == null) {
            System.out.println("Claim not found!");
            return;
        }
        if (!claim.getStatus().equals("PENDING")) {
            System.out.println("This claim has already been reviewed!");
            return;
        }
        if (decision.equalsIgnoreCase("APPROVE")) {
            claim.setStatus("APPROVED");
            manager.updateStatus(claim.getItemID(), "RETURNED");
            System.out.println("Claim approved!");
        } else if (decision.equalsIgnoreCase("REJECT")) {
            claim.setStatus("REJECTED");
            System.out.println("Claim rejected!");
        } else {
            System.out.println("Invalid decision!");
        }
    }

    public int getClaimCount() {
        return claimCount;
    }

    public Claim getClaimAt(int index) {
        return claims[index];
    }

    public int generateClaimID() {
        int highestID = 0;
        for (int i = 0; i < claimCount; i++) {
            if (claims[i].getClaimID() > highestID) {
                highestID = claims[i].getClaimID();
            }
        }
        return highestID + 1;
    }

    public boolean hasDuplicateClaim(int itemID, String matricNumber) {

        for (int i = 0; i < claimCount; i++) {
            Claim claim = claims[i];
            if (claim.getItemID() == itemID && claim.getMatricNumber().equalsIgnoreCase(matricNumber)) {
                return true;
            }
        }
        return false;
    }
}
