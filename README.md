![Alt text](C:\Users\zurit\pluralsight\capstones\deli-cious-bodega\logo.png)

A command-line point-of-sale app for a sandwich shop, written in Java. Customers build custom sandwiches, add chips and drinks, order from a signature menu, save favorite sandwiches, and check out with a saved receipt.

---

## Features

- **Build a sandwich**: choose a size (4", 8" or 12"), a bread, meats, cheeses, toppings and sauces, extra meat or cheese, and whether it's toasted
- **Size-based pricing**: ingredient prices change with the bread size you pick
- **Chips and drinks**: 15 chip options and 15 drinks, with drinks in small, medium or large
- **Signature menu**: preset combos loaded from `signatures.txt`
- **Favorites**: save a sandwich at checkout and reorder it from the Favorites Menu
- **Duplicate check**: a sandwich that's already a favorite isn't offered to save again
- **Live cart**: the cart shows every item with per-ingredient prices as you order
- **Receipts**: each completed order is saved as a timestamped `.txt` file with subtotal, 7% tax and total
- **Colored console UI**: ANSI 24-bit colors for headers, menus, warnings, errors and confirmations

---

## Requirements

- **Java 17 or newer.** The code uses text blocks, `instanceof` pattern matching and `Stream.toList()`.
- A terminal that supports ANSI 24-bit color (IntelliJ's run console, Windows Terminal, macOS Terminal and so on)

---

## Running the App

1. Open the project in IntelliJ, or any Java IDE.
2. Make sure a `receipts/` folder exists in the project root.
3. Make sure `signatures.txt` is in the project root.
4. Run `com.pluralsight.Program`.

`favorites.txt` is created automatically the first time a favorite is saved.

---

## How to Use

### Main Menu
![img.png](C:\Users\zurit\pluralsight\capstones\deli-cious-bodega\src\readme_screenshots\1.png)

### Place New Order
![img.png](C:\Users\zurit\pluralsight\capstones\deli-cious-bodega\src\readme_screenshots\2.png)

### Building a Sandwich
1. Pick a size: Small (4"), Medium (8") or Large (12").
2. Pick a bread. Enter `0` to cancel.
3. Pick meats, cheeses, toppings and sauces **one at a time**. Each option disappears once picked, and `0` moves to the next step.
4. Answer whether you want extra meat, extra cheese and toasting.

### Checkout
1. Review the order preview with subtotal, tax and total.
2. Choose **Proceed to payment**. A receipt is saved to `receipts/`.
3. For each sandwich that isn't already a favorite, you're asked whether to save it.

---

## Pricing

Prices scale with the **size step**: 4" = 1, 8" = 2, 12" = 3.

| Item | 4" | 8" | 12" |
|---|---|---|---|
| Bread | $5.50 | $7.00 | $8.50 |
| Meat (each) | $1.00 | $2.00 | $3.00 |
| Extra meat | $0.50 | $1.00 | $1.50 |
| Cheese (each) | $0.75 | $1.50 | $2.25 |
| Extra cheese | $0.30 | $0.60 | $0.90 |
| Toppings and sauces | Free | Free | Free |

| Drink Size | Price |
|---|---|
| Small | $2.00 |
| Medium | $2.50 |
| Large | $3.00 |

All chips cost **$1.50**. Tax is **7%**.

---

## Project Structure

```
com.pluralsight
├── Program.java                  # Entry point
├── UserInterface
│   ├── UserInterface.java        # Menus, input handling, cart display, checkout
│   └── Console.java              # Colored output helpers and command prompt
├── StoreProduct
│   ├── Product.java              # Abstract base class and shared ShoppingCart
│   ├── Sandwich.java             # Sandwich fields, pricing and build logic
│   ├── Chips.java                # Chips inventory
│   └── Drink.java                # Drinks inventory and size pricing
└── DeliDataManager
    ├── Ingredients.java          # Bread, meat, cheese, topping and sauce data
    └── ReceiptPrinter.java       # Receipts, favorites and signature file I/O
```

---

## Class Overview

### `Product` (abstract)
The base class for everything sold. It holds `id`, `name`, `calories`, `servingSize`, `priceTotal` and `cartQuantity`, plus the static `ShoppingCart` list. Each subclass must implement `pickProduct(Product item)`.

### `Sandwich`
Stores the bread size, bread, ingredient lists, extras and toasting.
- `getPriceTotal()` works out the price from the bread, meats, cheeses and extras at the current size.
- `pickProduct(Product item)` takes a sandwich holding the user's choices and returns a newly built copy. It's used for both new orders and favorites.

### `Ingredients`
Holds the menu's ingredients as constants, grouped into static lists for breads, meats, cheeses, regular toppings and sauces.
- `getPriceForSize()` prices an ingredient for a size step. Breads add $1.50 per step, and everything else multiplies by the step.
- `pickToppings()` moves a choice into the picked list as a copy and renumbers the remaining options.
- `pickProduct()` returns a copy of an ingredient.

### `Chips` / `Drink`
Inventory lists. `pickProduct()` adds an item to the cart or increases its quantity. `Drink.getPriceForSize()` sets the cup size and price.

### `ReceiptPrinter`
Handles all file input and output:
- `saveReceipt()` writes a timestamped receipt to `receipts/`.
- `saveFavorites()` adds a sandwich to `favorites.txt`.
- `loadFavorites()` reads `favorites.txt` into `Sandwich` objects.
- `loadSignatures()` reads `signatures.txt` into named `Sandwich` objects.

### `Console`
Static helpers for styled output (`PAGE_HEADER`, `INSTRUCT`, `MENU_LISTING`, `CONFIRM`, `WARN`, `ERROR`), the ASCII title logo, and `ENTER_YOUR_COMMAND()`, which reads numeric input.

### `UserInterface`
Runs the menus. Input is validated by `inputValidityChecker`, which has two versions: one checks a number range, and the other matches a number to a product ID.

---

## Data Files

Fields are separated by pipes (`|`), and lists within a field are separated by commas. Empty lists are left blank.

### `favorites.txt`
```
size|bread|meats|cheeses|toppings|sauces|extraMeat|extraCheese|toasted|price
```
Example:
```
8|White Bread|Ham,Bacon|American|Lettuce,Tomatoes|Mayo|true|false|true|12.50
```

### `signatures.txt`
```
name|size|bread|meats|cheeses|toppings|sauces|extraMeat|extraCheese|toasted
```
Example:
```
American Boy|8|White Bread|Ham,Bacon|American|Lettuce,Peppers,Tomatoes,Pickles|Mayo|true|true|false
```

Ingredient names must exactly match the names in `Ingredients.java`. A line with an unknown bread is skipped.

### Receipts (`receipts/yyyyMMdd-HHmmss.txt`)
```
8" White Bread, Ham, Bacon, American, Lettuce, Mayo, Extra Meat  $12.50
2x Medium Coca-Cola  $5.00
1x Lay's Classic  $1.50

SUBTOTAL: $19.00
TAX:      $1.33
TOTAL:    $20.33
```

---

## Signature Sandwiches
![img](C:\Users\zurit\pluralsight\capstones\deli-cious-bodega\src\readme_screenshots\3.png)