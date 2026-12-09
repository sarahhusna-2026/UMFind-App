/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class DashboardFrame extends JPanel {

    private final JLabel welcomeLabel;
    private final JLabel roleLabel;
    private final JPanel deedsRow;
    private final JLabel goodDeedsLabel;
    private final JPanel gridPanel;

    private final JButton lostButton;
    private final JButton foundButton;
    private final JButton searchButton;
    private final JButton matchingButton;
    private final JButton claimButton;
    private final JButton myClaimsButton;
    private final JButton myReportButton;
    private final JButton adminButton;
    private final JButton logoutButton;

    private final Consumer<User> onLogoutSuccess;
    private String studentName = "";
    private String matricNumber= "";
    private String role = "";

    public DashboardFrame(Consumer<User> onLogoutSuccess) {
        this.onLogoutSuccess = onLogoutSuccess;

        setLayout(new GridBagLayout());
        setOpaque(false);

        JPanel card = UITheme.createCardPanel();
        card.setPreferredSize(new Dimension(470, 450));
        card.setMaximumSize(new Dimension(470, 450));

        JLabel titleLabel = new JLabel("UMFind", JLabel.CENTER);
        titleLabel.setFont(UITheme.titleFont());
        titleLabel.setForeground(UITheme.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Header row: Welcome on the left, Role + Good Deeds Point on the right
        JPanel headerRow = new JPanel(new BorderLayout(10, 0));
        headerRow.setOpaque(false);
        headerRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        welcomeLabel.setForeground(UITheme.TEXT_COLOR);
        welcomeLabel.setVerticalAlignment(SwingConstants.TOP);

        JPanel rightMetaPanel = new JPanel();
        rightMetaPanel.setLayout(new BoxLayout(rightMetaPanel, BoxLayout.Y_AXIS));
        rightMetaPanel.setOpaque(false);

        roleLabel = new JLabel("Role: ");
        roleLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 13));
        roleLabel.setForeground(UITheme.TEXT_COLOR);
        roleLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        deedsRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        deedsRow.setOpaque(false);
        deedsRow.setAlignmentX(Component.RIGHT_ALIGNMENT);

        goodDeedsLabel = new JLabel("good deeds point: 0");
        goodDeedsLabel.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 12));
        goodDeedsLabel.setForeground(UITheme.TEXT_COLOR);

        JButton infoButton = new JButton("i");
        infoButton.setFont(new Font(UITheme.FONT_FAMILY, Font.BOLD, 11));
        infoButton.setForeground(UITheme.BUTTON_TEXT_COLOR);
        infoButton.setBackground(UITheme.BUTTON_BG_COLOR);
        infoButton.setFocusPainted(false);
        infoButton.setMargin(new Insets(1, 6, 1, 6));
        infoButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        infoButton.setToolTipText("How Good Deeds Points work");

        infoButton.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "How Good Deeds Point Works:\n"
                        + "• Earn 100 Good Deeds Points for each found item you report.\n"
                        + "• Points are awarded ONLY when the item is marked as RETURNED\n"
                        + "  AND an admin APPROVES that the item has been returned.\n"
                        + "• Each returned found item earns 100 points only once.",
                "Good Deeds Merit System",
                JOptionPane.INFORMATION_MESSAGE
        ));

        deedsRow.add(goodDeedsLabel);
        deedsRow.add(infoButton);

        rightMetaPanel.add(roleLabel);
        rightMetaPanel.add(Box.createVerticalStrut(3));
        rightMetaPanel.add(deedsRow);

        headerRow.add(welcomeLabel, BorderLayout.WEST);
        headerRow.add(rightMetaPanel, BorderLayout.EAST);

        gridPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        gridPanel.setOpaque(false);

        lostButton = UITheme.createRoundedActionButton("Report Lost Item");
        foundButton = UITheme.createRoundedActionButton("Report Found Item");
        searchButton = UITheme.createRoundedActionButton("Search Items");
        matchingButton = UITheme.createRoundedActionButton("AI Matching");
        claimButton = UITheme.createRoundedActionButton("Claim Item");
        myClaimsButton = UITheme.createRoundedActionButton("My Claims");
        myReportButton = UITheme.createRoundedActionButton("My Reports");
        adminButton = UITheme.createRoundedActionButton("Admin Panel");
        logoutButton = UITheme.createRoundedActionButton("Logout");

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(headerRow);
        card.add(Box.createVerticalStrut(14));
        card.add(gridPanel);

        add(card);

        lostButton.addActionListener(e -> new LostItemFrame(matricNumber).setVisible(true));
        foundButton.addActionListener(e -> new FoundItemFrame(matricNumber).setVisible(true));
        searchButton.addActionListener(e -> new SearchFrame().setVisible(true));
        matchingButton.addActionListener(e -> new MatchingFrame().setVisible(true));
        claimButton.addActionListener(e -> new ClaimFrame(matricNumber).setVisible(true));
        myClaimsButton.addActionListener(e -> new MyClaimsFrame(matricNumber).setVisible(true));
        myReportButton.addActionListener(e -> new MyReportFrame(matricNumber).setVisible(true));
        adminButton.addActionListener(e -> new AdminFrame().setVisible(true));

        logoutButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION && onLogoutSuccess != null) {
                onLogoutSuccess.accept(null);
            }
        });
    }

    public void setUser(User user) {
        if (user == null) {
            return;
        }
        this.studentName = user.getName();
        this.role = user.getRole();

        String matric = user.getMatricNumber();
        this.matricNumber = (matric != null && !matric.trim().isEmpty())
                ? matric.trim().toUpperCase()
                : (studentName == null ? "" : studentName.trim().toUpperCase());

        welcomeLabel.setText("Welcome, " + studentName + "!");
        roleLabel.setText("Role: " + role);

        boolean isAdmin = "ADMIN".equalsIgnoreCase(role);
        deedsRow.setVisible(!isAdmin);
        if (!isAdmin) {
            refreshGoodDeedsPoints();
        }

        gridPanel.removeAll();
        if (isAdmin) {
            gridPanel.add(adminButton);
            gridPanel.add(searchButton);
            gridPanel.add(logoutButton);
        
            JButton adminReportButton = UITheme.createRoundedActionButton("Report Lost & Found");
            JButton itemSearchButton = UITheme.createRoundedActionButton("All Items List");

            adminReportButton.addActionListener(e -> new AdminReportItemFrame().setVisible(true));
            itemSearchButton.addActionListener(e -> new ItemSearchFrame().setVisible(true));
            
            gridPanel.add(adminButton);
            gridPanel.add(adminReportButton);
            gridPanel.add(itemSearchButton);
            gridPanel.add(searchButton);
            gridPanel.add(logoutButton);
            
            //search username
            JButton manageUsersButton = UITheme.createRoundedActionButton("Manage Users");
            manageUsersButton.addActionListener(e -> new UserSearchFrame().setVisible(true));
            
            gridPanel.add(manageUsersButton);
            
            
        } else {
            gridPanel.add(lostButton);
            gridPanel.add(foundButton);
            gridPanel.add(searchButton);
            gridPanel.add(matchingButton);
            gridPanel.add(claimButton);
            gridPanel.add(myClaimsButton);
            gridPanel.add(myReportButton);
            gridPanel.add(logoutButton);
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    public void refreshGoodDeedsPoints() {
        if (goodDeedsLabel != null && !"ADMIN".equalsIgnoreCase(role)) {
            goodDeedsLabel.setText("good deeds point: " + GoodDeedsStore.getPoints(matricNumber));
        }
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
}