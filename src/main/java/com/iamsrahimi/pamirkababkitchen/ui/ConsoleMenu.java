package com.iamsrahimi.pamirkababkitchen.ui;

import com.iamsrahimi.pamirkababkitchen.model.*;
import com.iamsrahimi.pamirkababkitchen.receipt.ReceiptWriter;

import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ConsoleMenu {
    private final Scanner input;
    private final ReceiptWriter receiptWriter = new ReceiptWriter();
    private static final String LINE = "------------------------------------------------------------";

    public ConsoleMenu(Scanner input) { this.input = input; }

    public void run() {
        printWelcome();
        boolean running = true;
        while (running) {
            System.out.println("\n[1] Start a new order");
            System.out.println("[2] View saved orders");
            System.out.println("[0] Exit");
            int choice = readInt("Choose an option: ", 0, 2);
            if (choice == 1) runOrder(new Order());
            else if (choice == 2) viewSavedOrders();
            else running = false;
        }
        System.out.println("\nThank you for visiting pamir Kabab kitchen. Tashakor!");
    }

    private void viewSavedOrders() {
        Path receiptsDirectory = receiptWriter.getReceiptsDirectory();
        if (!Files.isDirectory(receiptsDirectory)) {
            System.out.println("\nThere are no saved orders yet.");
            return;
        }

        List<Path> receipts;
        try (Stream<Path> files = Files.list(receiptsDirectory)) {
            receipts = files
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .sorted(Comparator.comparing(
                            (Path path) -> path.getFileName().toString()).reversed())
                    .collect(Collectors.toList());
        } catch (IOException exception) {
            System.out.println("\nCould not load saved orders: " + exception.getMessage());
            return;
        }

        if (receipts.isEmpty()) {
            System.out.println("\nThere are no saved orders yet.");
            return;
        }

        System.out.println("\n" + LINE);
        System.out.println("SAVED ORDERS (newest first)");
        System.out.println(LINE);
        for (int index = 0; index < receipts.size(); index++) {
            System.out.printf("[%d] %s%n", index + 1,
                    receipts.get(index).getFileName());
        }
        System.out.println("[0] Back to home");
        int choice = readInt("Choose an order to view: ", 0, receipts.size());
        if (choice == 0) return;

        Path selectedReceipt = receipts.get(choice - 1);
        try {
            System.out.println("\n" + Files.readString(selectedReceipt, StandardCharsets.UTF_8));
        } catch (IOException exception) {
            System.out.println("\nCould not read this receipt: " + exception.getMessage());
        }
        System.out.print("Press Enter to return to the saved orders list...");
        input.nextLine();
    }

    private void printWelcome() {
        System.out.println("\n============================================================");
        System.out.println("                 PAMIR KABAB KITCHEN");
        System.out.println("            Afghan flavors, made your way");
        System.out.println("============================================================");
    }

    private void runOrder(Order order) {
        boolean ordering = true;
        while (ordering) {
            showOrder(order);
            System.out.println("\n[1] Add a kabab plate");
            System.out.println("[2] Add a drink");
            System.out.println("[3] Add a main side");
            System.out.println("[4] Checkout");
            System.out.println("[0] Cancel this order");
            int choice = readInt("Choose an option: ", 0, 4);
            switch (choice) {
                case 1: order.addItem(createPlate()); break;
                case 2: order.addItem(createDrink()); break;
                case 3: order.addItem(createSide()); break;
                case 4: ordering = !checkout(order); break;
                case 0:
                    order.clear();
                    System.out.println("Order canceled. Returning to the home screen.");
                    ordering = false;
                    break;
                default: break;
            }
        }
    }

    private void showOrder(Order order) {
        System.out.println("\n" + LINE);
        System.out.println("YOUR ORDER");
        System.out.println(LINE);
        if (order.isEmpty()) {
            System.out.println("Your order is empty. Add a kabab plate, drink, or side to begin.");
        } else {
            int number = 1;
            for (Orderable item : order.getItems()) {
                System.out.printf("%2d. %-48s %8s%n", number++, shorten(item.getDescription(), 48), money(item.getPrice()));
            }
            System.out.println(LINE);
            System.out.printf("%-50s %8s%n", "Current total:", money(order.getTotal()));
        }
        System.out.println(LINE);
    }

    private KababPlate createPlate() {
        System.out.println("\n--- Customize your kabab plate ---");
        KababType type = chooseEnum("Choose your kabab:", KababType.values(), KababType::getDisplayName);
        PlateSize size = chooseEnum("Choose your plate size:", PlateSize.values(), PlateSize::getDisplayName);
        List<ToppingSelection> toppings = new ArrayList<>();
        for (ToppingCategory category : ToppingCategory.values()) {
            System.out.println("\n" + category.getDisplayName() + ":");
            for (ToppingOption option : ToppingOption.values()) {
                if (option.getCategory() != category) continue;
                String price = toppingPricePrompt(option, size);
                int quantity = readInt("  " + option.getDisplayName() + " " + price
                        + " (0 for none, up to 10): ", 0, 10);
                if (quantity > 0) toppings.add(new ToppingSelection(option, quantity));
            }
        }
        System.out.println("\nSpecial option:");
        System.out.println("[1] Standard Afghan rice");
        System.out.println("[2] Extra-spiced Afghan rice (included)");
        int specialChoice = readInt("Choose an option: ", 1, 2);
        String special = specialChoice == 2 ? "Extra-spiced Afghan rice" : "Standard Afghan rice";

        KababPlate plate = new KababPlate(size, type, toppings, special);
        System.out.println("\nAdded: " + plate.getDescription());
        System.out.println("Plate price: " + money(plate.getPrice()));
        return plate;
    }

    private Drink createDrink() {
        System.out.println("\n--- Add a drink ---");
        String[] flavors = {"Water", "Cola", "Orange soda", "Doogh"};
        String flavor = chooseString("Choose a drink:", flavors);
        DrinkSize size = chooseEnum("Choose a size:", DrinkSize.values(), DrinkSize::getDisplayName);
        Drink drink = new Drink(size, flavor);
        System.out.println("Added: " + drink.getDescription() + " — " + money(drink.getPrice()));
        return drink;
    }

    private MainSide createSide() {
        System.out.println("\n--- Add a main side ---");
        SideType type = chooseEnum("Choose a side:", SideType.values(), SideType::getDisplayName);
        MainSide side = new MainSide(type);
        System.out.println("Added: " + side.getDescription() + " — " + money(side.getPrice()));
        return side;
    }

    /** Returns true when checkout finishes and the order flow should return home. */
    private boolean checkout(Order order) {
        if (order.isEmpty()) {
            System.out.println("\nYour order is empty. Add a kabab plate, drink, or side before checkout.");
            return false;
        }
        if (!order.hasKababPlate()) {
            boolean hasDrinkOrSide = false;
            for (Orderable item : order.getItems()) {
                if (item instanceof Drink || item instanceof MainSide) hasDrinkOrSide = true;
            }
            if (!hasDrinkOrSide) {
                System.out.println("A drink or main side is required when ordering zero kabab plates.");
                return false;
            }
        }

        System.out.println("\n============================================================");
        System.out.println("                    REVIEW YOUR ORDER");
        System.out.println("============================================================");
        int number = 1;
        for (Orderable item : order.getItems()) {
            System.out.println(number++ + ". " + item.getDescription());
            System.out.println("   Price: " + money(item.getPrice()));
        }
        System.out.println(LINE);
        System.out.println("TOTAL: " + money(order.getTotal()));
        System.out.println(LINE);
        System.out.println("[1] Confirm and save receipt");
        System.out.println("[0] Cancel order and return home");
        int choice = readInt("Choose an option: ", 0, 1);
        if (choice == 0) {
            order.clear();
            System.out.println("Order canceled. Returning to the home screen.");
            return true;
        }
        try {
            Path receipt = receiptWriter.saveReceipt(order);
            System.out.println("\nOrder complete! Receipt saved to: " + receipt);
            System.out.println("Thank you! Tashakor!");
        } catch (IOException e) {
            System.out.println("Your order is complete, but the receipt could not be saved.");
            System.out.println("Details: " + e.getMessage());
        }
        return true;
    }

    private <T> T chooseEnum(String prompt, T[] choices, java.util.function.Function<T, String> label) {
        System.out.println("\n" + prompt);
        for (int i = 0; i < choices.length; i++) System.out.println("[" + (i + 1) + "] " + label.apply(choices[i]));
        int number = readInt("Enter a number: ", 1, choices.length);
        return choices[number - 1];
    }

    private String chooseString(String prompt, String[] choices) {
        System.out.println("\n" + prompt);
        for (int i = 0; i < choices.length; i++) System.out.println("[" + (i + 1) + "] " + choices[i]);
        int number = readInt("Enter a number: ", 1, choices.length);
        return choices[number - 1];
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                int number = Integer.parseInt(text);
                if (number >= min && number <= max) return number;
            } catch (NumberFormatException ignored) { }
            System.out.println("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    private String money(java.math.BigDecimal amount) {
        return "$" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private String toppingPricePrompt(ToppingOption option, PlateSize size) {
        if (option.getCategory() == ToppingCategory.REGULAR
                || option.getCategory() == ToppingCategory.CONDIMENT) {
            return "[included]";
        }
        return "[first " + money(option.getFirstPortionPrice(size))
                + ", each extra " + money(option.getAdditionalPortionPrice(size)) + "]";
    }

    private String shorten(String text, int maxLength) {
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength - 3) + "...";
    }
}
