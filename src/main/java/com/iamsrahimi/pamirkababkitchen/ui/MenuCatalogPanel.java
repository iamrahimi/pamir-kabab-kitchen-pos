package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.KababType;
import com.iamsrahimi.pamirkababkitchen.model.PlateSize;
import com.iamsrahimi.pamirkababkitchen.model.ToppingCategory;
import com.iamsrahimi.pamirkababkitchen.model.ToppingOption;
import com.iamsrahimi.pamirkababkitchen.model.DrinkSize;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;

/** Read-only menu screen for prices and available customizations. */
public class MenuCatalogPanel extends JPanel {
    public MenuCatalogPanel() {
        super(new BorderLayout(0, 14));
        setBackground(Theme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));

        JLabel title = new JLabel("Menu and prices");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.TEXT);
        add(title, BorderLayout.NORTH);

        JTextArea menuText = new JTextArea(buildMenuText());
        menuText.setEditable(false);
        menuText.setFont(Theme.BODY);
        menuText.setForeground(Theme.TEXT);
        menuText.setBackground(Theme.SURFACE);
        menuText.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        menuText.setLineWrap(true);
        menuText.setWrapStyleWord(true);
        menuText.setCaretPosition(0);
        menuText.setRows(30);

        JScrollPane scroll = new JScrollPane(menuText);
        scroll.setBorder(Theme.cardBorder());
        add(scroll, BorderLayout.CENTER);
    }

    private String buildMenuText() {
        StringBuilder text = new StringBuilder();
        text.append("KABAB PLATES\n");
        text.append("Small ").append(money(PlateSize.SMALL.getPlatePrice())).append("   |   ")
                .append("Medium ").append(money(PlateSize.MEDIUM.getPlatePrice())).append("   |   ")
                .append("Large ").append(money(PlateSize.LARGE.getPlatePrice())).append("\n");
        for (KababType type : KababType.values()) text.append("• ").append(type.getDisplayName()).append("\n");
        text.append("• Standard or extra-spiced Afghan rice (included)\n\n");

        text.append("TOPPINGS\n");
        for (ToppingCategory category : ToppingCategory.values()) {
            text.append("\n").append(category.getDisplayName()).append(":\n");
            for (ToppingOption option : ToppingOption.values()) {
                if (option.getCategory() == category) {
                    text.append("  • ").append(option.getDisplayName()).append(" — ")
                            .append(toppingPriceDescription(option)).append("\n");
                }
            }
        }
        text.append("\nFor meat and premium toppings, the first portion has the listed price.\n")
                .append("Each extra portion has its own additional charge.\n\n");

        text.append("DRINKS\n");
        text.append("Water, Cola, Orange soda, Doogh\n");
        text.append("Small ").append(money(DrinkSize.SMALL.getPrice())).append("   |   ")
                .append("Medium ").append(money(DrinkSize.MEDIUM.getPrice())).append("   |   ")
                .append("Large ").append(money(DrinkSize.LARGE.getPrice())).append("\n\n");

        text.append("MAIN SIDES\nAfghan fries or bolani — $1.50 each\n");
        return text.toString();
    }

    private String toppingPriceDescription(ToppingOption option) {
        if (option.getCategory() == ToppingCategory.REGULAR
                || option.getCategory() == ToppingCategory.CONDIMENT) {
            return "0.0";
        }

        String sizePrices = "Small " + money(option.getFirstPortionPrice(PlateSize.SMALL))
                + " | Medium " + money(option.getFirstPortionPrice(PlateSize.MEDIUM))
                + " | Large " + money(option.getFirstPortionPrice(PlateSize.LARGE));
        String extraPrices = "extra portion: "
                + money(option.getAdditionalPortionPrice(PlateSize.SMALL)) + " / "
                + money(option.getAdditionalPortionPrice(PlateSize.MEDIUM)) + " / "
                + money(option.getAdditionalPortionPrice(PlateSize.LARGE));
        return sizePrices + " (" + extraPrices + ")";
    }

    private String money(java.math.BigDecimal amount) {
        return "$" + amount.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString();
    }
}
