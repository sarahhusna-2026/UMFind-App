/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

public class AIMatcher {

    // Compare two descriptions
    public double textSimilarity(String text1, String text2) {

        String[] words1 = text1.toLowerCase().replaceAll("[^a-z0-9 ]", "").split("\\s+");
        String[] words2 = text2.toLowerCase().replaceAll("[^a-z0-9 ]", "").split("\\s+");

        int commonWords = 0;

        for (int i = 0; i < words1.length; i++) {
            for (int j = 0; j < words2.length; j++) {
                if (words1[i].equals(words2[j])) {
                    commonWords++;
                    break;
                }
            }
        }

        int totalWords = words1.length + words2.length;

        if (totalWords == 0) {
            return 0;
        }

        return (double) commonWords / totalWords * 2;
    }

    // Calculate matching score
    public double calculateScore(ItemReport lost, ItemReport found) {
        double score = 0;

        // Description: 50%
        score += textSimilarity(lost.getDescription(),found.getDescription()) * 50;
        // Category: 25%
        if (lost.getCategory().equalsIgnoreCase(found.getCategory())) {
            score += 25;
        }
        // Location: 15%
        if (lost.getLocation().equalsIgnoreCase(found.getLocation())) {
            score += 15;
        }
        // Item name: 10%
        score += textSimilarity(lost.getItemName(),found.getItemName()) * 10;
        return score;
    }

    // Find possible matches
    public void findMatches(ItemReport lost, ReportManager manager) {

        if (!lost.getReportType().equals("LOST")) {
            System.out.println("Please select a lost item!");
            return;
        }
        
        boolean matchFound = false;
        System.out.println("\n--- AI MATCHING RESULTS ---");
        for (int i = 0; i < manager.getReportCount(); i++) {
            ItemReport found = manager.getReportAt(i);
            if (found.getReportType().equals("FOUND")&& found.getStatus().equals("ACTIVE")) {
                double score = calculateScore(lost, found);
                if (score >= 30) {
                    matchFound = true;
                    System.out.println("\nPossible match found!");
                    System.out.println("Item ID: " + found.getItemID());
                    System.out.println("Item Name: " + found.getItemName());
                    System.out.println("Location: " + found.getLocation());
                    System.out.printf("Matching Score: %.2f%%%n", score);
                }
            }
        }

        if (!matchFound) {
            System.out.println("No possible matches found.");
        }
    }
}
