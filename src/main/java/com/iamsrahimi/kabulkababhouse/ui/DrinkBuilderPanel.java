package com.iamsrahimi.kabulkababhouse.ui;

import com.iamsrahimi.kabulkababhouse.model.Drink;
import com.iamsrahimi.kabulkababhouse.model.DrinkSize;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ButtonGroup;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

/** UI for choosing a drink flavor and size. */
public class DrinkBuilderPanel extends JPanel {
    private final Consumer<Drink> onAdd;
    private final JComboBox<String> flavorBox = new JComboBox<>(
            new String[]{"Water", "Cola", "Orange soda", "Doogh"});
    private final Map<DrinkSize, JToggleButton> sizeButtons = new EnumMap<>(DrinkSize.class);

    public DrinkBuilderPanel(Consumer<Drink> onAdd) {
        super(new BorderLayout(0, 18));
        this.onAdd = onAdd;
        setOpaque(false);

        JLabel heading = new JLabel("Choose a drink");
        heading.setFont(Theme.SECTION);
        JPanel form = new JPanel(new BorderLayout(0, 16));
        form.setBackground(Theme.SURFACE);
        form.setBorder(Theme.cardBorder());

        JPanel flavorRow = new JPanel(new BorderLayout(10, 0));
        flavorRow.setOpaque(false);
        JLabel flavorLabel = new JLabel("Flavor");
        flavorLabel.setFont(Theme.BODY_BOLD);
        flavorBox.setFont(Theme.BODY);
        flavorRow.add(flavorLabel, BorderLayout.WEST);
        flavorRow.add(flavorBox, BorderLayout.CENTER);

        JPanel sizes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        sizes.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
        for (DrinkSize size : DrinkSize.values()) {
            JToggleButton button = new JToggleButton(size.getDisplayName() + "  " + money(size.getPrice()));
            Theme.styleChoiceButton(button);
            group.add(button);
            sizes.add(button);
            sizeButtons.put(size, button);
            if (size == DrinkSize.SMALL) button.setSelected(true);
        }

        JButton addButton = new JButton("Add Drink to Order");
        addButton.setIcon(new AppIcon(AppIcon.Type.CART, java.awt.Color.WHITE, 19));
        addButton.setIconTextGap(9);
        Theme.stylePrimaryButton(addButton);
        addButton.setHorizontalAlignment(SwingConstants.CENTER);
        addButton.addActionListener(event -> addDrink());

        JPanel formBody = new JPanel(new BorderLayout(0, 14));
        formBody.setOpaque(false);
        formBody.add(flavorRow, BorderLayout.NORTH);
        JPanel sizePanel = new JPanel(new BorderLayout(0, 6));
        sizePanel.setOpaque(false);
        JLabel sizeLabel = new JLabel("Size");
        sizeLabel.setFont(Theme.BODY_BOLD);
        sizePanel.add(sizeLabel, BorderLayout.NORTH);
        sizePanel.add(sizes, BorderLayout.CENTER);
        formBody.add(sizePanel, BorderLayout.CENTER);
        formBody.add(addButton, BorderLayout.SOUTH);
        form.add(heading, BorderLayout.NORTH);
        form.add(formBody, BorderLayout.CENTER);
        add(form, BorderLayout.NORTH);
    }

    private void addDrink() {
        DrinkSize size = sizeButtons.entrySet().stream()
                .filter(entry -> entry.getValue().isSelected()).map(Map.Entry::getKey)
                .findFirst().orElse(DrinkSize.SMALL);
        onAdd.accept(new Drink(size, (String) flavorBox.getSelectedItem()));
    }

    private String money(java.math.BigDecimal amount) {
        return "$" + amount.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString();
    }
}
