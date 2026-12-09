/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class FoundItemFrame extends JFrame {

    private static final long MAX_PHOTO_BYTES = 5L * 1024L * 1024L; // 5 MB
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final JTextField nameField;
    private final JComboBox<String> categoryBox;
    private final JTextField specifyField;
    private final JLabel dateLabel;
    private final JLabel photoFileLabel;
    private final JTextArea descriptionArea;
    private final JTextField locationField;
    private final JLabel statusLabel;
    private final String studentName;

    private File selectedPhotoFile;
    private final String currentDateText;

    public FoundItemFrame(String studentName) {
        this.studentName = studentName;

        setTitle("Report Found Item");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        currentDateText = LocalDate.now().format(DATE_FORMAT);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(420, 615));
        card.setMaximumSize(new Dimension(420, 615));

        JLabel title = new JLabel("Report Found Item", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        dateLabel = new JLabel("Date: " + currentDateText, JLabel.CENTER);
        dateLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        dateLabel.setForeground(UITheme.TEXT_COLOR);
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = UITheme.createSoftTextField("Item Name");
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] categories = {
            "Wallet", "Electronics", "Bag",
            "Keys", "Bottle", "Clothing", "Other"
        };
        categoryBox = new JComboBox<>(categories);
        categoryBox.setFont(UITheme.inputFont());
        categoryBox.setForeground(UITheme.TEXT_COLOR);
        categoryBox.setBackground(UITheme.INPUT_BG_COLOR);
        categoryBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        categoryBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        // Specify box shown right below Category when "Other" is selected
        specifyField = UITheme.createSoftTextField("Specify category (e.g. Umbrella, Watch)");
        specifyField.setAlignmentX(Component.CENTER_ALIGNMENT);
        specifyField.setVisible(false);

        descriptionArea = new JTextArea(3, 15);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(UITheme.inputFont());
        descriptionArea.setForeground(UITheme.TEXT_COLOR);
        descriptionArea.setBackground(UITheme.INPUT_BG_COLOR);
        descriptionArea.setCaretColor(UITheme.TEXT_COLOR);
        descriptionArea.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JScrollPane scrollPane = new JScrollPane(descriptionArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Description",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 85));

        locationField = UITheme.createSoftTextField("Found Location");
        locationField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel photoRow = new JPanel(new BorderLayout(8, 0));
        photoRow.setOpaque(false);
        photoRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        photoFileLabel = new JLabel("Photo: None (max 5MB)");
        photoFileLabel.setFont(UITheme.inputFont());
        photoFileLabel.setForeground(UITheme.TEXT_COLOR);

        JButton choosePhotoButton = UITheme.createRoundedActionButton("Import Photo");
        choosePhotoButton.setPreferredSize(new Dimension(130, 38));
        choosePhotoButton.setMaximumSize(new Dimension(130, 38));

        photoRow.add(photoFileLabel, BorderLayout.CENTER);
        photoRow.add(choosePhotoButton, BorderLayout.EAST);

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton submitButton = UITheme.createRoundedActionButton("Submit Report");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(dateLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(nameField);
        card.add(Box.createVerticalStrut(8));
        card.add(categoryBox);
        card.add(Box.createVerticalStrut(6));
        card.add(specifyField);
        card.add(Box.createVerticalStrut(8));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(8));
        card.add(locationField);
        card.add(Box.createVerticalStrut(8));
        card.add(photoRow);
        card.add(Box.createVerticalStrut(6));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(submitButton);
        card.add(Box.createVerticalStrut(8));
        card.add(backButton);

        background.add(card);
        add(background);

        categoryBox.addActionListener(e -> toggleSpecifyField());
        choosePhotoButton.addActionListener(e -> importPhoto());
        submitButton.addActionListener(e -> submitReport());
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

    private void importPhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Import Photo (max 5MB)");

        int result = chooser.showOpenDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        if (file == null || !file.exists() || !file.isFile()) {
            showError("Selected file is not valid!");
            return;
        }

        if (file.length() > MAX_PHOTO_BYTES) {
            showError("Photo must not exceed 5 MB!");
            return;
        }

        selectedPhotoFile = file;
        photoFileLabel.setText("Photo: " + file.getName());
        statusLabel.setText(" ");
    }

    private void showError(String message) {
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setText(message);
    }

    private void showSuccess(String message) {
        statusLabel.setForeground(new Color(24, 125, 55));
        statusLabel.setText(message);
    }

    private void submitReport() {
        String itemName = nameField.getText().trim();
        String selectedCategory = (String) categoryBox.getSelectedItem();
        String description = descriptionArea.getText().trim();
        String location = locationField.getText().trim();
        String customSpec = specifyField.getText().trim();

        if (itemName.isEmpty() || description.isEmpty() || location.isEmpty()) {
            showError("Please fill in all fields!");
            return;
        }

        if ("Other".equals(selectedCategory) && customSpec.isEmpty()) {
            showError("Please specify the 'Other' category!");
            return;
        }

        if (selectedPhotoFile != null && selectedPhotoFile.length() > MAX_PHOTO_BYTES) {
            showError("Photo must not exceed 5 MB!");
            return;
        }

        String finalCategory = "Other".equals(selectedCategory)
                ? "Other - " + customSpec
                : selectedCategory;

        String submittedDate = LocalDate.now().format(DATE_FORMAT);
        String submittedTime = LocalTime.now().format(TIME_FORMAT);

        int itemID = UMFindApp.reportManager.generateItemID();
        FoundItem foundItem = new FoundItem(itemID, itemName, finalCategory, description, location, studentName);
        foundItem.setReportDate(submittedDate);
        foundItem.setReportTime(submittedTime);
        if (selectedPhotoFile != null) {
            foundItem.setPhotoPath(selectedPhotoFile.getAbsolutePath());
        }

        try {
            UMFindApp.reportManager.addReport(foundItem);
            ItemWhereaboutStore.registerUserFoundItem(itemID);
            UMFindApp.fileManager.saveReports(UMFindApp.reportManager);
            showSuccess("Found item reported successfully!");
            Timer delay = new Timer(800, e -> dispose());
            delay.setRepeats(false);
            delay.start();
        } catch (InvalidItemException e) {
            showError(e.getMessage());
        }
    }
}