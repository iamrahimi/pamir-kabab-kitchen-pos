package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.KababPlate;
import com.iamsrahimi.pamirkababkitchen.model.KababType;
import com.iamsrahimi.pamirkababkitchen.model.PlateSize;
import com.iamsrahimi.pamirkababkitchen.model.ToppingCategory;
import com.iamsrahimi.pamirkababkitchen.model.ToppingOption;
import com.iamsrahimi.pamirkababkitchen.model.ToppingSelection;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.JSpinner;
import javax.swing.JScrollPane;
import javax.swing.Scrollable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Rectangle;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/** UI for selecting a kabab plate and its toppings. */
public class PlateBuilderPanel extends JPanel {
    private final Consumer<KababPlate> onAdd;
    private final Map<KababType, JToggleButton> typeButtons = new EnumMap<>(KababType.class);
    private final Map<PlateSize, JToggleButton> sizeButtons = new EnumMap<>(PlateSize.class);
    private final Map<ToppingOption, JCheckBox> toppingChecks = new EnumMap<>(ToppingOption.class);
    private final Map<ToppingOption, JSpinner> toppingQuantities = new EnumMap<>(ToppingOption.class);
    private final Map<ToppingOption, JLabel> toppingPriceLabels = new EnumMap<>(ToppingOption.class);
    private final JComboBox<String> specialOption = new JComboBox<>(new String[]{
            "Standard Afghan rice", "Extra-spiced Afghan rice (included)"});

    public PlateBuilderPanel(Consumer<KababPlate> onAdd) {
        super(new BorderLayout(0, 10));
        this.onAdd = onAdd;
        setOpaque(true);
        setBackground(Theme.SURFACE);
        setBorder(Theme.cardBorder());

        add(createPlateHeader(), BorderLayout.NORTH);
        JPanel details = new ScrollableFormPanel();
        details.setOpaque(false);
        GridBagConstraints row = new GridBagConstraints();
        row.gridx = 0;
        row.weightx = 1;
        row.fill = GridBagConstraints.HORIZONTAL;
        row.anchor = GridBagConstraints.NORTHWEST;
        row.insets = new java.awt.Insets(8, 0, 0, 0);
        row.gridy = 0;
        details.add(prepareSection(createTypeSection(), 80), row);
        row.gridy = 1;
        details.add(prepareSection(createSizeSection(), 80), row);
        row.gridy = 2;
        row.weighty = 1;
        row.fill = GridBagConstraints.BOTH;
        details.add(createToppingsSection(), row);
        JScrollPane formScrollPane = new JScrollPane(details,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        formScrollPane.setBorder(BorderFactory.createEmptyBorder());
        formScrollPane.setOpaque(false);
        formScrollPane.getViewport().setOpaque(false);
        formScrollPane.getVerticalScrollBar().setUnitIncrement(24);
        add(formScrollPane, BorderLayout.CENTER);
        add(createSpecialRow(), BorderLayout.SOUTH);
    }

    private JPanel createPlateHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        JLabel title = new JLabel("Afghan Kabab Plate");
        title.setForeground(java.awt.Color.WHITE);
        title.setFont(Theme.SECTION);
        header.add(title, BorderLayout.CENTER);
        header.setPreferredSize(new Dimension(500, 48));
        return header;
    }

    private JPanel prepareSection(JPanel section, int height) {
        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.setPreferredSize(new Dimension(500, height));
        return section;
    }

    private JPanel createTypeSection() {
        JPanel section = sectionPanel("Kabab type");
        JPanel choices = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        choices.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
        for (KababType type : KababType.values()) {
            JToggleButton button = new JToggleButton(type.getDisplayName());
            Theme.styleChoiceButton(button);
            AppIcon.Type iconType = kababIcon(type);
            button.setIcon(new AppIcon(iconType,
                    button.isSelected() ? java.awt.Color.WHITE : Theme.NAVY, 19));
            button.setIconTextGap(7);
            button.addItemListener(event -> button.setIcon(new AppIcon(iconType,
                    button.isSelected() ? java.awt.Color.WHITE : Theme.NAVY, 19)));
            group.add(button);
            choices.add(button);
            typeButtons.put(type, button);
            if (type == KababType.CHICKEN) button.setSelected(true);
        }
        section.add(choices, BorderLayout.CENTER);
        return section;
    }

    private JPanel createSizeSection() {
        JPanel section = sectionPanel("Plate size");
        JPanel choices = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        choices.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
        for (PlateSize size : PlateSize.values()) {
            String label = size.getDisplayName() + "  " + money(size.getPlatePrice());
            JToggleButton button = new JToggleButton(label);
            Theme.styleChoiceButton(button);
            group.add(button);
            choices.add(button);
            sizeButtons.put(size, button);
            button.addActionListener(event -> updateToppingPriceLabels(size));
            if (size == PlateSize.SMALL) button.setSelected(true);
        }
        section.add(choices, BorderLayout.CENTER);
        return section;
    }

    private JPanel createToppingsSection() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        JLabel title = new JLabel("Toppings");
        title.setFont(Theme.SECTION);
        title.setBorder(BorderFactory.createEmptyBorder(2, 2, 8, 0));
        wrapper.add(title, BorderLayout.NORTH);

        JPanel groups = new JPanel(new GridBagLayout());
        groups.setOpaque(false);
        groups.setPreferredSize(new Dimension(500, 420));
        addToppingGroup(groups, createToppingGroup(ToppingCategory.MEAT), 0, 0, 142);
        addToppingGroup(groups, createToppingGroup(ToppingCategory.PREMIUM), 1, 0, 142);
        addToppingGroup(groups, createToppingGroup(ToppingCategory.REGULAR), 0, 1, 200);
        addToppingGroup(groups, createToppingGroup(ToppingCategory.CONDIMENT), 1, 1, 200);
        wrapper.add(groups, BorderLayout.CENTER);
        wrapper.setPreferredSize(new Dimension(500, 420));
        return wrapper;
    }

    private void addToppingGroup(JPanel parent, JPanel group, int column, int row, int height) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.weightx = 1;
        constraints.weighty = row == 1 ? 1 : 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.anchor = GridBagConstraints.NORTH;
        constraints.insets = new java.awt.Insets(4, 4, 4, 4);
        group.setPreferredSize(new Dimension(240, height));
        parent.add(group, constraints);
    }

    private JPanel createToppingGroup(ToppingCategory category) {
        JPanel group = new JPanel();
        group.setLayout(new javax.swing.BoxLayout(group, javax.swing.BoxLayout.Y_AXIS));
        group.setBackground(Theme.SURFACE);
        group.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(Theme.cardBorder(), category.getDisplayName(),
                        TitledBorder.LEFT, TitledBorder.TOP, Theme.BODY_BOLD, Theme.NAVY),
                BorderFactory.createEmptyBorder(4, 8, 8, 8)));
        group.setPreferredSize(new Dimension(240, 140));
        for (ToppingOption option : ToppingOption.values()) {
            if (option.getCategory() != category) continue;
            JCheckBox checkBox = new JCheckBox(option.getDisplayName());
            checkBox.setFont(Theme.BODY);
            checkBox.setOpaque(false);
            JLabel priceLabel = new JLabel(toppingPriceText(option, PlateSize.SMALL));
            priceLabel.setFont(Theme.BODY);
            priceLabel.setForeground(Theme.MUTED);
            priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);
            priceLabel.setToolTipText(toppingPriceDetails(option, PlateSize.SMALL));
            toppingPriceLabels.put(option, priceLabel);

            JSpinner quantity = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
            quantity.setEnabled(false);
            quantity.setPreferredSize(new java.awt.Dimension(62, 27));
            checkBox.addActionListener(event -> quantity.setEnabled(checkBox.isSelected()));
            JPanel row = new JPanel(new BorderLayout(8, 0));
            row.setOpaque(false);
            row.setPreferredSize(new Dimension(280, 27));
            row.setMinimumSize(new Dimension(160, 27));
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 27));
            row.add(checkBox, BorderLayout.CENTER);
            JPanel priceAndQuantity = new JPanel(new BorderLayout(6, 0));
            priceAndQuantity.setOpaque(false);
            priceAndQuantity.add(priceLabel, BorderLayout.CENTER);
            priceAndQuantity.add(quantity, BorderLayout.EAST);
            row.add(priceAndQuantity, BorderLayout.EAST);
            group.add(row);
            toppingChecks.put(option, checkBox);
            toppingQuantities.put(option, quantity);
        }
        return group;
    }

    private JPanel createSpecialRow() {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        JPanel special = new JPanel(new BorderLayout(8, 0));
        special.setOpaque(false);
        JLabel label = new JLabel("Special option", new AppIcon(AppIcon.Type.RICE, Theme.NAVY, 18),
                SwingConstants.LEFT);
        label.setFont(Theme.BODY_BOLD);
        label.setIconTextGap(6);
        special.add(label, BorderLayout.WEST);
        specialOption.setFont(Theme.BODY);
        special.add(specialOption, BorderLayout.CENTER);

        JButton addButton = new JButton("Add Plate to Order");
        addButton.setIcon(new AppIcon(AppIcon.Type.CART, java.awt.Color.WHITE, 19));
        addButton.setIconTextGap(9);
        Theme.stylePrimaryButton(addButton);
        addButton.addActionListener(event -> addPlate());
        row.add(special, BorderLayout.CENTER);
        row.add(addButton, BorderLayout.EAST);
        row.setPreferredSize(new Dimension(500, 52));
        return row;
    }

    private void addPlate() {
        KababType selectedType = typeButtons.entrySet().stream()
                .filter(entry -> entry.getValue().isSelected()).map(Map.Entry::getKey)
                .findFirst().orElse(KababType.CHICKEN);
        PlateSize selectedSize = sizeButtons.entrySet().stream()
                .filter(entry -> entry.getValue().isSelected()).map(Map.Entry::getKey)
                .findFirst().orElse(PlateSize.SMALL);

        List<ToppingSelection> toppings = new ArrayList<>();
        for (ToppingOption option : ToppingOption.values()) {
            JCheckBox checkBox = toppingChecks.get(option);
            if (checkBox != null && checkBox.isSelected()) {
                int quantity = (Integer) toppingQuantities.get(option).getValue();
                toppings.add(new ToppingSelection(option, quantity));
            }
        }

        String selectedSpecial = (String) specialOption.getSelectedItem();
        if (selectedSpecial == null) selectedSpecial = "Standard Afghan rice";
        selectedSpecial = selectedSpecial.replace(" (included)", "");
        onAdd.accept(new KababPlate(selectedSize, selectedType, toppings, selectedSpecial));
        resetForm();
    }

    private void resetForm() {
        typeButtons.get(KababType.CHICKEN).setSelected(true);
        sizeButtons.get(PlateSize.SMALL).setSelected(true);
        for (JCheckBox checkBox : toppingChecks.values()) checkBox.setSelected(false);
        for (JSpinner spinner : toppingQuantities.values()) {
            spinner.setValue(1);
            spinner.setEnabled(false);
        }
        updateToppingPriceLabels(PlateSize.SMALL);
        specialOption.setSelectedIndex(0);
    }

    private JPanel sectionPanel(String title) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder(Theme.cardBorder(), title,
                TitledBorder.LEFT, TitledBorder.TOP, Theme.BODY_BOLD, Theme.NAVY));
        return panel;
    }

    private AppIcon.Type kababIcon(KababType type) {
        switch (type) {
            case CHICKEN: return AppIcon.Type.CHICKEN;
            case BEEF: return AppIcon.Type.BEEF;
            case LAMB: return AppIcon.Type.LAMB;
            case CHAPLI: return AppIcon.Type.CHAPLI;
            default: throw new IllegalArgumentException("Unsupported kabab type: " + type);
        }
    }

    private void updateToppingPriceLabels(PlateSize size) {
        for (Map.Entry<ToppingOption, JLabel> entry : toppingPriceLabels.entrySet()) {
            ToppingOption option = entry.getKey();
            JLabel priceLabel = entry.getValue();
            priceLabel.setText(toppingPriceText(option, size));
            priceLabel.setToolTipText(toppingPriceDetails(option, size));
        }
    }

    private String toppingPriceText(ToppingOption option, PlateSize size) {
        if (option.getCategory() == ToppingCategory.REGULAR
                || option.getCategory() == ToppingCategory.CONDIMENT) {
            return "Included";
        }
        return "+" + money(option.getFirstPortionPrice(size));
    }

    private String toppingPriceDetails(ToppingOption option, PlateSize size) {
        if (option.getCategory() == ToppingCategory.REGULAR
                || option.getCategory() == ToppingCategory.CONDIMENT) {
            return "Included with the plate.";
        }
        return "First portion: " + money(option.getFirstPortionPrice(size))
                + "; each additional portion: "
                + money(option.getAdditionalPortionPrice(size)) + ".";
    }

    private String money(java.math.BigDecimal amount) {
        return "$" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    /** Keeps the form full width while allowing only vertical scrolling. */
    private static final class ScrollableFormPanel extends JPanel implements Scrollable {
        private ScrollableFormPanel() {
            super(new GridBagLayout());
        }

        @Override public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
        @Override public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 24;
        }
        @Override public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return Math.max(24, visibleRect.height - 24);
        }
        @Override public boolean getScrollableTracksViewportWidth() { return true; }
        @Override public boolean getScrollableTracksViewportHeight() { return false; }
    }
}
