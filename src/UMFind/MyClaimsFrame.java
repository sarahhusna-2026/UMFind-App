/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;

public class MyClaimsFrame extends JFrame {

    private final JTextArea claimArea;
    private final JLabel statusLabel;
    private final String studentName;

    public MyClaimsFrame(String studentName) {
        this.studentName = studentName;

        setTitle("My Claims - UMFind");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(490, 490));
        card.setMaximumSize(new Dimension(490, 490));

        JLabel titleLabel = new JLabel("My Claim History", JLabel.CENTER);
        titleLabel.setFont(UITheme.titleFont());
        titleLabel.setForeground(UITheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        claimArea = new JTextArea();
        claimArea.setEditable(false);
        claimArea.setLineWrap(true);
        claimArea.setWrapStyleWord(true);
        claimArea.setFont(UITheme.inputFont());
        claimArea.setForeground(UITheme.TEXT_COLOR);
        claimArea.setBackground(UITheme.INPUT_BG_COLOR);
        claimArea.setCaretColor(UITheme.TEXT_COLOR);
        claimArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane scrollPane = new JScrollPane(claimArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(UITheme.TEXT_COLOR);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonRow.setOpaque(false);
        buttonRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JButton refreshButton = UITheme.createRoundedActionButton("Refresh");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        buttonRow.add(refreshButton);
        buttonRow.add(backButton);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(14));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(buttonRow);

        background.add(card);
        add(background);

        refreshButton.addActionListener(e -> displayMyClaims());
        backButton.addActionListener(e -> dispose());

        displayMyClaims();
    }

    private void displayMyClaims() {
        claimArea.setText("");
        ClaimManager manager = UMFindApp.claimManager;
        int myClaimCount = 0;

        for (int i = 0; i < manager.getClaimCount(); i++) {
            Claim claim = manager.getClaimAt(i);

            // Check if claim belongs to this student
            if (claim.getMatricNumber().equalsIgnoreCase(studentName)) {
                ItemReport item = UMFindApp.reportManager.findByID(claim.getItemID());
                claimArea.append("Claim ID: " + claim.getClaimID() + "\n");
                claimArea.append("Item ID: " + claim.getItemID() + "\n");
                if (item != null) {
                    claimArea.append("Item Name: " + item.getItemName() + "\n");
                } else {
                    claimArea.append("Item Name: Unknown\n");
                }
                claimArea.append("Proof: " + claim.getProof() + "\n");
                claimArea.append("Status: " + claim.getStatus() + "\n");
                claimArea.append("================================\n\n");
                myClaimCount++;
            }
        }

        if (myClaimCount == 0) {
            claimArea.setText("You have not submitted any claims yet.");
            statusLabel.setText("0 claims found");
        } else {
            claimArea.append("Total claims submitted: " + myClaimCount);
            statusLabel.setText("Showing " + myClaimCount + (myClaimCount == 1 ? " claim" : " claims"));
        }
    }
}