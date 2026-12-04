# Zurik's Pizza Store Diagram

```mermaid
flowchart TD
    A["PIZZA-licious"]

    A --> B["src"]
    A --> C["receipts"]

    B --> D["main"]
    D --> E["java"]
    E --> F["com.pizzalicious"]

    F --> G["Program.java"]
    F --> H["models"]
    F --> I["enums"]
    F --> J["ui"]
    F --> K["data"]

    H --> H1["Product.java"]
    H --> H2["Pizza.java"]
    H --> H3["Drink.java"]
    H --> H4["GarlicKnots.java"]
    H --> H5["Topping.java"]
    H --> H6["Order.java"]

    I --> I1["PizzaSize.java"]
    I --> I2["CrustType.java"]
    I --> I3["DrinkSize.java"]
    I --> I4["ToppingCategory.java"]

    J --> J1["UserInterface.java"]

    K --> K1["ReceiptManager.java"]