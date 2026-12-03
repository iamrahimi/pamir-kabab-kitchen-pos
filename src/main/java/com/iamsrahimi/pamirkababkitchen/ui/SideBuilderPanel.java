package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.MainSide;
import com.iamsrahimi.pamirkababkitchen.model.SideType;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ButtonGroup;
import javax.swing.JToggleButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

/** UI for choosing a main side. */
public class SideBuilderPanel extends JPanel {
    private final Consumer<MainSide> onAdd;
    private final Map<SideType, JToggleButton> sideButtons = new EnumMap<>(SideType.class);

    public SideBuilderPanel(Consumer<MainSide> onAdd) {
        super(new BorderLayout(0, 18));
        this.onAdd = onAdd;
        setOpaque(false);

        JPanel form = new JPanel(new BorderLayout(0, 18));
        form.setBackground(Theme.SURFACE);
        form.setBorder(Theme.cardBorder());
        JLabel heading = new JLabel("Choose a main side  ·  $1.50 each");
        heading.setFont(Theme.SECTION);

        JPanel choices = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 6));
        choices.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
        for (SideType type : SideType.values()) {
            JToggleButton button = new JToggleButton(type.getDisplayName());
            Theme.styleChoiceButton(button);
            group.add(button);
            choices.add(button);
            sideButtons.put(type, button);
            if (type == SideType.AFGHAN_FRIES) button.setSelected(true);
        }

        JButton addButton = new JButton("Add Side to Order");
        addButton.setIcon(new AppIcon(AppIcon.Type.CART, java.awt.Color.WHITE, 19));
        addButton.setIconTextGap(9);
        Theme.stylePrimaryButton(addButton);
        addButton.addActionListener(event -> addSide());
        JPanel body = new JPanel(new BorderLayout(0, 20));
        body.setOpaque(false);
        body.add(choices, BorderLayout.NORTH);
        body.add(addButton, BorderLayout.SOUTH);
        form.add(heading, BorderLayout.NORTH);
        form.add(body, BorderLayout.CENTER);
        add(form, BorderLayout.NORTH);
    }

    private void addSide() {
        SideType type = sideButtons.entrySet().stream()
                .filter(entry -> entry.getValue().isSelected()).map(Map.Entry::getKey)
                .findFirst().orElse(SideType.AFGHAN_FRIES);
        onAdd.accept(new MainSide(type));
    }
}
