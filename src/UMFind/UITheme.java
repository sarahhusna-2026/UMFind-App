/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;

public class UITheme {
    
    public static void applyFrameSettings(JFrame frame) {
        // Pick one consistent width & height for all frames
    frame.setSize(900, 680); 
    frame.setResizable(false);
    frame.setLocationRelativeTo(null);
    }
    public static void switchFrame(JFrame currentFrame, JFrame nextFrame) {
    int state = currentFrame.getExtendedState();
    if ((state & JFrame.MAXIMIZED_BOTH) != JFrame.MAXIMIZED_BOTH) {
        nextFrame.setBounds(currentFrame.getBounds());
    }
    nextFrame.setVisible(true);
    nextFrame.setExtendedState(state);
    currentFrame.dispose();
    }
    public static final Color GRADIENT_TOP = Color.decode("#CCDA46");
    public static final Color GRADIENT_BOTTOM = Color.decode("#FFFFFF");
    public static final Color CARD_BG_COLOR = Color.WHITE;
    public static final Color INPUT_BG_COLOR = Color.decode("#F8F7FD");
    public static final Color BUTTON_BG_COLOR = Color.decode("#2F1173");
    public static final Color BUTTON_TEXT_COLOR = Color.decode("#F8F7FD");
    public static final Color TEXT_COLOR = Color.decode("#2F1173");
    public static final Color PLACEHOLDER_COLOR = new Color(47, 17, 115, 130);

    public static final String FONT_FAMILY = "Arial";
    public static final int CARD_RADIUS = 24;
    public static final int INPUT_RADIUS = 14;
    public static final int BUTTON_RADIUS = 22;

    public static Font titleFont() {
        return new Font(FONT_FAMILY, Font.BOLD, 24);
    }

    public static Font subtitleFont() {
        return new Font(FONT_FAMILY, Font.PLAIN, 13);
    }

    public static Font inputFont() {
        return new Font(FONT_FAMILY, Font.PLAIN, 13);
    }

    public static Font buttonFont() {
        return new Font(FONT_FAMILY, Font.BOLD, 14);
    }

    public static JPanel createGradientBackgroundPanel(LayoutManager layout) {
        return new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gp = new GradientPaint(0, 0, GRADIENT_TOP, 0, getHeight(), GRADIENT_BOTTOM);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
    }

    public static JPanel createCardPanel() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD_BG_COLOR);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, CARD_RADIUS, CARD_RADIUS));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        return card;
    }

    public static JTextField createSoftTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(INPUT_BG_COLOR);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, INPUT_RADIUS, INPUT_RADIUS));
                g2.dispose();

                super.paintComponent(g);

                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D gPlace = (Graphics2D) g.create();
                    gPlace.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    gPlace.setColor(PLACEHOLDER_COLOR);
                    gPlace.setFont(inputFont());
                    Insets ins = getInsets();
                    FontMetrics fm = gPlace.getFontMetrics();
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    gPlace.drawString(placeholder, ins.left, y);
                    gPlace.dispose();
                }
            }
        };
        configureSoftField(field);
        return field;
    }

    public static JPasswordField createSoftPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(INPUT_BG_COLOR);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, INPUT_RADIUS, INPUT_RADIUS));
                g2.dispose();

                super.paintComponent(g);

                if (getPassword().length == 0 && !isFocusOwner()) {
                    Graphics2D gPlace = (Graphics2D) g.create();
                    gPlace.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    gPlace.setColor(PLACEHOLDER_COLOR);
                    gPlace.setFont(inputFont());
                    Insets ins = getInsets();
                    FontMetrics fm = gPlace.getFontMetrics();
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    gPlace.drawString(placeholder, ins.left, y);
                    gPlace.dispose();
                }
            }
        };
        configureSoftField(field);
        return field;
    }

    private static void configureSoftField(JTextField field) {
        field.setOpaque(false);
        field.setForeground(TEXT_COLOR);
        field.setCaretColor(TEXT_COLOR);
        field.setFont(inputFont());
        field.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.repaint();
            }
        });
    }

    public static JButton createRoundedActionButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color fill = getModel().isPressed()
                        ? BUTTON_BG_COLOR.darker()
                        : (getModel().isRollover() ? BUTTON_BG_COLOR.brighter() : BUTTON_BG_COLOR);

                g2.setColor(fill);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, BUTTON_RADIUS, BUTTON_RADIUS));
                g2.dispose();

                super.paintComponent(g);
            }
        };
        button.setFont(buttonFont());
        button.setForeground(BUTTON_TEXT_COLOR);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        button.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        return button;
    }
}