# Starting Class Diagram

The Java package prefix for the application is `com.iamsrahimi`.

```mermaid
classDiagram
    class Orderable {
        <<interface>>
        +getPrice() BigDecimal
        +getDescription() String
    }
    class Order {
        -List~Orderable~ items
        +addItem(item)
        +getItems()
        +getTotal() BigDecimal
        +clear()
    }
    class KababPlate {
        -PlateSize size
        -KababType type
        -List~ToppingSelection~ toppings
        -String specialOption
        +getPrice() BigDecimal
        +getDescription() String
    }
    class Drink {
        -DrinkSize size
        -String flavor
        +getPrice() BigDecimal
        +getDescription() String
    }
    class MainSide {
        -SideType type
        +getPrice() BigDecimal
        +getDescription() String
    }
    class ToppingOption {
        <<enumeration>>
        EXTRA_CHICKEN
        EXTRA_BEEF
        EXTRA_LAMB
        EXTRA_CHAPLI
        FETA_CHEESE
        TOMATO
        CUCUMBER
        LETTUCE
        RED_ONION
        PICKLED_CARROT
        CABBAGE
        GREEN_CHUTNEY
        YOGURT_SAUCE
        TOMATO_CHUTNEY
    }
    class ToppingCategory {
        <<enumeration>>
        MEAT
        PREMIUM
        REGULAR
        CONDIMENT
    }
    class ToppingSelection {
        -ToppingOption option
        -int quantity
        +getPrice(size) BigDecimal
    }
    class ConsoleMenu
    class ReceiptWriter
    class PlateSize {
        <<enumeration>>
        SMALL
        MEDIUM
        LARGE
    }
    class KababType {
        <<enumeration>>
        CHICKEN
        BEEF
        LAMB
        CHAPLI
    }
    class DrinkSize {
        <<enumeration>>
        SMALL
        MEDIUM
        LARGE
    }
    class SideType {
        <<enumeration>>
        AFGHAN_FRIES
        BOLANI
    }
    Orderable <|.. KababPlate
    Orderable <|.. Drink
    Orderable <|.. MainSide
    Order "1" o-- "0..*" Orderable
    KababPlate "1" o-- "0..*" ToppingSelection
    ToppingSelection --> ToppingOption
    ToppingOption --> ToppingCategory
    Drink --> DrinkSize
    MainSide --> SideType
    KababPlate --> PlateSize
    KababPlate --> KababType
    ConsoleMenu ..> Order
    ConsoleMenu ..> ReceiptWriter
    ReceiptWriter ..> Order
```
