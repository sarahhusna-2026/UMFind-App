/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ClaimFrame extends JFrame {

    private static class FoundItemOption {
        private final ItemReport report;

        FoundItemOption(ItemReport report) {
            this.report = report;
        }

        int getItemID() {
            return report.getItemID();
        }

        boolean matches(String query) {
            if (query.isEmpty()) {
                return true;
            }
            String combined = (report.getItemID() + " "
                    + safe(report.getItemName()) + " "
                    + safe(report.getCategory()) + " "
                    + safe(report.getLocation()) + " "
                    + safe(report.getDescription())).toLowerCase();
            return combined.contains(query);
        }

        private String safe(String value) {
            return value == null ? "" : value;
        }

        @Override
        public String toString() {
            String loc = (report.getLocation() == null || report.getLocation().isEmpty())
                    ? ""
                    : " — " + report.getLocation();
            return "#" + report.getItemID() + " | " + report.getItemName()
                    + " (" + report.getCategory() + ")" + loc;
        }
    }

    private final List<FoundItemOption> allAvailableItems = new ArrayList<>();
    private final DefaultListModel<FoundItemOption> listModel = new DefaultListModel<>();
    private final JList<FoundItemOption> foundItemList;
    private final JTextField searchFoundField;
    private final JTextField itemIDField;
    private final JTextArea proofArea;
    private final JLabel statusLabel;
    private final String studentName;

    public ClaimFrame(String studentName) {
        this.studentName = studentName;

        setTitle("Claim Item - UMFind");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(430, 595));
        card.setMaximumSize(new Dimension(430, 595));

        JLabel titleLabel = new JLabel("Claim a Found Item", JLabel.CENTER);
        titleLabel.setFont(UITheme.titleFont());
        titleLabel.setForeground(UITheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Search box to filter available FOUND & ACTIVE items
        searchFoundField = UITheme.createSoftTextField("Search found items by ID, name, category, or location...");
        searchFoundField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Selectable list of found items
        foundItemList = new JList<>(listModel);
        foundItemList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        foundItemList.setFont(UITheme.inputFont());
        foundItemList.setForeground(UITheme.TEXT_COLOR);
        foundItemList.setBackground(UITheme.INPUT_BG_COLOR);
        foundItemList.setSelectionBackground(UITheme.BUTTON_BG_COLOR);
        foundItemList.setSelectionForeground(UITheme.BUTTON_TEXT_COLOR);

        JScrollPane listScrollPane = new JScrollPane(foundItemList);
        listScrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Available Found Items (Click to select ID)",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        listScrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        listScrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        // Item ID input (auto-filled when clicking list, or editable directly)
        itemIDField = UITheme.createSoftTextField("Item ID");
        itemIDField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Proof of ownership area
        proofArea = new JTextArea(4, 20);
        proofArea.setLineWrap(true);
        proofArea.setWrapStyleWord(true);
        proofArea.setFont(UITheme.inputFont());
        proofArea.setForeground(UITheme.TEXT_COLOR);
        proofArea.setBackground(UITheme.INPUT_BG_COLOR);
        proofArea.setCaretColor(UITheme.TEXT_COLOR);
        proofArea.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JScrollPane proofScrollPane = new JScrollPane(proofArea);
        proofScrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Proof of Ownership",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        proofScrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        proofScrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton submitButton = UITheme.createRoundedActionButton("Submit Claim");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(searchFoundField);
        card.add(Box.createVerticalStrut(8));
        card.add(listScrollPane);
        card.add(Box.createVerticalStrut(10));
        card.add(itemIDField);
        card.add(Box.createVerticalStrut(10));
        card.add(proofScrollPane);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(submitButton);
        card.add(Box.createVerticalStrut(8));
        card.add(backButton);

        background.add(card);
        add(background);

        // Live search listener
        searchFoundField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterFoundItems();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterFoundItems();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterFoundItems();
            }
        });

        // Clicking an item in the list populates the Item ID field
        foundItemList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                FoundItemOption selected = foundItemList.getSelectedValue();
                if (selected != null) {
                    itemIDField.setText(String.valueOf(selected.getItemID()));
                    statusLabel.setText(" ");
                }
            }
        });

        submitButton.addActionListener(e -> submitClaim());
        backButton.addActionListener(e -> dispose());

        loadAvailableFoundItems();
    }

    private boolean isOwnItem(ItemReport item) {
        if (item == null || item.getReportedBy() == null || studentName == null) {
            return false;
        }
        return item.getReportedBy().trim().equalsIgnoreCase(studentName.trim());
    }

    private void loadAvailableFoundItems() {
        allAvailableItems.clear();
        ReportManager manager = UMFindApp.reportManager;
        if (manager != null) {
            for (int i = 0; i < manager.getReportCount(); i++) {
                ItemReport item = manager.getReportAt(i);
                if (item != null
                        && !isOwnItem(item)
                        && "FOUND".equalsIgnoreCase(item.getReportType())
                        && "ACTIVE".equalsIgnoreCase(item.getStatus())) {
                    allAvailableItems.add(new FoundItemOption(item));
                }
            }
        }
        filterFoundItems();
    }

    private void filterFoundItems() {
        String query = searchFoundField.getText().trim().toLowerCase();
        listModel.clear();
        for (FoundItemOption option : allAvailableItems) {
            if (option.matches(query)) {
                listModel.addElement(option);
            }
        }
    }

    private void showError(String message) {
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setText(message);
    }

    private void showSuccess(String message) {
        statusLabel.setForeground(new Color(24, 125, 55));
        statusLabel.setText(message);
    }

    private void submitClaim() {
        String itemIDText = itemIDField.getText().trim();
        String proof = proofArea.getText().trim();

        if (itemIDText.isEmpty() || proof.isEmpty()) {
            showError("Please fill in all fields!");
            return;
        }

        int itemID;
        try {
            itemID = Integer.parseInt(itemIDText);
        } catch (NumberFormatException e) {
            showError("Item ID must be a number!");
            return;
        }

        if (UMFindApp.claimManager.hasDuplicateClaim(itemID, studentName)) {
            showError("You have already submitted a claim for this item!");
            return;
        }

        ItemReport item = UMFindApp.reportManager.findByID(itemID);

        if (item == null) {
            showError("Item ID not found!");
            return;
        }

        if (isOwnItem(item)) {
            showError("You cannot claim an item that you submitted yourself!");
            return;
        }

        if (!item.getReportType().equals("FOUND")) {
            showError("You can only claim found items!");
            return;
        }

        if (!item.getStatus().equals("ACTIVE")) {
            showError("This item is no longer available!");
            return;
        }

        int claimID = UMFindApp.claimManager.generateClaimID();
        Claim claim = new Claim(claimID, itemID, studentName, proof);

        UMFindApp.claimManager.addClaim(claim);
        UMFindApp.fileManager.saveClaims(UMFindApp.claimManager);
        showSuccess("Claim submitted successfully! Status: PENDING review.");

        Timer delay = new Timer(800, e -> dispose());
        delay.setRepeats(false);
        delay.start();
    }
}