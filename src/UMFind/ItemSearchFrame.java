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

public class ItemSearchFrame extends JFrame {

    private final List<ItemReport> displayedItems = new ArrayList<>();
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> itemList;
    private final JTextField searchField;
    private final JTextArea detailArea;
    private final JLabel statusLabel;

    public ItemSearchFrame() {
        setTitle("All System Items - UMFind Admin");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(680, 595));
        card.setMaximumSize(new Dimension(680, 595));

        JLabel title = new JLabel("All System Items", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Search row
        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        searchField = UITheme.createSoftTextField("Search by ID, name, category, location, type, or whereabout...");

        JButton clearSearchButton = UITheme.createRoundedActionButton("Clear");
        clearSearchButton.setPreferredSize(new Dimension(95, 40));
        clearSearchButton.setMaximumSize(new Dimension(95, 40));

        searchRow.add(searchField, BorderLayout.CENTER);
        searchRow.add(clearSearchButton, BorderLayout.EAST);

        // Full item list
        itemList = new JList<>(listModel);
        itemList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        itemList.setFont(UITheme.inputFont());
        itemList.setForeground(UITheme.TEXT_COLOR);
        itemList.setBackground(UITheme.INPUT_BG_COLOR);
        itemList.setSelectionBackground(UITheme.BUTTON_BG_COLOR);
        itemList.setSelectionForeground(UITheme.BUTTON_TEXT_COLOR);

        JScrollPane listScroll = new JScrollPane(itemList);
        listScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "All Items (Select an item to update whereabout or delete)",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        listScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        listScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 195));

        // Selected item details
        detailArea = new JTextArea();
        detailArea.setEditable(false);
        detailArea.setLineWrap(true);
        detailArea.setWrapStyleWord(true);
        detailArea.setFont(UITheme.inputFont());
        detailArea.setForeground(UITheme.TEXT_COLOR);
        detailArea.setBackground(UITheme.INPUT_BG_COLOR);
        detailArea.setCaretColor(UITheme.TEXT_COLOR);
        detailArea.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JScrollPane detailScroll = new JScrollPane(detailArea);
        detailScroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1),
                "Selected Item Details",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font(UITheme.FONT_FAMILY, Font.BOLD, 12),
                UITheme.TEXT_COLOR
        ));
        detailScroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        detailScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 145));

        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(UITheme.TEXT_COLOR);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Action buttons: Toggle Whereabout, Delete Item, Back
        JPanel actionRow = new JPanel(new GridLayout(1, 3, 10, 0));
        actionRow.setOpaque(false);
        actionRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JButton toggleWhereaboutButton = UITheme.createRoundedActionButton("Set Whereabout: Center");
        JButton deleteButton = UITheme.createRoundedActionButton("Delete Item");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        actionRow.add(toggleWhereaboutButton);
        actionRow.add(deleteButton);
        actionRow.add(backButton);

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(searchRow);
        card.add(Box.createVerticalStrut(10));
        card.add(listScroll);
        card.add(Box.createVerticalStrut(10));
        card.add(detailScroll);
        card.add(Box.createVerticalStrut(6));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(actionRow);

        background.add(card);
        add(background);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshList();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshList();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshList();
            }
        });

        clearSearchButton.addActionListener(e -> {
            searchField.setText("");
            refreshList();
        });

        itemList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateSelectedDetails(toggleWhereaboutButton);
            }
        });

        toggleWhereaboutButton.addActionListener(e -> toggleWhereabout(toggleWhereaboutButton));
        deleteButton.addActionListener(e -> deleteSelectedItem(toggleWhereaboutButton));
        backButton.addActionListener(e -> dispose());

        refreshList();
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

    private void refreshList() {
        String query = searchField.getText().trim().toLowerCase();
        displayedItems.clear();
        listModel.clear();

        ReportManager manager = UMFindApp.reportManager;
        if (manager != null) {
            for (int i = 0; i < manager.getReportCount(); i++) {
                ItemReport item = manager.getReportAt(i);
                if (item == null) {
                    continue;
                }
                String whereabout = ItemWhereaboutStore.getWhereabout(item);
                String combined = (item.getItemID() + " "
                        + safe(item.getItemName()) + " "
                        + safe(item.getCategory()) + " "
                        + safe(item.getLocation()) + " "
                        + safe(item.getReportType()) + " "
                        + safe(item.getStatus()) + " "
                        + whereabout).toLowerCase();

                if (query.isEmpty() || combined.contains(query)) {
                    displayedItems.add(item);
                    listModel.addElement("#" + item.getItemID() + " | " + item.getItemName()
                            + " [" + item.getReportType() + "] | Status: " + item.getStatus()
                            + " | Whereabout: " + whereabout.toUpperCase());
                }
            }
        }

        if (displayedItems.isEmpty()) {
            detailArea.setText("No matching items found.");
            showInfo("0 items found");
        } else {
            itemList.setSelectedIndex(0);
            showInfo("Showing " + displayedItems.size() + (displayedItems.size() == 1 ? " item" : " items"));
        }
    }

    private void updateSelectedDetails(JButton toggleBtn) {
        int idx = itemList.getSelectedIndex();
        if (idx < 0 || idx >= displayedItems.size()) {
            detailArea.setText("");
            return;
        }

        ItemReport item = displayedItems.get(idx);
        String whereabout = ItemWhereaboutStore.getWhereabout(item);
        toggleBtn.setText("founder".equalsIgnoreCase(whereabout)
                ? "Set Whereabout: Center"
                : "Set Whereabout: Founder");

        StringBuilder sb = new StringBuilder();
        sb.append("Item ID: ").append(item.getItemID())
          .append("   |   Type: ").append(item.getReportType())
          .append("   |   Status: ").append(item.getStatus()).append("\n");
        sb.append("Name: ").append(item.getItemName())
          .append("   |   Category: ").append(item.getCategory()).append("\n");
        sb.append("Location: ").append(item.getLocation())
          .append("   |   Whereabout: ").append(whereabout.toUpperCase()).append("\n");
        sb.append("Description: ").append(item.getDescription()).append("\n");

        ItemWhereaboutStore.WalkInContact walkIn = ItemWhereaboutStore.getWalkInContact(item.getItemID());
        if (walkIn != null) {
            sb.append("Student: ").append(walkIn.studentName)
              .append(" (").append(walkIn.matricsId).append(") | Phone: ").append(walkIn.phoneNumber);
        } else {
            sb.append("Reported By: ").append(item.getReportedBy());
        }

        detailArea.setText(sb.toString());
    }

    private void toggleWhereabout(JButton toggleBtn) {
        int idx = itemList.getSelectedIndex();
        if (idx < 0 || idx >= displayedItems.size()) {
            showError("Please select an item first!");
            return;
        }

        ItemReport item = displayedItems.get(idx);
        String current = ItemWhereaboutStore.getWhereabout(item);
        String next = "founder".equalsIgnoreCase(current) ? "center" : "founder";       
        ItemWhereaboutStore.setWhereabout(item.getItemID(), next);
        refreshList();
        if (idx < displayedItems.size()) {
            itemList.setSelectedIndex(idx);
        }
        updateSelectedDetails(toggleBtn);
        showSuccess("Item #" + item.getItemID() + " whereabout updated to: " + next.toUpperCase());
    }

    private void deleteSelectedItem(JButton toggleBtn) {
        int idx = itemList.getSelectedIndex();
        if (idx < 0 || idx >= displayedItems.size()) {
            showError("Please select an item to delete!");
            return;
        }

        ItemReport item = displayedItems.get(idx);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete item #" + item.getItemID() + " (" + item.getItemName() + ")?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        removeReportFromManager(item.getItemID());
        ItemWhereaboutStore.removeItem(item.getItemID());
        UMFindApp.fileManager.saveReports(UMFindApp.reportManager);

        refreshList();
        updateSelectedDetails(toggleBtn);
        showSuccess("Deleted item #" + item.getItemID() + " successfully!");
    }

    private void removeReportFromManager(int itemID) {
        ReportManager manager = UMFindApp.reportManager;
        if (manager == null) {
            return;
        }
        List<ItemReport> kept = new ArrayList<>();
        for (int i = 0; i < manager.getReportCount(); i++) {
            ItemReport r = manager.getReportAt(i);
            if (r != null && r.getItemID() != itemID) {
                kept.add(r);
            }
        }
        // Rebuild ReportManager list
        UMFindApp.reportManager = new ReportManager();
        for (ItemReport r : kept) {
            try {
                UMFindApp.reportManager.addReport(r);
            } catch (InvalidItemException ignored) {
            }
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}