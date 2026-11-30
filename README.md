# Pamir Kabab House POS

A beginner-friendly Java console point-of-sale application for a fictional Afghan kabab restaurant.

## Features

- Add small, medium, or large chicken, beef, lamb, or chapli kabab plates.
- Customize meat, premium, regular, and condiment toppings, including quantities.
- Choose standard or extra-spiced Afghan rice.
- Add drinks and Afghan fries or bolani.
- Review the complete order and total before confirming.
- Save each confirmed order as a timestamped text receipt in `receipts/`.
- Cancel an order and return to the home screen.

## Package structure

The base package is `com.iamsrahimi`. Each package matches its folder:

```text
src/main/java/com/iamsrahimi/
├── Main.java
├── model/       # Products, order, sizes, kabab types, and toppings
├── receipt/     # Receipt file creation
└── ui/          # Customer-facing console menus and input
```

- `model` contains the business objects and pricing rules.
- `ui` handles prompts, input validation, and screen display.
- `receipt` saves confirmed orders to text files.
- `Main` starts the application.

## Run in IntelliJ IDEA

1. Open the `PamirKababHousePOS` folder or its `pom.xml` in IntelliJ IDEA and import it as a Maven project.
2. Set the project SDK to JDK 17 or later and allow IntelliJ to load the Maven project.
3. Open `src/main/java/com/iamsrahimi/Main.java`.
4. Click the green Run icon beside `main`.

The `receipts` folder is created in the working directory the first time an order is confirmed.

## Price notes

- Plate prices: Small $3.50, Medium $7.50, Large $9.50.
- Extra kabab meat follows the capstone's meat topping prices; additional portions use the extra meat price.
- Feta cheese follows the premium topping and extra cheese prices.
- Regular toppings and condiments are included.
- Drinks cost $2.00 / $2.50 / $3.00 by size. Main sides cost $1.50.
- The extra-spiced rice customization is included.

See [class-diagram.md](class-diagram.md) for the starting UML class diagram.
