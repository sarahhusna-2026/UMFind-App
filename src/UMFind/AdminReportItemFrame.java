/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AdminReportItemFrame extends JFrame {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final JTextField nameField;
    private final JComboBox<String> categoryBox;
    private final JTextField specifyField;
    private final JTextArea descriptionArea;
    private final JTextField locationField;
    private final JComboBox<String> typeBox;
    private final JTextField studentNameField;
    private final JTextField matricsField;
    private final JTextField phoneField;
    private final JLabel statusLabel;
    private final String currentDateText;

    public AdminReportItemFrame() {
        setTitle("Admin - Report Lost & Found Item");
        setSize(900, 740);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        currentDateText = LocalDate.now().format(DATE_FORMAT);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(450, 675));
        card.setMaximumSize(new Dimension(450, 675));

        JLabel title = new JLabel("Lost and Found Item", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel dateLabel = new JLabel(currentDateText, JLabel.CENTER);
        dateLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        dateLabel.setForeground(UITheme.TEXT_COLOR);
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = UITheme.createSoftTextField("Item Name");
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] categories = {"Wallet", "Electronics", "Bag", "Keys", "Bottle", "Clothing", "Other"};
        categoryBox = new JComboBox<>(categories);
        categoryBox.setFont(UITheme.inputFont());
        categoryBox.setForeground(UITheme.TEXT_COLOR);
        categoryBox.setBackground(UITheme.INPUT_BG_COLOR);
        categoryBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        categoryBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        specifyField = UITheme.createSoftTextField("Specify category (e.g. Umbrella, Watch)");
        specifyField.setAlignmentX(Component.CENTER_ALIGNMENT);
        specifyField.setVisible(false);

        descriptionArea = new JTextArea(2, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(UITheme.inputFont());
        descriptionArea.setForeground(UITheme.TEXT_COLOR);
        descriptionArea.setBackground(UITheme.INPUT_BG_COLOR);
        descriptionArea.setCaretColor(UITheme.TEXT_COLOR);
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Description",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 11),
                UITheme.TEXT_COLOR
        ));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));

        locationField = UITheme.createSoftTextField("Location");
        locationField.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] types = {"LOST", "FOUND"};
        typeBox = new JComboBox<>(types);
        typeBox.setFont(UITheme.inputFont());
        typeBox.setForeground(UITheme.TEXT_COLOR);
        typeBox.setBackground(UITheme.INPUT_BG_COLOR);
        typeBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        typeBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        studentNameField = UITheme.createSoftTextField("Student Name");
        studentNameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        matricsField = UITheme.createSoftTextField("Matrics ID");
        matricsField.setAlignmentX(Component.CENTER_ALIGNMENT);

        phoneField = UITheme.createSoftTextField("Phone Number");
        phoneField.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton submitButton = UITheme.createRoundedActionButton("Submit");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        card.add(title);
        card.add(Box.createVerticalStrut(2));
        card.add(dateLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(nameField);
        card.add(Box.createVerticalStrut(6));
        card.add(categoryBox);
        card.add(Box.createVerticalStrut(4));
        card.add(specifyField);
        card.add(Box.createVerticalStrut(6));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(6));
        card.add(locationField);
        card.add(Box.createVerticalStrut(6));
        card.add(typeBox);
        card.add(Box.createVerticalStrut(6));
        card.add(studentNameField);
        card.add(Box.createVerticalStrut(6));
        card.add(matricsField);
        card.add(Box.createVerticalStrut(6));
        card.add(phoneField);
        card.add(Box.createVerticalStrut(4));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(submitButton);
        card.add(Box.createVerticalStrut(6));
        card.add(backButton);

        background.add(card);
        add(background);

        categoryBox.addActionListener(e -> toggleSpecifyField());
        submitButton.addActionListener(e -> submitAdminReport());
        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void toggleSpecifyField() {
        boolean isOther = "Other".equals(categoryBox.getSelectedItem());
        specifyField.setVisible(isOther);
        if (!isOther) {
            specifyField.setText("");
        }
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

    private void submitAdminReport() {
        String itemName = nameField.getText().trim();
        String selectedCategory = (String) categoryBox.getSelectedItem();
        String customSpec = specifyField.getText().trim();
        String description = descriptionArea.getText().trim();
        String location = locationField.getText().trim();
        String reportType = (String) typeBox.getSelectedItem();
        String studentName = studentNameField.getText().trim();
        String matricsId = matricsField.getText().trim().toUpperCase();
        String phoneNumber = phoneField.getText().trim();

        if (itemName.isEmpty() || description.isEmpty() || location.isEmpty()
                || studentName.isEmpty() || matricsId.isEmpty() || phoneNumber.isEmpty()) {
            showError("Please fill in all fields!");
            return;
        }

        if ("Other".equals(selectedCategory) && customSpec.isEmpty()) {
            showError("Please specify the 'Other' category!");
            return;
        }

        String finalCategory = "Other".equals(selectedCategory)
                ? "Other - " + customSpec
                : selectedCategory;

        String submittedTime = LocalTime.now().format(TIME_FORMAT);
        int itemID = UMFindApp.reportManager.generateItemID();

        ItemReport report;
        if ("FOUND".equalsIgnoreCase(reportType)) {
            FoundItem foundItem = new FoundItem(itemID, itemName, finalCategory, description, location, matricsId);
            foundItem.setReportDate(currentDateText);
            foundItem.setReportTime(submittedTime);
            report = foundItem;
        } else {
            LostItem lostItem = new LostItem(itemID, itemName, finalCategory, description, location, matricsId);
            lostItem.setReportDate(currentDateText);
            lostItem.setReportTime(submittedTime);
            report = lostItem;
        }

        try {
            UMFindApp.reportManager.addReport(report);
            // Automatically sets whereabout = "center" and marks as admin-entered (0 Good Deeds points)
            ItemWhereaboutStore.registerAdminItem(itemID, studentName, matricsId, phoneNumber);
            UMFindApp.fileManager.saveReports(UMFindApp.reportManager);

            showSuccess("Item added! Whereabout set to: center");
            Timer delay = new Timer(800, e -> dispose());
            delay.setRepeats(false);
            delay.start();
        } catch (InvalidItemException e) {
            showError(e.getMessage());
        }
    }
}