package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.Order;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.function.Consumer;

/** Holds the product-category tabs and the matching product customization form. */
public class OrderBuilderPanel extends JPanel {
    private static final String PLATES = "plates";
    private static final String DRINKS = "drinks";
    private static final String SIDES = "sides";

    private final CardLayout builderLayout = new CardLayout();
    private final JPanel builderCards = new JPanel(builderLayout);
    private final JButton plateTab = new JButton("Plates");
    private final JButton drinkTab = new JButton("Drinks");
    private final JButton sideTab = new JButton("Sides");

    public OrderBuilderPanel(Order order, Runnable onOrderChanged) {
        super(new BorderLayout(0, 14));
        setOpaque(false);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Build your order");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);
        JLabel subtitle = new JLabel("Choose a category, customize your food, and add it to the order.");
        subtitle.setFont(Theme.BODY);
        subtitle.setForeground(Theme.MUTED);
        JPanel headings = new JPanel(new BorderLayout(0, 5));
        headings.setOpaque(false);
        headings.add(title, BorderLayout.NORTH);
        headings.add(subtitle, BorderLayout.CENTER);
        header.add(headings, BorderLayout.CENTER);

        JPanel tabs = new JPanel(new GridLayout(1, 3, 8, 0));
        tabs.setOpaque(false);
        styleTab(plateTab, true);
        styleTab(drinkTab, false);
        styleTab(sideTab, false);
        plateTab.addActionListener(event -> showBuilder(PLATES));
        drinkTab.addActionListener(event -> showBuilder(DRINKS));
        sideTab.addActionListener(event -> showBuilder(SIDES));
        tabs.add(plateTab);
        tabs.add(drinkTab);
        tabs.add(sideTab);

        JPanel top = new JPanel(new BorderLayout(0, 14));
        top.setOpaque(false);
        top.add(header, BorderLayout.NORTH);
        top.add(tabs, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        Consumer<com.iamsrahimi.pamirkababkitchen.model.Orderable> addItem = item -> {
            order.addItem(item);
            onOrderChanged.run();
        };
        builderCards.setOpaque(false);
        builderCards.add(new PlateBuilderPanel(item -> addItem.accept(item)), PLATES);
        builderCards.add(new DrinkBuilderPanel(item -> addItem.accept(item)), DRINKS);
        builderCards.add(new SideBuilderPanel(item -> addItem.accept(item)), SIDES);
        add(builderCards, BorderLayout.CENTER);
    }

    private void showBuilder(String category) {
        builderLayout.show(builderCards, category);
        styleTab(plateTab, PLATES.equals(category));
        styleTab(drinkTab, DRINKS.equals(category));
        styleTab(sideTab, SIDES.equals(category));
    }

    private void styleTab(JButton button, boolean selected) {
        Theme.styleButton(button);
        AppIcon.Type iconType = button == plateTab ? AppIcon.Type.PLATE
                : button == drinkTab ? AppIcon.Type.DRINK : AppIcon.Type.SIDE;
        button.setIcon(new AppIcon(iconType, selected ? java.awt.Color.WHITE : Theme.NAVY, 20));
        button.setIconTextGap(10);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setFont(button.getFont().deriveFont(Font.BOLD, 15f));
        button.setBackground(selected ? Theme.NAVY : Theme.SURFACE);
        button.setForeground(selected ? java.awt.Color.WHITE : Theme.TEXT);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(selected ? Theme.NAVY : Theme.BORDER, 1, true),
                BorderFactory.createEmptyBorder(10, 26, 10, 26)));
    }
}
