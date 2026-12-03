package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.receipt.ReceiptWriter;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/** Shows previously saved receipt files and their contents. */
public class ReceiptHistoryPanel extends JPanel {
    private final ReceiptWriter receiptWriter;
    private final DefaultListModel<Path> listModel = new DefaultListModel<>();
    private final JList<Path> receiptList = new JList<>(listModel);
    private final JTextArea receiptDetails = new JTextArea();

    public ReceiptHistoryPanel(ReceiptWriter receiptWriter) {
        super(new BorderLayout(14, 14));
        this.receiptWriter = receiptWriter;
        setBackground(Theme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));

        JLabel title = new JLabel("Saved orders");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);
        JButton refreshButton = new JButton("Refresh");
        Theme.styleButton(refreshButton);
        refreshButton.addActionListener(event -> refresh());
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        receiptList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        receiptList.setFont(Theme.BODY);
        receiptList.setFixedCellHeight(38);
        receiptList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(javax.swing.JList<?> list, Object value,
                                                          int index, boolean selected, boolean focus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, selected, focus);
                Path path = (Path) value;
                label.setText("  " + path.getFileName());
                label.setFont(Theme.BODY);
                label.setBackground(selected ? new java.awt.Color(230, 238, 248) : Theme.SURFACE);
                label.setForeground(Theme.TEXT);
                label.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER));
                return label;
            }
        });
        receiptList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) showSelectedReceipt();
        });
        JScrollPane listScroll = new JScrollPane(receiptList);
        listScroll.setPreferredSize(new Dimension(300, 0));
        listScroll.setBorder(Theme.cardBorder());

        receiptDetails.setEditable(false);
        receiptDetails.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));
        receiptDetails.setBackground(Theme.SURFACE);
        receiptDetails.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JScrollPane detailScroll = new JScrollPane(receiptDetails);
        detailScroll.setBorder(Theme.cardBorder());

        add(listScroll, BorderLayout.WEST);
        add(detailScroll, BorderLayout.CENTER);
        refresh();
    }

    public void refresh() {
        listModel.clear();
        receiptDetails.setText("Select a receipt to view it.");
        Path directory = receiptWriter.getReceiptsDirectory();
        if (!Files.isDirectory(directory)) return;
        try {
            List<Path> files;
            try (java.util.stream.Stream<Path> paths = Files.list(directory)) {
                files = paths.filter(path -> path.getFileName().toString().endsWith(".txt"))
                        .sorted(Comparator.comparing(
                                (Path path) -> path.getFileName().toString()).reversed())
                        .collect(Collectors.toList());
            }
            for (Path file : files) listModel.addElement(file);
        } catch (IOException exception) {
            receiptDetails.setText("Could not load saved receipts.\n" + exception.getMessage());
        }
    }

    private void showSelectedReceipt() {
        Path selected = receiptList.getSelectedValue();
        if (selected == null) return;
        try {
            receiptDetails.setText(new String(Files.readAllBytes(selected), StandardCharsets.UTF_8));
            receiptDetails.setCaretPosition(0);
        } catch (IOException exception) {
            receiptDetails.setText("Could not read receipt.\n" + exception.getMessage());
        }
    }
}
