/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    private final JTextArea itemArea;
    private final JTextArea claimArea;
    private final JLabel itemStatusLabel;
    private final JLabel claimStatusLabel;

    public AdminFrame() {
        setTitle("UMFind Admin Panel");
        setSize(740, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(650, 565));
        card.setMaximumSize(new Dimension(650, 565));

        JLabel titleLabel = new JLabel("Admin Panel", JLabel.CENTER);
        titleLabel.setFont(UITheme.titleFont());
        titleLabel.setForeground(UITheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        tabbedPane.setForeground(UITheme.TEXT_COLOR);
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Items tab
        JPanel itemPanel = new JPanel();
        itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.Y_AXIS));
        itemPanel.setOpaque(false);
        itemPanel.setBorder(BorderFactory.createEmptyBorder(10, 8, 8, 8));

        itemArea = new JTextArea();
        itemArea.setEditable(false);
        itemArea.setLineWrap(true);
        itemArea.setWrapStyleWord(true);
        itemArea.setFont(UITheme.inputFont());
        itemArea.setForeground(UITheme.TEXT_COLOR);
        itemArea.setBackground(UITheme.INPUT_BG_COLOR);
        itemArea.setCaretColor(UITheme.TEXT_COLOR);
        itemArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane itemScroll = new JScrollPane(itemArea);
        itemScroll.setBorder(BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1));
        itemScroll.setAlignmentX(Component.CENTER_ALIGNMENT);

        itemStatusLabel = new JLabel(" ", JLabel.CENTER);
        itemStatusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        itemStatusLabel.setForeground(UITheme.TEXT_COLOR);
        itemStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton refreshItemsButton = UITheme.createRoundedActionButton("Refresh Items");
        refreshItemsButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        itemPanel.add(itemScroll);
        itemPanel.add(Box.createVerticalStrut(8));
        itemPanel.add(itemStatusLabel);
        itemPanel.add(Box.createVerticalStrut(6));
        itemPanel.add(refreshItemsButton);

        // Claims tab
        JPanel claimPanel = new JPanel();
        claimPanel.setLayout(new BoxLayout(claimPanel, BoxLayout.Y_AXIS));
        claimPanel.setOpaque(false);
        claimPanel.setBorder(BorderFactory.createEmptyBorder(10, 8, 8, 8));

        claimArea = new JTextArea();
        claimArea.setEditable(false);
        claimArea.setLineWrap(true);
        claimArea.setWrapStyleWord(true);
        claimArea.setFont(UITheme.inputFont());
        claimArea.setForeground(UITheme.TEXT_COLOR);
        claimArea.setBackground(UITheme.INPUT_BG_COLOR);
        claimArea.setCaretColor(UITheme.TEXT_COLOR);
        claimArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane claimScroll = new JScrollPane(claimArea);
        claimScroll.setBorder(BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1));
        claimScroll.setAlignmentX(Component.CENTER_ALIGNMENT);

        claimStatusLabel = new JLabel(" ", JLabel.CENTER);
        claimStatusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        claimStatusLabel.setForeground(UITheme.TEXT_COLOR);
        claimStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel claimButtonRow = new JPanel(new GridLayout(1, 3, 8, 0));
        claimButtonRow.setOpaque(false);
        claimButtonRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        JButton refreshClaimsButton = UITheme.createRoundedActionButton("Refresh Claims");
        JButton approveButton = UITheme.createRoundedActionButton("Approve Claim");
        JButton rejectButton = UITheme.createRoundedActionButton("Reject Claim");

        claimButtonRow.add(refreshClaimsButton);
        claimButtonRow.add(approveButton);
        claimButtonRow.add(rejectButton);

        claimPanel.add(claimScroll);
        claimPanel.add(Box.createVerticalStrut(8));
        claimPanel.add(claimStatusLabel);
        claimPanel.add(Box.createVerticalStrut(6));
        claimPanel.add(claimButtonRow);

        tabbedPane.addTab("Item Reports", itemPanel);
        tabbedPane.addTab("Claims", claimPanel);

        JButton backButton = UITheme.createRoundedActionButton("Back");
        backButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(tabbedPane);
        card.add(Box.createVerticalStrut(10));
        card.add(backButton);

        background.add(card);
        add(background);

        // Button actions
        refreshItemsButton.addActionListener(e -> displayItems());
        refreshClaimsButton.addActionListener(e -> displayClaims());
        approveButton.addActionListener(e -> reviewClaim("APPROVE"));
        rejectButton.addActionListener(e -> reviewClaim("REJECT"));
        backButton.addActionListener(e -> dispose());

        // Load data
        displayItems();
        displayClaims();
    }

    private void showItemStatus(String message, Color color) {
        itemStatusLabel.setForeground(color);
        itemStatusLabel.setText(message);
    }

    private void showClaimStatus(String message, Color color) {
        claimStatusLabel.setForeground(color);
        claimStatusLabel.setText(message);
    }

    private User findReporterUser(String reportedBy) {
        if (reportedBy == null || reportedBy.trim().isEmpty() || UMFindApp.userManager == null) {
            return null;
        }
        String target = reportedBy.trim();
        for (int i = 0; i < UMFindApp.userManager.getUserCount(); i++) {
            User u = UMFindApp.userManager.getUserAt(i);
            if (u == null) {
                continue;
            }
            if ((u.getMatricNumber() != null && u.getMatricNumber().trim().equalsIgnoreCase(target))
                    || (u.getUsername() != null && u.getUsername().trim().equalsIgnoreCase(target))
                    || (u.getName() != null && u.getName().trim().equalsIgnoreCase(target))) {
                return u;
            }
        }
        return null;
    }

    private String cleanOrNA(String value) {
        return (value == null || value.trim().isEmpty()) ? "N/A" : value.trim();
    }

    // Display all item reports including phone number and matric number for admin
    private void displayItems() {
        itemArea.setText("");
        ReportManager manager = UMFindApp.reportManager;
        int count = manager.getReportCount();

        for (int i = 0; i < count; i++) {
            ItemReport item = manager.getReportAt(i);

            String matricId = "N/A";
            String phoneNumber = "N/A";
            String reporterDisplay = cleanOrNA(item.getReportedBy());
            ItemWhereaboutStore.WalkInContact walkIn = ItemWhereaboutStore.getWalkInContact(item.getItemID());
            if (walkIn != null) {
                reporterDisplay = cleanOrNA(walkIn.studentName);
                matricId = cleanOrNA(walkIn.matricsId);
                phoneNumber = cleanOrNA(walkIn.phoneNumber);
            } else {
                User reporter = findReporterUser(item.getReportedBy());
                if (reporter != null) {
                    reporterDisplay = cleanOrNA(reporter.getName());
                    matricId = cleanOrNA(reporter.getMatricNumber());
                    phoneNumber = cleanOrNA(reporter.getPhoneNumber());
                } else if (item.getReportedBy() != null && !item.getReportedBy().trim().isEmpty()) {
                    matricId = item.getReportedBy().trim();
                }
            }

            itemArea.append("Item ID: " + item.getItemID() + "\n");
            itemArea.append("Name: " + item.getItemName() + "\n");
            itemArea.append("Category: " + item.getCategory() + "\n");
            itemArea.append("Description: " + item.getDescription() + "\n");
            itemArea.append("Location: " + item.getLocation() + "\n");
            itemArea.append("Type: " + item.getReportType() + "\n");
            itemArea.append("Status: " + item.getStatus() + "\n");
            itemArea.append("Reported By: " + reporterDisplay + "\n");
            itemArea.append("Matric ID: " + matricId + "\n");
            itemArea.append("Phone Number: " + phoneNumber + "\n");
            itemArea.append("----------------------------------\n\n");
        }

        if (count == 0) {
            itemArea.setText("No item reports available.");
            showItemStatus("0 reports", UITheme.TEXT_COLOR);
        } else {
            showItemStatus("Showing " + count + (count == 1 ? " report" : " reports"), UITheme.TEXT_COLOR);
        }
    }

    // Display all claims
    private void displayClaims() {
        claimArea.setText("");
        ClaimManager manager = UMFindApp.claimManager;
        int count = manager.getClaimCount();

        for (int i = 0; i < count; i++) {
            Claim claim = manager.getClaimAt(i);
            claimArea.append("Claim ID: " + claim.getClaimID() + "\n");
            claimArea.append("Item ID: " + claim.getItemID() + "\n");
            claimArea.append("Matrics Number: " + claim.getMatricNumber() + "\n");
            claimArea.append("Proof: " + claim.getProof() + "\n");
            claimArea.append("Status: " + claim.getStatus() + "\n");
            claimArea.append("----------------------------------\n\n");
        }

        if (count == 0) {
            claimArea.setText("No claims available.");
            showClaimStatus("0 claims", UITheme.TEXT_COLOR);
        } else {
            showClaimStatus("Showing " + count + (count == 1 ? " claim" : " claims"), UITheme.TEXT_COLOR);
        }
    }

    // Approve or reject a claim
    private void reviewClaim(String decision) {
        String input = JOptionPane.showInputDialog(this, "Enter the Claim ID you want to review:");
        if (input == null) {
            return;
        }
        input = input.trim();
        if (input.isEmpty()) {
            showClaimStatus("Please enter a Claim ID!", new Color(180, 30, 30));
            return;
        }
        int claimID;
        try {
            claimID = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            showClaimStatus("Claim ID must be a number!", new Color(180, 30, 30));
            return;
        }

        Claim claim = UMFindApp.claimManager.findClaim(claimID);
        if (claim == null) {
            showClaimStatus("Claim ID not found!", new Color(180, 30, 30));
            return;
        }
        if (!claim.getStatus().equals("PENDING")) {
            showClaimStatus("This claim has already been reviewed!", new Color(180, 30, 30));
            return;
        }

        UMFindApp.claimManager.reviewClaim(claimID, decision, UMFindApp.reportManager);
        UMFindApp.fileManager.saveClaims(UMFindApp.claimManager);
        UMFindApp.fileManager.saveReports(UMFindApp.reportManager);

        if ("APPROVE".equalsIgnoreCase(decision)) {
            GoodDeedsStore.approveClaimAndAwardPoints(claim, UMFindApp.reportManager);
        }

        showClaimStatus("Claim " + decision + " successfully!", new Color(24, 125, 55));
        displayClaims();
        displayItems();
    }
}