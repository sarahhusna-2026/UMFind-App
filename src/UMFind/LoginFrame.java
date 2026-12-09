/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private static final String LOGIN_CARD = "LOGIN";
    private static final String REGISTER_CARD = "REGISTER";
    private static final String DASHBOARD_CARD = "DASHBOARD";

    private final CardLayout cardLayout;
    private final JPanel cardContainer;
    private final RegisterPanel registerPanel;
    private final DashboardFrame dashboardPanel;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel statusLabel;

    public LoginFrame() {
        setTitle("UMFind - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        UITheme.applyFrameSettings(this);

        cardLayout = new CardLayout();
        cardContainer = new JPanel(cardLayout);
        registerPanel = new RegisterPanel(this::showLoginView);
        dashboardPanel = new DashboardFrame(ignored -> showLoginView());

        cardContainer.add(createLoginView(), LOGIN_CARD);
        cardContainer.add(registerPanel, REGISTER_CARD);
        cardContainer.add(dashboardPanel, DASHBOARD_CARD);

        add(cardContainer);
        showLoginView();
    }

    private JPanel createLoginView() {
        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(340, 390));
        card.setMaximumSize(new Dimension(340, 390));

        JLabel title = new JLabel("UMFind", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Campus Lost & Found", JLabel.CENTER);
        subtitle.setFont(UITheme.subtitleFont());
        subtitle.setForeground(UITheme.TEXT_COLOR);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = UITheme.createSoftTextField("Username");
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = UITheme.createSoftPasswordField("Password");
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton loginButton = UITheme.createRoundedActionButton("Login");
        JButton registerButton = UITheme.createRoundedActionButton("Register");

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(18));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(12));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(10));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(loginButton);
        card.add(Box.createVerticalStrut(10));
        card.add(registerButton);

        background.add(card);

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> showRegisterView());

        return background;
    }

    private void showError(String message) {
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setText(message);
    }

    private void showSuccess(String message) {
        statusLabel.setForeground(new Color(24, 125, 55));
        statusLabel.setText(message);
    }

    private void showLoginView() {
        if (usernameField != null) {
            usernameField.setText("");
        }
        if (passwordField != null) {
            passwordField.setText("");
        }
        if (statusLabel != null) {
            statusLabel.setText(" ");
        }
        setTitle("UMFind - Login");
        cardLayout.show(cardContainer, LOGIN_CARD);
        cardContainer.revalidate();
        cardContainer.repaint();
    }

    private void showRegisterView() {
        registerPanel.clearFields();
        setTitle("UMFind - Register");
        cardLayout.show(cardContainer, REGISTER_CARD);
        cardContainer.revalidate();
        cardContainer.repaint();
    }

    private void showDashboardView(User user) {
        dashboardPanel.setUser(user);
        setTitle("UMFind - Dashboard");
        cardLayout.show(cardContainer, DASHBOARD_CARD);
        cardContainer.revalidate();
        cardContainer.repaint();
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter username and password!");
            return;
        }

        User user = UMFindApp.userManager.login(username, password);
        if (user != null) {
            showSuccess("Welcome, " + user.getName() + "!");
            Timer delay = new Timer(400, e -> showDashboardView(user));
            delay.setRepeats(false);
            delay.start();
        } else {
            showError("Invalid username or password!");
        }
    }
}