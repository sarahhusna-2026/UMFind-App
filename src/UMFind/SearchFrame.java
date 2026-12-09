/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class SearchFrame extends JFrame {

    private final JTextField searchField;
    private final JPanel resultsListPanel;
    private final JLabel statusLabel;

    public SearchFrame() {
        setTitle("Search Items - UMFind");
        setSize(900, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel background = UITheme.createGradientBackgroundPanel(new GridBagLayout());

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(620, 560));
        card.setMaximumSize(new Dimension(620, 560));

        JLabel title = new JLabel("Search Items", JLabel.CENTER);
        title.setFont(UITheme.titleFont());
        title.setForeground(UITheme.TEXT_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Search bar row
        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        searchField = UITheme.createSoftTextField("Enter keyword (name, category, location, type, whereabout)");

        JButton searchButton = UITheme.createRoundedActionButton("Search");
        searchButton.setPreferredSize(new Dimension(105, 42));
        searchButton.setMaximumSize(new Dimension(105, 42));

        searchRow.add(searchField, BorderLayout.CENTER);
        searchRow.add(searchButton, BorderLayout.EAST);

        // Scrollable list of result cards
        resultsListPanel = new JPanel();
        resultsListPanel.setLayout(new BoxLayout(resultsListPanel, BoxLayout.Y_AXIS));
        resultsListPanel.setBackground(UITheme.INPUT_BG_COLOR);
        resultsListPanel.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JScrollPane scrollPane = new JScrollPane(resultsListPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(UITheme.TEXT_COLOR, 1));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.getViewport().setBackground(UITheme.INPUT_BG_COLOR);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // Inline status message
        statusLabel = new JLabel(" ", JLabel.CENTER);
        statusLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        statusLabel.setForeground(new Color(180, 30, 30));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Bottom action buttons (Clear + Back)
        JPanel bottomRow = new JPanel(new GridLayout(1, 2, 10, 0));
        bottomRow.setOpaque(false);
        bottomRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        JButton clearButton = UITheme.createRoundedActionButton("Clear");
        JButton backButton = UITheme.createRoundedActionButton("Back");

        bottomRow.add(clearButton);
        bottomRow.add(backButton);

        card.add(title);
        card.add(Box.createVerticalStrut(14));
        card.add(searchRow);
        card.add(Box.createVerticalStrut(12));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(bottomRow);

        background.add(card);
        add(background);

        // Button actions
        searchButton.addActionListener(e -> searchItems());
        searchField.addActionListener(e -> searchItems());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            resultsListPanel.removeAll();
            resultsListPanel.revalidate();
            resultsListPanel.repaint();
            statusLabel.setText(" ");
            searchField.requestFocusInWindow();
        });

        backButton.addActionListener(e -> dispose());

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

    private void showMessageCard(String text) {
        resultsListPanel.removeAll();

        JLabel msgLabel = new JLabel(text, JLabel.CENTER);
        msgLabel.setFont(UITheme.inputFont());
        msgLabel.setForeground(UITheme.TEXT_COLOR);
        msgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        resultsListPanel.add(Box.createVerticalGlue());
        resultsListPanel.add(msgLabel);
        resultsListPanel.add(Box.createVerticalGlue());
        resultsListPanel.revalidate();
        resultsListPanel.repaint();
    }

    private JPanel createResultCard(ItemReport item) {
        JPanel itemCard = new JPanel(new BorderLayout(16, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 18, 18));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        itemCard.setOpaque(false);
        itemCard.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        itemCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));
        itemCard.setPreferredSize(new Dimension(520, 190));

        String whereabout = ItemWhereaboutStore.getWhereabout(item);

        String detailsHtml = "<html><body style='font-family:Arial;color:#2F1173;font-size:12px;'>"
                + "<b>Item ID:</b> " + escapeHtml(String.valueOf(item.getItemID())) + "<br>"
                + "<b>Name:</b> " + escapeHtml(item.getItemName()) + "<br>"
                + "<b>Category:</b> " + escapeHtml(item.getCategory()) + "<br>"
                + "<b>Description:</b> " + escapeHtml(item.getDescription()) + "<br>"
                + "<b>Location:</b> " + escapeHtml(item.getLocation()) + "<br>"
                + "<b>Type:</b> " + escapeHtml(item.getReportType()) + "<br>"
                + "<b>Status:</b> " + escapeHtml(item.getStatus()) + "<br>"
                + "<b>Whereabout:</b> " + escapeHtml(whereabout.toUpperCase())
                + "</body></html>";

        JLabel textLabel = new JLabel(detailsHtml);
        textLabel.setVerticalAlignment(SwingConstants.TOP);

        JLabel photoLabel = createScaledPhotoLabel(item.getPhotoPath(), 130, 130);

        itemCard.add(textLabel, BorderLayout.CENTER);
        itemCard.add(photoLabel, BorderLayout.EAST);

        return itemCard;
    }

    private JLabel createScaledPhotoLabel(String photoPath, int maxW, int maxH) {
        JLabel photoLabel = new JLabel("No Photo", JLabel.CENTER);
        photoLabel.setPreferredSize(new Dimension(maxW, maxH));
        photoLabel.setMinimumSize(new Dimension(maxW, maxH));
        photoLabel.setMaximumSize(new Dimension(maxW, maxH));
        photoLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        photoLabel.setForeground(UITheme.TEXT_COLOR);
        photoLabel.setOpaque(true);
        photoLabel.setBackground(UITheme.INPUT_BG_COLOR);
        photoLabel.setBorder(BorderFactory.createLineBorder(UITheme.PLACEHOLDER_COLOR, 1));

        if (photoPath == null || photoPath.trim().isEmpty()) {
            return photoLabel;
        }

        File file = new File(photoPath.trim());
        if (!file.exists() || !file.isFile()) {
            photoLabel.setText("Image Missing");
            return photoLabel;
        }

        ImageIcon rawIcon = new ImageIcon(file.getAbsolutePath());
        if (rawIcon.getIconWidth() <= 0 || rawIcon.getIconHeight() <= 0) {
            photoLabel.setText("Preview N/A");
            return photoLabel;
        }

        double scale = Math.min((double) maxW / rawIcon.getIconWidth(), (double) maxH / rawIcon.getIconHeight());
        int scaledW = Math.max(1, (int) Math.round(rawIcon.getIconWidth() * scale));
        int scaledH = Math.max(1, (int) Math.round(rawIcon.getIconHeight() * scale));

        Image scaledImg = rawIcon.getImage().getScaledInstance(scaledW, scaledH, Image.SCALE_SMOOTH);
        photoLabel.setText(null);
        photoLabel.setIcon(new ImageIcon(scaledImg));
        return photoLabel;
    }

    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    private void searchItems() {
        String keyword = searchField.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            showError("Please enter a keyword!");
            return;
        }

        statusLabel.setText(" ");
        resultsListPanel.removeAll();

        List<ItemReport> activeMatches = new ArrayList<>();
        List<ItemReport> otherMatches = new ArrayList<>();

        for (int i = 0; i < UMFindApp.reportManager.getReportCount(); i++) {
            ItemReport item = UMFindApp.reportManager.getReportAt(i);

            String name = item.getItemName().toLowerCase();
            String category = item.getCategory().toLowerCase();
            String description = item.getDescription().toLowerCase();
            String location = item.getLocation().toLowerCase();
            String type = item.getReportType().toLowerCase();
            String whereabout = ItemWhereaboutStore.getWhereabout(item).toLowerCase();

            if (name.contains(keyword) || category.contains(keyword) || description.contains(keyword)
                    || location.contains(keyword) || type.contains(keyword) || whereabout.contains(keyword)) {
                if ("ACTIVE".equalsIgnoreCase(item.getStatus())) {
                    activeMatches.add(item);
                } else {
                    otherMatches.add(item);
                }
            }
        }

        int foundCount = activeMatches.size() + otherMatches.size();

        if (foundCount == 0) {
            showMessageCard("No items found for keyword: " + keyword);
            showInfo("0 matches found");
            return;
        }

        for (ItemReport item : activeMatches) {
            resultsListPanel.add(createResultCard(item));
            resultsListPanel.add(Box.createVerticalStrut(12));
        }
        for (ItemReport item : otherMatches) {
            resultsListPanel.add(createResultCard(item));
            resultsListPanel.add(Box.createVerticalStrut(12));
        }

        JLabel summaryLabel = new JLabel("Total items found: " + foundCount, JLabel.CENTER);
        summaryLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        summaryLabel.setForeground(UITheme.TEXT_COLOR);
        summaryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultsListPanel.add(summaryLabel);

        resultsListPanel.revalidate();
        resultsListPanel.repaint();
        showInfo("Found " + foundCount + (foundCount == 1 ? " item" : " items"));
    }
}