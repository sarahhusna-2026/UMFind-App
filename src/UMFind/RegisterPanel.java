/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel {

    private final JTextField nameField;
    private final JTextField usernameField;
    private final JTextField phoneField;
    private final JTextField matricField;
    private final JPasswordField passwordField;
    private final JPasswordField confirmPasswordField;
    private final JLabel statusLabel;
    private final Runnable onBack;

    public RegisterPanel(Runnable onBack) {
        this.onBack = onBack;

        setLayout(new GridBagLayout());
        setOpaque(false);

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(360, 535));
        card.setMaximumSize(new Dimension(360, 535));

        JLabel title = new JLabel("Create Account", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = UITheme.createSoftTextField("Full Name");
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = UITheme.createSoftTextField("Username");
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        phoneField = UITheme.createSoftTextField("Phone Number");
        phoneField.setAlignmentX(Component.CENTER_ALIGNMENT);

        matricField = UITheme.createSoftTextField("Matric Number");
        matricField.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = UITheme.createSoftPasswordField("Password");
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        confirmPasswordField = UITheme.createSoftPasswordField("Confirm Password");
        confirmPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Inline status message label positioned right above the Register button
        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton registerButton = UITheme.createRoundedActionButton("Register");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        card.add(title);
        card.add(Box.createVerticalStrut(14));
        card.add(nameField);
        card.add(Box.createVerticalStrut(8));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(8));
        card.add(phoneField);
        card.add(Box.createVerticalStrut(8));
        card.add(matricField);
        card.add(Box.createVerticalStrut(8));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(8));
        card.add(confirmPasswordField);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(registerButton);
        card.add(Box.createVerticalStrut(8));
        card.add(backButton);

        add(card);

        registerButton.addActionListener(e -> register());
        backButton.addActionListener(e -> goBack());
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

    public void clearFields() {
        nameField.setText("");
        usernameField.setText("");
        phoneField.setText("");
        matricField.setText("");
        passwordField.setText("");
        confirmPasswordField.setText("");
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

    private void register() {
        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String phone = phoneField.getText().trim();
        String matric = matricField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Check empty fields
        if (name.isEmpty() || username.isEmpty() || phone.isEmpty() || matric.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {
            showError("Please fill in all fields!");
            return;
        }

        // Check password
        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match!");
            return;
        }

        // Register user
        int oldCount = UMFindApp.userManager.getUserCount();
        UMFindApp.userManager.registerUser(name, username, password, phone, matric);
        int newCount = UMFindApp.userManager.getUserCount();

        // Check whether registration succeeded
        if (newCount > oldCount) {
            UMFindApp.fileManager.saveUsers(UMFindApp.userManager);
            showSuccess("Registration successful!");
            Timer delay = new Timer(900, e -> goBack());
            delay.setRepeats(false);
            delay.start();
        } else {
            showError("Registration failed! Username may already exist.");
        }
    }
}