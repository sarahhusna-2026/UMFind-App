/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;

public class MatchingFrame extends JFrame {

    private final JComboBox<String> lostItemBox;
    private final JTextArea resultArea;
    private final JLabel statusLabel;
    private final ItemReport[] lostItems = new ItemReport[100];
    private int lostCount = 0;

    public MatchingFrame() {
        setTitle("AI Matching - UMFind");
        setSize(900,680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(490, 510));
        card.setMaximumSize(new Dimension(490, 510));

        JLabel titleLabel = new JLabel("AI Item Matching", JLabel.CENTER);
        titleLabel.setFont(UITheme.titleFont());
        titleLabel.setForeground(UITheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instructionLabel = new JLabel("Select your lost item to find possible matches:", JLabel.CENTER);
        instructionLabel.setFont(UITheme.subtitleFont());
        instructionLabel.setForeground(UITheme.TEXT_COLOR);
        instructionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        lostItemBox = new JComboBox<>();
        lostItemBox.setFont(UITheme.inputFont());
        lostItemBox.setForeground(UITheme.TEXT_COLOR);
        lostItemBox.setBackground(UITheme.INPUT_BG_COLOR);
        lostItemBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        lostItemBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setFont(UITheme.inputFont());
        resultArea.setForeground(UITheme.TEXT_COLOR);
        resultArea.setBackground(UITheme.INPUT_BG_COLOR);
        resultArea.setCaretColor(UITheme.TEXT_COLOR);
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel actionRow = new JPanel(new GridLayout(1, 3, 8, 0));
        actionRow.setOpaque(false);
        actionRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JButton matchButton = UITheme.createRoundedActionButton("Find Matches");
        JButton refreshButton = UITheme.createRoundedActionButton("Refresh");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        actionRow.add(matchButton);
        actionRow.add(refreshButton);
        actionRow.add(backButton);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(instructionLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(lostItemBox);
        card.add(Box.createVerticalStrut(12));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(actionRow);

        background.add(card);
        add(background);

        // Button actions
        matchButton.addActionListener(e -> findMatches());
        refreshButton.addActionListener(e -> loadLostItems());
        backButton.addActionListener(e -> dispose());

        loadLostItems();
        setVisible(true);
    }

    private void showError(String message) {
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setText(message);
    }

    private void showInfo(String message) {
        statusLabel.setForeground(UITheme.TEXT_COLOR);
        statusLabel.setText(message);
    }

    private void loadLostItems() {
        lostItemBox.removeAllItems();
        lostCount = 0;
        statusLabel.setText(" ");
        ReportManager manager = UMFindApp.reportManager;
        for (int i = 0; i < manager.getReportCount(); i++) {
            ItemReport item = manager.getReportAt(i);
            if (item.getReportType().equals("LOST") && item.getStatus().equals("ACTIVE")) {
                lostItems[lostCount] = item;
                lostItemBox.addItem(item.getItemID() + " - " + item.getItemName());
                lostCount++;
            }
        }
        resultArea.setText("Select a lost item and click Find Matches.");
    }

    private void findMatches() {
        int selectedIndex = lostItemBox.getSelectedIndex();
        if (selectedIndex == -1) {
            showError("No active lost items available!");
            return;
        }

        statusLabel.setText(" ");
        ItemReport lostItem = lostItems[selectedIndex];
        resultArea.setText("");
        int matchCount = 0;

        ReportManager manager = UMFindApp.reportManager;

        resultArea.append("LOST ITEM:\n");
        resultArea.append(lostItem.getItemName() + "\n");
        resultArea.append(lostItem.getDescription() + "\n");
        resultArea.append(lostItem.getLocation() + "\n\n");
        resultArea.append("POSSIBLE MATCHES:\n");
        resultArea.append("============================\n\n");

        for (int i = 0; i < manager.getReportCount(); i++) {
            ItemReport foundItem = manager.getReportAt(i);

            // Only compare with active found items
            if (foundItem.getReportType().equals("FOUND")
                    && foundItem.getStatus().equals("ACTIVE")) {

                // Calculate similarity score
                double score = UMFindApp.aiMatcher.calculateScore(lostItem, foundItem);

                // Show matches with score of 30% or higher
                if (score >= 30) {
                    resultArea.append("Item Name: " + foundItem.getItemName() + "\n");
                    resultArea.append("Category: " + foundItem.getCategory() + "\n");
                    resultArea.append("Description: " + foundItem.getDescription() + "\n");
                    resultArea.append("Location: " + foundItem.getLocation() + "\n");
                    resultArea.append("Match Score: " + String.format("%.2f", score) + "%\n");
                    resultArea.append("Item ID: " + foundItem.getItemID() + "\n");
                    resultArea.append("----------------------------\n\n");
                    matchCount++;
                }
            }
        }

        if (matchCount == 0) {
            resultArea.append("No possible matches found.\n");
            resultArea.append("Try searching again later!");
            showInfo("0 matches found");
        } else {
            resultArea.append("Total possible matches: " + matchCount);
            showInfo("Found " + matchCount + (matchCount == 1 ? " match" : " matches"));
        }
    }
}