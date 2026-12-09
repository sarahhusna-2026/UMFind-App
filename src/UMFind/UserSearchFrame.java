/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class UserSearchFrame extends JFrame {

    private final List<User> displayedUsers = new ArrayList<>();
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> userList;
    private final JTextField searchField;
    private final JTextArea userInfoArea;
    private final JPasswordField passwordField;
    private final JTextField phoneField;
    private final JLabel statusLabel;

    public UserSearchFrame() {
        setTitle("Manage Users - UMFind Admin");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(680, 605));
        card.setMaximumSize(new Dimension(680, 605));

        JLabel title = new JLabel("All User Accounts", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Search bar row
        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        searchField = UITheme.createSoftTextField("Search by name, matrics ID, username, or phone number...");

        JButton clearButton = UITheme.createRoundedActionButton("Clear");
        clearButton.setPreferredSize(new Dimension(95, 40));
        clearButton.setMaximumSize(new Dimension(95, 40));

        searchRow.add(searchField, BorderLayout.CENTER);
        searchRow.add(clearButton, BorderLayout.EAST);

        // User list
        userList = new JList<>(listModel);
        userList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        userList.setFont(UITheme.inputFont());
        userList.setForeground(UITheme.TEXT_COLOR);
        userList.setBackground(UITheme.INPUT_BG_COLOR);
        userList.setSelectionBackground(UITheme.BUTTON_BG_COLOR);
        userList.setSelectionForeground(UITheme.BUTTON_TEXT_COLOR);

        JScrollPane listScroll = new JScrollPane(userList);
        listScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Existing Accounts (Select a user to edit password or phone number)",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        listScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        listScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 165));

        // Read-only account summary
        userInfoArea = new JTextArea();
        userInfoArea.setEditable(false);
        userInfoArea.setLineWrap(true);
        userInfoArea.setWrapStyleWord(true);
        userInfoArea.setFont(UITheme.inputFont());
        userInfoArea.setForeground(UITheme.TEXT_COLOR);
        userInfoArea.setBackground(UITheme.INPUT_BG_COLOR);
        userInfoArea.setCaretColor(UITheme.TEXT_COLOR);
        userInfoArea.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JScrollPane infoScroll = new JScrollPane(userInfoArea);
        infoScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Account Details (Read-Only)",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        infoScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

        // Editable fields: Password and Phone Number only
        JPanel editGrid = new JPanel(new GridLayout(1, 2, 10, 0));
        editGrid.setOpaque(false);
        editGrid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));

        passwordField = new JPasswordField();
        passwordField.setFont(UITheme.inputFont());
        passwordField.setForeground(UITheme.TEXT_COLOR);
        passwordField.setBackground(UITheme.INPUT_BG_COLOR);
        passwordField.setCaretColor(UITheme.TEXT_COLOR);
        passwordField.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "New Password (leave blank to keep)",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 11),
                UITheme.TEXT_COLOR
        ));

        phoneField = new JTextField();
        phoneField.setFont(UITheme.inputFont());
        phoneField.setForeground(UITheme.TEXT_COLOR);
        phoneField.setBackground(UITheme.INPUT_BG_COLOR);
        phoneField.setCaretColor(UITheme.TEXT_COLOR);
        phoneField.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Phone Number",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 11),
                UITheme.TEXT_COLOR
        ));

        editGrid.add(passwordField);
        editGrid.add(phoneField);

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(UITheme.TEXT_COLOR);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Action buttons: Save Changes + Back
        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonRow.setOpaque(false);
        buttonRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JButton saveButton = UITheme.createRoundedActionButton("Save Changes");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        buttonRow.add(saveButton);
        buttonRow.add(backButton);

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(searchRow);
        card.add(Box.createVerticalStrut(10));
        card.add(listScroll);
        card.add(Box.createVerticalStrut(10));
        card.add(infoScroll);
        card.add(Box.createVerticalStrut(10));
        card.add(editGrid);
        card.add(Box.createVerticalStrut(6));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(buttonRow);

        background.add(card);
        add(background);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshUserList();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshUserList();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshUserList();
            }
        });

        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshUserList();
        });

        userList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                populateSelectedUser();
            }
        });

        saveButton.addActionListener(e -> saveSelectedUserChanges());
        backButton.addActionListener(e -> dispose());

        refreshUserList();
        setVisible(true);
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

    private void refreshUserList() {
        String query = searchField.getText().trim().toLowerCase();
        displayedUsers.clear();
        listModel.clear();

        UserManager manager = UMFindApp.userManager;
        if (manager != null) {
            for (int i = 0; i < manager.getUserCount(); i++) {
                User u = manager.getUserAt(i);
                if (u == null) {
                    continue;
                }
                String combined = (safe(u.getName()) + " "
                        + safe(u.getMatricNumber()) + " "
                        + safe(u.getUsername()) + " "
                        + safe(u.getPhoneNumber())).toLowerCase();

                if (query.isEmpty() || combined.contains(query)) {
                    displayedUsers.add(u);
                    String matricDisplay = safe(u.getMatricNumber()).isEmpty() ? "-" : u.getMatricNumber().trim();
                    String phoneDisplay = safe(u.getPhoneNumber()).isEmpty() ? "-" : u.getPhoneNumber().trim();
                    listModel.addElement(safe(u.getName()) + " | Matric: " + matricDisplay
                            + " | @" + safe(u.getUsername()) + " | Phone: " + phoneDisplay);
                }
            }
        }

        if (displayedUsers.isEmpty()) {
            userInfoArea.setText("No matching user accounts found.");
            passwordField.setText("");
            phoneField.setText("");
            showInfo("0 users found");
        } else {
            userList.setSelectedIndex(0);
            showInfo("Showing " + displayedUsers.size() + (displayedUsers.size() == 1 ? " user" : " users"));
        }
    }

    private void populateSelectedUser() {
        int idx = userList.getSelectedIndex();
        if (idx < 0 || idx >= displayedUsers.size()) {
            userInfoArea.setText("");
            passwordField.setText("");
            phoneField.setText("");
            return;
        }

        User u = displayedUsers.get(idx);
        userInfoArea.setText(
                "User ID: " + u.getUserID()
                + "   |   Role: " + safe(u.getRole()) + "\n"
                + "Name: " + safe(u.getName())
                + "   |   Username: " + safe(u.getUsername()) + "\n"
                + "Matric ID: " + (safe(u.getMatricNumber()).isEmpty() ? "N/A" : u.getMatricNumber().trim())
        );
        passwordField.setText("");
        phoneField.setText(safe(u.getPhoneNumber()));
    }

    private void saveSelectedUserChanges() {
        int idx = userList.getSelectedIndex();
        if (idx < 0 || idx >= displayedUsers.size()) {
            showError("Please select a user account first!");
            return;
        }

        User u = displayedUsers.get(idx);
        String newPassword = new String(passwordField.getPassword()).trim();
        String newPhone = phoneField.getText().trim();

        if (newPhone.isEmpty()) {
            showError("Phone number cannot be empty!");
            return;
        }

        boolean passwordChanged = false;
        if (!newPassword.isEmpty()) {
            updateUserPassword(u, newPassword);
            passwordChanged = true;
        }

        u.setPhoneNumber(newPhone);
        persistUsersIfAvailable();

        int keepIndex = idx;
        refreshUserList();
        if (keepIndex < displayedUsers.size()) {
            userList.setSelectedIndex(keepIndex);
        }

        if (passwordChanged) {
            showSuccess("Updated phone number and password for @" + u.getUsername() + " (use new password on next login).");
        } else {
            showSuccess("Updated phone number for @" + u.getUsername() + ".");
        }
    }

    private void updateUserPassword(User user, String newPassword) {
        try {
            Method setter = User.class.getMethod("setPassword", String.class);
            setter.invoke(user, newPassword);
        } catch (Exception e) {
            try {
                java.lang.reflect.Field field = User.class.getDeclaredField("password");
                field.setAccessible(true);
                field.set(user, newPassword);
            } catch (Exception ignored) {
            }
        }
    }

    private void persistUsersIfAvailable() {
        if (UMFindApp.fileManager == null || UMFindApp.userManager == null) {
            return;
        }
        try {
            Method saveUsers = UMFindApp.fileManager.getClass().getMethod("saveUsers", UserManager.class);
            saveUsers.invoke(UMFindApp.fileManager, UMFindApp.userManager);
        } catch (Exception ignored) {
        }
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}