package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.Order;
import com.iamsrahimi.pamirkababkitchen.model.Orderable;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.math.RoundingMode;

/** Shopping-cart summary with remove, checkout, and cancel actions. */
public class OrderSummaryPanel extends JPanel {
    private final Order order;
    private final Runnable onOrderChanged;
    private final Runnable onCheckout;
    private final Runnable onCancel;
    private final JPanel itemsPanel = new JPanel();
    private final JLabel totalLabel = new JLabel("$0.00");

    public OrderSummaryPanel(Order order, Runnable onOrderChanged, Runnable onCheckout, Runnable onCancel) {
        super(new BorderLayout(0, 10));
        this.order = order;
        this.onOrderChanged = onOrderChanged;
        this.onCheckout = onCheckout;
        this.onCancel = onCancel;
        setBackground(Theme.SURFACE);
        setBorder(Theme.cardBorder());
        setPreferredSize(new Dimension(365, 0));

        JLabel title = new JLabel("Current order", new AppIcon(AppIcon.Type.CART, java.awt.Color.WHITE, 21),
                SwingConstants.LEFT);
        title.setIconTextGap(9);
        title.setFont(Theme.SECTION);
        title.setForeground(java.awt.Color.WHITE);
        JPanel heading = new JPanel(new BorderLayout());
        heading.setBackground(Theme.NAVY);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        heading.add(title, BorderLayout.CENTER);
        add(heading, BorderLayout.NORTH);

        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setBackground(Theme.SURFACE);
        JScrollPane scroll = new JScrollPane(itemsPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout(0, 12));
        footer.setOpaque(false);
        JPanel totalRow = new JPanel(new BorderLayout());
        totalRow.setOpaque(false);
        JLabel totalTitle = new JLabel("Total");
        totalTitle.setFont(Theme.TITLE);
        totalTitle.setForeground(Theme.TEXT);
        totalLabel.setFont(Theme.TITLE);
        totalLabel.setForeground(Theme.NAVY);
        totalLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        totalRow.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER));
        totalRow.add(totalTitle, BorderLayout.WEST);
        totalRow.add(totalLabel, BorderLayout.EAST);

        JButton checkoutButton = new JButton("Checkout");
        checkoutButton.setIcon(new AppIcon(AppIcon.Type.CHECKOUT, java.awt.Color.WHITE, 20));
        checkoutButton.setIconTextGap(10);
        Theme.stylePrimaryButton(checkoutButton);
        checkoutButton.setFont(checkoutButton.getFont().deriveFont(Font.BOLD, 17f));
        checkoutButton.addActionListener(event -> onCheckout.run());
        JButton cancelButton = new JButton("Cancel order");
        cancelButton.setIcon(new AppIcon(AppIcon.Type.CANCEL, Theme.DANGER, 19));
        cancelButton.setIconTextGap(8);
        Theme.styleButton(cancelButton);
        cancelButton.setForeground(Theme.DANGER);
        cancelButton.addActionListener(event -> onCancel.run());

        JPanel actions = new JPanel(new BorderLayout(0, 8));
        actions.setOpaque(false);
        actions.add(checkoutButton, BorderLayout.NORTH);
        actions.add(cancelButton, BorderLayout.SOUTH);
        footer.add(totalRow, BorderLayout.NORTH);
        footer.add(actions, BorderLayout.SOUTH);
        add(footer, BorderLayout.SOUTH);
        refresh();
    }

    public void refresh() {
        itemsPanel.removeAll();
        if (order.isEmpty()) {
            JLabel empty = new JLabel("Your order is empty. Add a plate, drink, or side.");
            empty.setFont(Theme.BODY);
            empty.setForeground(Theme.MUTED);
            empty.setVerticalAlignment(SwingConstants.TOP);
            empty.setBorder(BorderFactory.createEmptyBorder(14, 4, 14, 4));
            itemsPanel.add(empty);
        } else {
            int count = order.getItems().size();
            for (int index = 0; index < count; index++) {
                Orderable item = order.getItems().get(index);
                itemsPanel.add(createItemRow(index, item));
                itemsPanel.add(Box.createVerticalStrut(8));
            }
        }
        totalLabel.setText(money(order.getTotal()));
        itemsPanel.revalidate();
        itemsPanel.repaint();
        revalidate();
        repaint();
    }

    private JPanel createItemRow(int index, Orderable item) {
        JPanel row = new JPanel(new BorderLayout(6, 5));
        row.setBackground(Theme.SURFACE);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 2, 10, 2)));

        JTextArea description = new JTextArea(item.getDescription());
        description.setFont(Theme.BODY_BOLD);
        description.setForeground(Theme.TEXT);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setEditable(false);
        description.setOpaque(false);

        JLabel price = new JLabel(money(item.getPrice()));
        price.setFont(Theme.BODY_BOLD);
        price.setHorizontalAlignment(SwingConstants.RIGHT);
        JButton remove = new JButton("Remove");
        Theme.styleButton(remove);
        remove.setFont(remove.getFont().deriveFont(12f));
        remove.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        remove.addActionListener(event -> {
            order.removeItem(index);
            onOrderChanged.run();
        });

        JPanel top = new JPanel(new BorderLayout(8, 0));
        top.setOpaque(false);
        top.add(description, BorderLayout.CENTER);
        top.add(price, BorderLayout.EAST);
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottom.setOpaque(false);
        bottom.add(remove);
        row.add(top, BorderLayout.CENTER);
        row.add(bottom, BorderLayout.SOUTH);
        return row;
    }

    private String money(java.math.BigDecimal amount) {
        return "$" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
