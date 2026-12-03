# Pamir Kabab House POS

Pamir Kabab House POS is a beginner-friendly Java point-of-sale application for an Afghan kabab restaurant. Customers can customize kabab plates, drinks, and sides in the desktop GUI or command-line interface (CLI).

## Features

- Add small, medium, or large chicken, beef, lamb, or chapli kabab plates.
- Customize meat, premium, regular, and condiment toppings, including quantities.
- Choose standard or extra-spiced Afghan rice.
- Add drinks and Afghan fries or bolani.
- Review the complete order and total before confirming.
- Save each confirmed order as a timestamped text receipt in `receipts/`.
- Cancel an order and return to the home screen.
- Browse the menu and open previously saved receipts in either the GUI or CLI.
- Choose GUI or CLI from the startup menu, or launch either directly with `--gui` or `--cli`.

## Package structure

The base package is `com.iamsrahimi.pamirkababhouse`. Each package matches its folder:

```text
src/main/java/com/iamsrahimi/pamirkababhouse/
├── Main.java
├── model/       # Products, order, sizes, kabab types, and toppings
├── receipt/     # Receipt file creation
└── ui/          # GUI screens, reusable product forms, and the console menu
```

- `model` contains the business objects and pricing rules.
- `ui` contains `MainFrame`, the product customization panels, the cart, menu and receipt-history screens, plus the original `ConsoleMenu`.
- `receipt` saves confirmed orders to text files.
- `Main` starts the application.

## Run in IntelliJ IDEA

1. Open the `PamirKababHousePOS` project folder or its `pom.xml` in IntelliJ IDEA and import it as a Maven project.
2. Set the project SDK to JDK 17 or later and allow IntelliJ to load the Maven project.
3. Open `src/main/java/com/iamsrahimi/pamirkababhouse/Main.java` and click the green Run icon beside `main`.
4. Choose GUI or CLI from the startup menu. To launch one mode directly, add `--gui` or `--cli` under **Run → Edit Configurations → Program arguments**.

The `receipts` folder is created in the Maven project root the first time an order is confirmed. The app looks upward from IntelliJ's working directory for `pom.xml`, then prints the full receipt path after checkout.

## Price notes

- Plate prices: Small $3.50, Medium $7.50, Large $9.50.
- Extra kabab meat follows the capstone's meat topping prices; additional portions use the extra meat price.
- Feta cheese follows the premium topping and extra cheese prices.
- Regular toppings and condiments are included.
- Drinks cost $2.00 / $2.50 / $3.00 by size. Main sides cost $1.50.
- The extra-spiced rice customization is included.

See [class-diagram.md](class-diagram.md) for the starting UML class diagram.
