/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MyReportFrame extends JFrame {

    private static final long MAX_PROOF_BYTES = 5L * 1024L * 1024L; // 5 MB

    private final JTextArea reportArea;
    private final JComboBox<String> reportBox;
    private final JPanel proofRow;
    private final JLabel proofFileLabel;
    private final JLabel statusLabel;

    private final ItemReport[] myReports = new ItemReport[100];
    private int reportCount = 0;

    private final String studentName;
    private File selectedProofFile;

    public MyReportFrame(String studentName) {
        this.studentName = studentName;

        setTitle("My Reports - UMFind");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(520, 575));
        card.setMaximumSize(new Dimension(520, 575));

        // Title
        JLabel titleLabel = new JLabel("My Item Reports", JLabel.CENTER);
        titleLabel.setFont(UITheme.titleFont());
        titleLabel.setForeground(UITheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Report selection
        reportBox = new JComboBox<>();
        reportBox.setFont(UITheme.inputFont());
        reportBox.setForeground(UITheme.TEXT_COLOR);
        reportBox.setBackground(UITheme.INPUT_BG_COLOR);
        reportBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reportBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        // Report details
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);
        reportArea.setFont(UITheme.inputFont());
        reportArea.setForeground(UITheme.TEXT_COLOR);
        reportArea.setBackground(UITheme.INPUT_BG_COLOR);
        reportArea.setCaretColor(UITheme.TEXT_COLOR);
        reportArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add Photo Proof row placed right above the buttons (only visible for FOUND items)
        proofRow = new JPanel(new BorderLayout(8, 0));
        proofRow.setOpaque(false);
        proofRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        proofRow.setVisible(false);

        proofFileLabel = new JLabel("Proof: None (max 5MB)");
        proofFileLabel.setFont(UITheme.inputFont());
        proofFileLabel.setForeground(UITheme.TEXT_COLOR);

        JButton addProofButton = UITheme.createRoundedActionButton("Add Photo Proof");
        addProofButton.setPreferredSize(new Dimension(150, 38));
        addProofButton.setMaximumSize(new Dimension(150, 38));

        proofRow.add(proofFileLabel, BorderLayout.CENTER);
        proofRow.add(addProofButton, BorderLayout.EAST);

        // Inline status feedback
        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Primary action buttons
        JPanel actionRow = new JPanel(new GridLayout(1, 2, 10, 0));
        actionRow.setOpaque(false);
        actionRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JButton returnedButton = UITheme.createRoundedActionButton("Mark as Returned");
        JButton refreshButton = UITheme.createRoundedActionButton("Refresh");

        actionRow.add(returnedButton);
        actionRow.add(refreshButton);

        // Back button
        JButton backButton = UITheme.createRoundedActionButton("Back");
        backButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(reportBox);
        card.add(Box.createVerticalStrut(12));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(10));
        card.add(proofRow);
        card.add(Box.createVerticalStrut(6));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(actionRow);
        card.add(Box.createVerticalStrut(8));
        card.add(backButton);

        background.add(card);
        add(background);

        // Button & selection actions
        reportBox.addActionListener(e -> {
            clearProofSelection();
            displaySelectedReport();
        });
        addProofButton.addActionListener(e -> addPhotoProof());
        returnedButton.addActionListener(e -> markReturned());
        refreshButton.addActionListener(e -> {
            clearProofSelection();
            loadMyReports();
        });
        backButton.addActionListener(e -> dispose());

        loadMyReports();
    }

    private void clearProofSelection() {
        selectedProofFile = null;
        if (proofFileLabel != null) {
            proofFileLabel.setText("Proof: None (max 5MB)");
        }
    }

    private void updateProofRowVisibility(ItemReport item) {
        boolean showProof = item != null && "FOUND".equalsIgnoreCase(item.getReportType());
        proofRow.setVisible(showProof);
        cardRevalidate();
    }

    private void cardRevalidate() {
        revalidate();
        repaint();
    }

    private void showError(String message) {
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setText(message);
    }

    private void showSuccess(String message) {
        statusLabel.setForeground(new Color(24, 125, 55));
        statusLabel.setText(message);
    }

    private void showInfo(String message) {
        statusLabel.setForeground(UITheme.TEXT_COLOR);
        statusLabel.setText(message);
    }

    // Load reports belonging to the student
    private void loadMyReports() {
        reportBox.removeAllItems();
        reportCount = 0;
        statusLabel.setText(" ");
        ReportManager manager = UMFindApp.reportManager;

        for (int i = 0; i < manager.getReportCount(); i++) {
            ItemReport item = manager.getReportAt(i);

            // Check report owner
            if (item.getReportedBy() != null && item.getReportedBy().equalsIgnoreCase(studentName)) {
                myReports[reportCount] = item;
                reportBox.addItem(item.getItemID() + " - " + item.getItemName() + " (" + item.getReportType() + ")");
                reportCount++;
            }
        }

        if (reportCount == 0) {
            updateProofRowVisibility(null);
            reportArea.setText("You have not submitted any reports yet.");
            showInfo("0 reports found");
        } else {
            showInfo("Loaded " + reportCount + (reportCount == 1 ? " report" : " reports"));
            displaySelectedReport();
        }
    }

    // Automatically display selected report
    private void displaySelectedReport() {
        int selectedIndex = reportBox.getSelectedIndex();
        if (selectedIndex == -1 || selectedIndex >= reportCount) {
            updateProofRowVisibility(null);
            return;
        }

        ItemReport item = myReports[selectedIndex];
        updateProofRowVisibility(item);
        String reporterName = item.getReportedBy();

        // 1. Check if it was a walk-in report registered by an admin
        ItemWhereaboutStore.WalkInContact walkIn = ItemWhereaboutStore.getWalkInContact(item.getItemID());
        if (walkIn != null && !walkIn.studentName.isEmpty()) {
            reporterName = walkIn.studentName;
        } else if (UMFindApp.userManager != null && item.getReportedBy() != null) {
            // 2. Look up the user in UserManager by matric number, username, or name
            String target = item.getReportedBy().trim();
            for (int i = 0; i < UMFindApp.userManager.getUserCount(); i++) {
                User u = UMFindApp.userManager.getUserAt(i);
                if (u != null && u.getName() != null && u.getName().trim().isEmpty()
                        && (u.getMatricNumber() != null && u.getMatricNumber().trim().equalsIgnoreCase(target))
                        || (u.getUsername() != null && u.getUsername().trim().equalsIgnoreCase(target)) 
                        || (u.getName().trim().equalsIgnoreCase(target))) {
                    reporterName = u.getName().trim();
                    break;
                }
            }
        }

        reportArea.setText("");
        reportArea.append("Item ID: " + item.getItemID() + "\n");
        reportArea.append("Item Name: " + item.getItemName() + "\n");
        reportArea.append("Category: " + item.getCategory() + "\n");
        reportArea.append("Description: " + item.getDescription() + "\n");
        reportArea.append("Location: " + item.getLocation() + "\n");
        reportArea.append("Type: " + item.getReportType() + "\n");
        reportArea.append("Status: " + item.getStatus() + "\n");
        reportArea.append("Reported By: " + reporterName + "\n");
    }

    private void addPhotoProof() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Add Return Proof Photo (max 5MB)");

        int result = chooser.showOpenDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        if (file == null || !file.exists() || !file.isFile()) {
            showError("Selected proof file is not valid!");
            return;
        }

        if (file.length() > MAX_PROOF_BYTES) {
            showError("Proof photo must be 5 MB or smaller!");
            return;
        }

        selectedProofFile = file;
        proofFileLabel.setText("Proof: " + file.getName());
        statusLabel.setText(" ");
    }

    // Update report status
    private void markReturned() {
        int selectedIndex = reportBox.getSelectedIndex();
        if (selectedIndex == -1) {
            showError("Please select a report!");
            return;
        }

        ItemReport item = myReports[selectedIndex];
        if (!item.getStatus().equals("ACTIVE")) {
            showError("This report is already inactive!");
            return;
        }

        boolean isFoundItem = "FOUND".equalsIgnoreCase(item.getReportType());
        if (isFoundItem) {
            if (selectedProofFile == null) {
                showError("Please Add Photo Proof max 5MB) ");
                return;
            }
            if (!selectedProofFile.exists() || !selectedProofFile.isFile() 
                    || selectedProofFile.length() > MAX_PROOF_BYTES) {
                showError("Selected proof photo is invalid or exceeds 5 MB!");
                return;
            }
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to mark this item as returned?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            if (selectedProofFile != null && item instanceof FoundItem) {
                ((FoundItem) item).setPhotoPath(selectedProofFile.getAbsolutePath());
            }
            UMFindApp.reportManager.updateStatus(item.getItemID(), "RETURNED");
            if (isFoundItem) {
                GoodDeedsStore.markReturnedByUser(item.getItemID());
            }
            UMFindApp.fileManager.saveReports(UMFindApp.reportManager);
            String savedProofName = selectedProofFile != null ? selectedProofFile.getName() : null;
            clearProofSelection();
            loadMyReports();
            reportArea.setText("Item status has been updated to RETURNED."
                    + (savedProofName != null ? "\nProof File: " + savedProofName : ""));
            showSuccess("Item status updated successfully!");
        }
    }
}