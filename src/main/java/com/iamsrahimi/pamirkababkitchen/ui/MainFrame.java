package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.Order;
import com.iamsrahimi.pamirkababkitchen.model.Orderable;
import com.iamsrahimi.pamirkababkitchen.receipt.ReceiptWriter;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.file.Path;

/** Main application window and navigation between order, menu, and receipt history. */
public class MainFrame extends JFrame {
    private static final String ORDER_PAGE = "order";
    private static final String HISTORY_PAGE = "history";
    private static final String MENU_PAGE = "menu";

    private final Order order = new Order();
    private final ReceiptWriter receiptWriter = new ReceiptWriter();
    private final CardLayout pageLayout = new CardLayout();
    private final JPanel pagePanel = new JPanel(pageLayout);
    private final OrderBuilderPanel orderBuilderPanel;
    private final ReceiptHistoryPanel receiptHistoryPanel;
    private final OrderSummaryPanel orderSummaryPanel;
    private JButton activeNavigationButton;
    private JLabel statusLabel;

    public MainFrame() {
        super("Pamir Kabab Kitchen — Point of Sale");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 760));
        setSize(1440, 900);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BACKGROUND);

        orderSummaryPanel = new OrderSummaryPanel(order, this::refreshOrder, this::checkout, this::cancelOrder);
        orderBuilderPanel = new OrderBuilderPanel(order, this::refreshOrder);
        receiptHistoryPanel = new ReceiptHistoryPanel(receiptWriter);

        JPanel orderPage = new JPanel(new BorderLayout(16, 0));
        orderPage.setBackground(Theme.BACKGROUND);
        orderPage.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        orderPage.add(orderBuilderPanel, BorderLayout.CENTER);
        orderPage.add(orderSummaryPanel, BorderLayout.EAST);

        pagePanel.setBackground(Theme.BACKGROUND);
        pagePanel.add(orderPage, ORDER_PAGE);
        pagePanel.add(receiptHistoryPanel, HISTORY_PAGE);
        pagePanel.add(new MenuCatalogPanel(), MENU_PAGE);

        add(createSidebar(), BorderLayout.WEST);
        add(pagePanel, BorderLayout.CENTER);
        add(createStatusBar(), BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent event) { exitApplication(); }
        });
        pageLayout.show(pagePanel, ORDER_PAGE);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout(0, 22));
        sidebar.setBackground(Theme.NAVY);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(22, 14, 18, 14));

        JLabel brand = new JLabel("<html><div style='text-align:center'><b>Pamir Kabab<br>Kitchen</b></div></html>",
                new AppIcon(AppIcon.Type.BRAND, java.awt.Color.WHITE, 30), SwingConstants.CENTER);
        brand.setForeground(java.awt.Color.WHITE);
        brand.setFont(Theme.SECTION);
        brand.setPreferredSize(new Dimension(190, 90));
        brand.setVerticalTextPosition(SwingConstants.BOTTOM);
        brand.setHorizontalTextPosition(SwingConstants.CENTER);
        brand.setIconTextGap(8);
        sidebar.add(brand, BorderLayout.NORTH);

        JPanel navigation = new JPanel();
        navigation.setLayout(new BoxLayout(navigation, BoxLayout.Y_AXIS));
        navigation.setOpaque(false);
        JButton newOrderButton = navButton("New Order", AppIcon.Type.CART,
                () -> pageLayout.show(pagePanel, ORDER_PAGE), true);
        JButton ordersButton = navButton("Orders", AppIcon.Type.RECEIPT, () -> {
            receiptHistoryPanel.refresh();
            pageLayout.show(pagePanel, HISTORY_PAGE);
        }, false);
        JButton menuButton = navButton("Menu", AppIcon.Type.MENU,
                () -> pageLayout.show(pagePanel, MENU_PAGE), false);
        navigation.add(newOrderButton);
        navigation.add(Box.createVerticalStrut(10));
        navigation.add(ordersButton);
        navigation.add(Box.createVerticalStrut(10));
        navigation.add(menuButton);
        sidebar.add(navigation, BorderLayout.CENTER);

        JButton exit = navButton("Exit", AppIcon.Type.EXIT, this::exitApplication, false);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(exit, BorderLayout.SOUTH);
        sidebar.add(bottom, BorderLayout.SOUTH);
        return sidebar;
    }

    private JButton navButton(String title, AppIcon.Type iconType, Runnable action, boolean selected) {
        JButton button = new JButton(title);
        button.setIcon(new AppIcon(iconType, java.awt.Color.WHITE, 19));
        button.setIconTextGap(14);
        Theme.styleButton(button);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBackground(selected ? Theme.GREEN : Theme.NAVY);
        button.setForeground(java.awt.Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(13, 14, 13, 14));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setPreferredSize(new Dimension(190, 50));
        button.setMinimumSize(new Dimension(190, 50));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        if (selected) activeNavigationButton = button;
        button.addActionListener(event -> {
            setActiveNavigation(button);
            action.run();
        });
        return button;
    }

    private void setActiveNavigation(JButton selectedButton) {
        if (activeNavigationButton != null && activeNavigationButton != selectedButton) {
            activeNavigationButton.setBackground(Theme.NAVY);
        }
        selectedButton.setBackground(Theme.GREEN);
        activeNavigationButton = selectedButton;
    }

    private void refreshOrder() {
        orderSummaryPanel.refresh();
        int itemCount = order.getItems().size();
        statusLabel.setText("  " + itemCount + (itemCount == 1 ? " item" : " items")
                + " in the current order  •  Ready to customize");
    }

    private JPanel createStatusBar() {
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(Theme.NAVY);
        statusBar.setBorder(BorderFactory.createEmptyBorder(9, 10, 9, 10));
        statusLabel = new JLabel("  Ready to customize");
        statusLabel.setIcon(new AppIcon(AppIcon.Type.STATUS, java.awt.Color.WHITE, 18));
        statusLabel.setIconTextGap(7);
        statusLabel.setForeground(java.awt.Color.WHITE);
        statusLabel.setFont(Theme.BODY_BOLD);
        statusBar.add(statusLabel, BorderLayout.CENTER);
        return statusBar;
    }

    private void checkout() {
        if (order.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Add a plate, drink, or side before checkout.",
                    "Your order is empty", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder details = new StringBuilder("Please review your order:\n\n");
        int number = 1;
        for (Orderable item : order.getItems()) {
            details.append(number++).append(". ").append(item.getDescription())
                    .append(" — ").append(money(item.getPrice())).append('\n');
        }
        details.append("\nTOTAL: ").append(money(order.getTotal()));
        JTextArea review = new JTextArea(details.toString(), 12, 44);
        review.setFont(Theme.BODY);
        review.setEditable(false);
        review.setLineWrap(true);
        review.setWrapStyleWord(true);
        review.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Object[] options = {"Confirm & Save Receipt", "Cancel Order", "Keep Editing"};
        int choice = JOptionPane.showOptionDialog(this, new JScrollPane(review), "Review your order",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (choice == 0) saveOrder();
        else if (choice == 1) cancelOrder();
    }

    private void saveOrder() {
        try {
            Path receipt = receiptWriter.saveReceipt(order);
            JOptionPane.showMessageDialog(this,
                    "Order complete!\n\nReceipt saved to:\n" + receipt.toAbsolutePath(),
                    "Order confirmed", JOptionPane.INFORMATION_MESSAGE);
            order.clear();
            refreshOrder();
            pageLayout.show(pagePanel, ORDER_PAGE);
        } catch (IOException exception) {
            JOptionPane.showMessageDialog(this,
                    "The order could not be saved.\n" + exception.getMessage(),
                    "Receipt error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cancelOrder() {
        if (order.isEmpty()) return;
        int choice = JOptionPane.showConfirmDialog(this,
                "Cancel this order and remove all items?", "Cancel order",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            order.clear();
            refreshOrder();
            pageLayout.show(pagePanel, ORDER_PAGE);
        }
    }

    private void exitApplication() {
        if (!order.isEmpty()) {
            int choice = JOptionPane.showConfirmDialog(this,
                    "You have an unfinished order. Exit and discard it?", "Exit POS",
                    JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) return;
        }
        dispose();
    }

    private String money(java.math.BigDecimal amount) {
        return "$" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}
