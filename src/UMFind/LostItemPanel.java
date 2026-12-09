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

public class LostItemPanel extends JPanel {

    private static final long MAX_PHOTO_BYTES = 5L * 1024L * 1024L; // 5 MB

    private final JTextField nameField;
    private final JComboBox<String> categoryBox;
    private final JTextField specifyField;
    private final JLabel dateLabel;
    private final JLabel photoFileLabel;
    private final JTextArea descriptionArea;
    private final JTextField locationField;
    private final JLabel statusLabel;
    private final Runnable onBack;

    private String studentName = "";
    private File selectedPhotoFile;
    private String currentDateText = "";

    public LostItemPanel(Runnable onBack) {
        this.onBack = onBack;

        setLayout(new GridBagLayout());
        setOpaque(false);

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(420, 620));
        card.setMaximumSize(new Dimension(420, 620));

        JLabel title = new JLabel("Report Lost Item", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Read-only automatic date shown on the lost item panel
        dateLabel = new JLabel("Date: ", JLabel.CENTER);
        dateLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        dateLabel.setForeground(UITheme.TEXT_COLOR);
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        refreshAutoDate();

        nameField = UITheme.createSoftTextField("Item Name");
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] categories = {"Wallet", "Electronics", "Bag", "Keys", "Bottle", "Clothing", "Other"};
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

        descriptionArea = new JTextArea(3, 20);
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
        scrollPane.setMaximumSize(new Dimension(Integer.MAX_VALUE, 82));

        locationField = UITheme.createSoftTextField("Last Seen Location");
        locationField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Photo chooser (any image/file up to 5 MB)
        JPanel photoRow = new JPanel(new BorderLayout(8, 0));
        photoRow.setOpaque(false);
        photoRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));

        photoFileLabel = new JLabel("Photo: None (max 5MB)");
        photoFileLabel.setFont(UITheme.inputFont());
        photoFileLabel.setForeground(UITheme.TEXT_COLOR);

        JButton choosePhotoButton = UITheme.createRoundedActionButton("Choose Photo");
        choosePhotoButton.setPreferredSize(new Dimension(135, 38));
        choosePhotoButton.setMaximumSize(new Dimension(135, 38));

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

        add(card);

        categoryBox.addActionListener(e -> toggleSpecifyField());
        choosePhotoButton.addActionListener(e -> choosePhoto());
        submitButton.addActionListener(e -> submitReport());
        backButton.addActionListener(e -> goBack());
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName == null ? "" : studentName;
    }

    public void resetForm() {
        refreshAutoDate();
        nameField.setText("");
        categoryBox.setSelectedIndex(0);
        specifyField.setText("");
        specifyField.setVisible(false);
        descriptionArea.setText("");
        locationField.setText("");
        selectedPhotoFile = null;
        photoFileLabel.setText("Photo: None (max 5MB)");
        statusLabel.setText(" ");
        revalidate();
        repaint();
    }

    private void refreshAutoDate() {
        currentDateText = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        dateLabel.setText("Date: " + currentDateText);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setPaint(new GradientPaint(0, 0, UITheme.GRADIENT_TOP, 0, getHeight(), UITheme.GRADIENT_BOTTOM));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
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

    private void choosePhoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Lost Item Photo (max 5MB)");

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
            showError("Photo size must be 5 MB or smaller!");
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

    private void goBack() {
        if (onBack != null) {
            onBack.run();
        }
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
            showError("Photo size must be 5 MB or smaller!");
            return;
        }

        String finalCategory = "Other".equals(selectedCategory)
                ? "Other - " + customSpec
                : selectedCategory;

        int itemID = UMFindApp.reportManager.generateItemID();
        LostItem lostItem = new LostItem(itemID, itemName, finalCategory, description, location, studentName);
        lostItem.setReportDate(currentDateText);
        lostItem.setReportTime(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        if (selectedPhotoFile != null) {
            lostItem.setPhotoPath(selectedPhotoFile.getAbsolutePath());
        }

        try {
            UMFindApp.reportManager.addReport(lostItem);
            UMFindApp.fileManager.saveReports(UMFindApp.reportManager);
            showSuccess("Lost item reported successfully!");
            Timer delay = new Timer(800, e -> goBack());
            delay.setRepeats(false);
            delay.start();
        } catch (InvalidItemException e) {
            showError(e.getMessage());
        }
    }
}