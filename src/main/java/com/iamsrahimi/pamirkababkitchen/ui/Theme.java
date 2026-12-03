package com.iamsrahimi.pamirkababkitchen.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

/** Shared colors, fonts, and small styling helpers for the Swing screens. */
public final class Theme {
    public static final Color NAVY = new Color(56, 79, 117);
    public static final Color NAVY_DARK = new Color(41, 59, 89);
    public static final Color GREEN = new Color(87, 178, 101);
    public static final Color GREEN_DARK = new Color(64, 148, 80);
    public static final Color BACKGROUND = new Color(246, 247, 249);
    public static final Color SURFACE = Color.WHITE;
    public static final Color BORDER = new Color(220, 224, 230);
    public static final Color TEXT = new Color(42, 48, 59);
    public static final Color MUTED = new Color(111, 119, 130);
    public static final Color DANGER = new Color(181, 70, 70);
    public static final Font BODY = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font BODY_BOLD = new Font("SansSerif", Font.BOLD, 14);
    public static final Font TITLE = new Font("SansSerif", Font.BOLD, 25);
    public static final Font SECTION = new Font("SansSerif", Font.BOLD, 17);

    private Theme() { }

    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                BorderFactory.createEmptyBorder(14, 14, 14, 14));
    }

    public static void styleButton(JButton button) {
        button.setFont(BODY_BOLD);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        button.setBackground(SURFACE);
        button.setForeground(TEXT);
        button.setOpaque(true);
    }

    public static void stylePrimaryButton(JButton button) {
        styleButton(button);
        button.setBackground(GREEN);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GREEN_DARK, 1, true),
                BorderFactory.createEmptyBorder(12, 18, 12, 18)));
    }

    public static void styleChoiceButton(JToggleButton button) {
        button.setFont(BODY_BOLD);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.addItemListener(event -> updateChoiceButton(button));
        updateChoiceButton(button);
    }

    private static void updateChoiceButton(JToggleButton button) {
        boolean selected = button.isSelected();
        button.setBackground(selected ? GREEN : SURFACE);
        button.setForeground(selected ? Color.WHITE : TEXT);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(selected ? GREEN_DARK : BORDER, 1, true),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
    }

    public static JPanel cardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(SURFACE);
        panel.setBorder(cardBorder());
        return panel;
    }
}
