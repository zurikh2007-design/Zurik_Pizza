# PIZZA-licious

A console-based Java point-of-sale application for a customizable pizza shop.

## Requirements
- Java 17 or newer
- No external libraries

## Run
Compile all Java files from the project root:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.pizzalicious.Program
```

On Windows PowerShell, compile with:

```powershell
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out com.pizzalicious.Program
```

Receipts are written to the `receipts` folder at the project root.

## Design overview
- `Product` is the abstract parent class.
- `Pizza`, `Drink`, and `GarlicKnots` are products.
- `Topping` represents a topping and its portion count.
- `OrderItem` associates a product with an order quantity.
- `Order` stores order items and calculates the total.
- `ReceiptManager` writes a receipt file.
- `UserInterface` handles console input and menus.

## Pricing notes
Pizza base and topping prices follow the supplied capstone price list. Regular toppings and sauces are included. Stuffed crust has no surcharge because the provided price list does not specify one. Drink flavors are entered by the user because the brief does not specify a flavor list.
