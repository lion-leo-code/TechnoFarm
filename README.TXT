# 🛒 TechnoFarm

### A Java-Based Multi-Section Supermarket, Furniture & Restaurant Management System

> **TechnoFarm is a menu-driven Java application that simulates an integrated shopping and dining environment, combining grocery shopping, furniture and kitchen products, restaurant ordering, administrative menu management, persistent text-file storage, and automated billing into a single application.**

---

## 📌 Overview

**TechnoFarm** is a Java-based retail and restaurant management simulation designed to model the functionality of a small-scale integrated commercial platform.

The application combines multiple business domains into one system:

* 🛒 Grocery shopping
* 🛋️ Furniture shopping
* 🍳 Kitchen appliances and utensils
* 👕 Clothing-store redirection
* 🍽️ Multi-cuisine restaurant ordering
* 🔐 Administrator authentication
* ✏️ Menu-item editing
* 🗑️ Menu-item deletion
* 📁 File-based menu storage
* 🧾 Automated billing
* 💰 GST calculation
* 🖥️ Graphical bill display
* 🖨️ Bill export to a text file

The project demonstrates how a traditional console-based Java program can be extended beyond simple input/output into a relatively complete transactional application.

Rather than maintaining a single flat menu, TechnoFarm uses a **hierarchical navigation structure**.

For example:

```text
TECHNOFARM
│
├── Groceries
│   ├── Frozen
│   │   ├── Cold Cut Meats
│   │   └── Dairy
│   │
│   ├── Grains
│   │   ├── Pulses
│   │   ├── Rice
│   │   └── Other Grains
│   │
│   ├── Sauces
│   ├── Powders / Mixes
│   ├── Miscellaneous
│   └── Vegetables & Fruits
│
├── Furniture + Kitchen
│   ├── Sofas
│   ├── Chairs / Recliners
│   ├── Tables / Beds
│   └── Kitchen
│       ├── Appliances
│       ├── Slabs / Cupboards
│       └── Utensils
│
├── Clothing
│
├── Restaurant
│   ├── Starters
│   │   ├── Vegetarian
│   │   └── Non-Vegetarian
│   │
│   ├── Main Course
│   │   ├── Indian Vegetarian
│   │   ├── Indian Non-Vegetarian
│   │   └── Chinese
│   │
│   └── Desserts
│
└── Admin
    ├── Edit Menu Items
    └── Delete Menu Items
```

This hierarchical structure allows the application to simulate the navigation patterns found in real-world retail and food-ordering systems.

---

# 🎯 Objectives

The primary objective of TechnoFarm is to develop an interactive Java application capable of managing a simulated shopping and dining experience.

The project focuses on demonstrating:

1. **Menu-driven programming**
2. **Nested decision-making**
3. **Arrays and multidimensional arrays**
4. **Loops and conditional logic**
5. **File handling**
6. **Exception handling**
7. **Basic authentication**
8. **Transaction calculation**
9. **GST computation**
10. **Data persistence**
11. **Graphical user interface development**
12. **Modular method-based programming**
13. **State management**
14. **User input validation**
15. **Integration of console and GUI interfaces**

---

# 🧠 Core Design Philosophy

The fundamental design of TechnoFarm is based on a simple transactional flow:

```text
USER
  ↓
SELECT CATEGORY
  ↓
SELECT SUBCATEGORY
  ↓
SELECT ITEM
  ↓
ENTER QUANTITY
  ↓
CALCULATE LINE AMOUNT
  ↓
ADD TO TRANSACTION
  ↓
CONTINUE SHOPPING
  ↓
CHECKOUT
  ↓
GENERATE BILL
  ↓
CALCULATE GST
  ↓
DISPLAY / SAVE BILL
```

The program maintains the state of the current transaction while the user navigates through different sections.

This means that a user can, for example:

```text
Buy groceries
      ↓
Buy furniture
      ↓
Order restaurant food
      ↓
Return to the main menu
      ↓
Continue shopping
      ↓
Checkout
```

The application accumulates the relevant transaction values until checkout is explicitly requested.

---

# 🏗️ System Architecture

TechnoFarm follows a primarily **procedural / method-oriented architecture** inside a single Java class.

The core architecture can be represented as:

```text
                         ┌───────────────────┐
                         │       USER        │
                         └─────────┬─────────┘
                                   │
                                   ▼
                         ┌───────────────────┐
                         │   MAIN MENU       │
                         └─────────┬─────────┘
                                   │
              ┌────────────────────┼────────────────────┐
              │                    │                    │
              ▼                    ▼                    ▼
        ┌───────────┐       ┌──────────────┐      ┌────────────┐
        │ Groceries │       │ Furniture /  │      │ Restaurant │
        │           │       │ Kitchen      │      │            │
        └─────┬─────┘       └──────┬───────┘      └─────┬──────┘
              │                    │                    │
              ▼                    ▼                    ▼
        Menu Selection       Product Selection      Food Selection
              │                    │                    │
              └────────────────────┼────────────────────┘
                                   │
                                   ▼
                           Transaction State
                                   │
                                   ▼
                              CHECKOUT
                                   │
                                   ▼
                           BILL GENERATION
                                   │
                       ┌───────────┴───────────┐
                       ▼                       ▼
                 Swing Window              BILL.txt
```

---

# 🧩 Main Components

The program can be logically divided into the following components.

## 1. Menu Database

The menu data is represented using Java two-dimensional arrays.

Example:

```java
String[][] MENU_FROZEN_MEATS = {
    {"1", "Chicken - 200gm", "200"},
    {"2", "Fish - 200gm", "250"},
    {"3", "Lamb - 200gm", "300"}
};
```

Each row represents an item.

The three columns represent:

```text
[0] → Serial Number
[1] → Item Name
[2] → Price
```

This structure is repeated for different categories such as groceries, furniture, kitchen products, starters, main courses, Chinese food, and desserts.

---

# 🗃️ Menu Data Model

The application uses multiple independent `String[][]` arrays rather than a database.

Examples include:

```text
MENU_FROZEN_MEATS
MENU_FROZEN_DAIRY
MENU_GRAINS_PULSES
MENU_GRAINS_RICE
MENU_GRAINS_OTHERS
MENU_SAUCES_MAIN
MENU_SAUCES_OTHERS
MENU_POWDERS
MENU_MISC_MAIN
MENU_MISC_DRINKS
MENU_SOFAS
MENU_RECLINER_MATERIAL
MENU_KITCHEN_APPLIANCES
MENU_KITCHEN_UTENSILS
MENU_VEG_STARTERS
MENU_NONVEG_STARTERS
MENU_VEG_MAINS
MENU_ROTI
MENU_NONVEG_MAINS
MENU_CHINESE
MENU_DESSERTS
```

This provides a clear separation between product categories.

---

# 🛒 Grocery Module

The grocery module is one of the largest sections of the program.

The user begins with:

```text
GROCERIES

1. FROZEN
2. GRAINS
3. SAUCES
4. POWDERS/MIXES
5. MISCELLANEOUS
6. VEGETABLES & FRUITS
0. EXIT
```

The module then branches into additional subcategories.

For example:

```text
FROZEN
├── Cold Cut Meats
└── Dairy
```

and:

```text
GRAINS
├── Pulses
├── Rice
└── Other Grains
```

This creates a **multi-level menu tree**.

---

# 🌳 Hierarchical Menu Logic

The menu system can be thought of as a tree data structure, even though the implementation does not explicitly create tree nodes.

Conceptually:

```text
                    GROCERIES
                        │
       ┌────────────────┼─────────────────┐
       │                │                 │
    FROZEN            GRAINS           SAUCES
       │                │
   ┌───┴───┐       ┌────┼────┐
   │       │       │    │    │
 Meat    Dairy   Pulses Rice Others
```

The program implements this hierarchy using nested:

* `switch` statements
* `if / else` conditions
* `while` loops
* user input variables

This provides a straightforward way to represent nested categories in a console application.

---

# 🛋️ Furniture & Kitchen Module

The furniture section contains:

```text
1. Sofas
2. Chairs / Recliners
3. Tables / Beds
4. Kitchen
```

The sofa module retrieves prices from:

```java
MENU_SOFAS
```

while recliners use a more interesting pricing model.

---

# 🪑 Recliner Pricing Algorithm

Recliners are modeled using **two-dimensional pricing**.

The user first chooses a material:

```text
1 → Felt
2 → Leather
```

The program then asks for a colour.

The price is retrieved using:

```java
RECLINER_PRICES[materialIndex][colorIndex]
```

The price matrix is:

```text
              Brown   Dark Blue   Olive Green

Felt          15000     17000        20000
Leather       20000     23000        25000
```

This is effectively a lookup-table algorithm.

Mathematically:

```text
Price = P[material][colour]
```

where:

* `material` identifies the row
* `colour` identifies the column

This avoids needing a separate conditional statement for every material-colour combination.

---

# 🍳 Kitchen Module

The kitchen section contains:

```text
1. Appliances
2. Slabs / Cupboards
3. Utensils
```

Appliances include products such as:

* Blender
* Dishwasher
* Chimney
* Water Purifier
* Roomba

The application calculates the line total using:

```text
Line Amount = Unit Price × Quantity
```

For example:

```text
Blender
Price = ₹2000
Quantity = 2

Line Amount
= 2000 × 2
= ₹4000
```

---

# 🍽️ Restaurant Module

TechnoFarm also incorporates a multi-cuisine restaurant.

The restaurant is divided into:

```text
RESTAURANT
│
├── Starters
│   ├── Vegetarian
│   └── Non-Vegetarian
│
├── Main Course
│   ├── Indian Vegetarian
│   ├── Indian Non-Vegetarian
│   └── Chinese
│
└── Desserts
```

The program stores restaurant purchases separately from supermarket purchases.

Restaurant totals are divided into:

```text
tamt
tamt1
tamt2
```

representing the relevant restaurant categories.

---

# 🥗 Starter Ordering

The starter system asks the user whether they want:

```text
VS → Vegetarian Starters

NVS → Non-Vegetarian Starters
```

The selected item and quantity are then stored in dedicated arrays:

```java
vegstarters
nonvegstarters
```

The corresponding counters are:

```java
vegCount
nonvegCount
```

This allows the program to retain the individual restaurant items for later bill generation.

---

# 🍛 Main Course Logic

The main course provides three choices:

```text
V  → Indian Vegetarian
NV → Indian Non-Vegetarian
C  → Chinese
```

Indian vegetarian dishes have an additional submenu for roti choices.

This produces a deeper hierarchy:

```text
Main Course
    │
    └── Vegetarian
          │
          ├── Main Dish
          │
          └── Roti
                │
                ├── Plain Roti
                ├── Butter Roti
                ├── Stuffed Roti
                ├── Plain Naan
                ├── Garlic Naan
                ├── Cheese Naan
                ├── Lachha Paratha
                └── Pudina Paratha
```

The program handles the special roti case separately from the standard main-course item selection.

---

# 🍰 Dessert Module

Desserts are stored in:

```java
String[] desserts
```

with:

```java
int dessertCount
```

tracking the number of purchased dessert entries.

The dessert amount is calculated as:

```text
Dessert Amount = Quantity × Price
```

and accumulated into:

```java
tamt2
```

The implementation also preserves the selected dessert information so that it can later be included in the generated bill.

---

# 🧾 Transaction Management

The application maintains transaction state using instance variables.

Important state variables include:

```java
double total;
boolean OpenRestaurant;
boolean OpenShop;
boolean checkoutRequested;
boolean isAdmin;
```

The application also maintains arrays for purchased items and counters tracking the number of stored entries.

---

# 💰 Billing Algorithm

For shop purchases, every item follows this basic algorithm:

```text
1. Select item
2. Retrieve price
3. Enter quantity
4. Calculate quantity × price
5. Add result to total
6. Store item information
```

Formally:

```text
Lᵢ = Qᵢ × Pᵢ
```

where:

* `Lᵢ` = line amount
* `Qᵢ` = quantity
* `Pᵢ` = unit price

The overall shop subtotal is:

```text
Shop Subtotal = Σ Lᵢ
```

The implementation updates the global `total` whenever an item is purchased.

---

# 🧮 GST Calculation

The billing system calculates GST separately for supermarket and restaurant purchases.

## Supermarket GST

The supermarket uses:

```text
GST = 18% of subtotal
```

Therefore:

```text
GST = round(0.18 × subtotal)
```

and:

```text
Final Amount = subtotal + GST
```

The implementation calculates the GST using `Math.round()`.

---

## Restaurant GST

Restaurant purchases use:

```text
GST = 12% of restaurant subtotal
```

Therefore:

```text
Restaurant Total
    ↓
GST = round(0.12 × subtotal)
    ↓
Amount Payable = subtotal + GST
```

The implementation calculates the restaurant subtotal as:

```java
double tot = tamt + tamt1 + tamt2;
```

and then calculates the 12% GST.

---

# 🧾 Combined Billing

A major feature of TechnoFarm is that supermarket and restaurant purchases can coexist in the same transaction.

The bill generator checks:

```text
Did the customer buy shop items?
        │
        ├── YES → Generate supermarket bill
        │
        └── NO
             
Did the customer order restaurant food?
        │
        ├── YES → Generate restaurant bill
        │
        └── NO → Display browsing message
```

This is controlled through:

```java
OpenShop
OpenRestaurant
```

These flags are updated only when the relevant section has actually been used for a purchase.

---

# 📦 Cart Storage

Shop purchases are stored using fixed-size arrays:

```java
String[] shopItems = new String[2000];
String[] shopSections = new String[2000];
```

The variable:

```java
shopCount
```

tracks how many entries have been stored.

Each purchased item contains:

```text
Item Name
+
Quantity
+
Calculated Amount
```

while the corresponding section is stored separately.

This enables the billing system to group products by category.

---

# 📑 Section-Based Bill Generation

When generating the supermarket bill, the program traverses the stored shopping entries sequentially.

It maintains:

```java
String currentSection
```

The algorithm is approximately:

```text
currentSection = ""

FOR each purchased item:
    obtain item's section

    IF section != currentSection:
        print section heading
        currentSection = section

    print item
```

This allows a bill such as:

```text
Groceries - Frozen - Meats:
Chicken - 200gm x2    Rs. 400

Groceries - Grains - Rice:
Basmati Rice - 500gm x3    Rs. 150

Kitchen - Appliances:
Blender x1    Rs. 2000
```

The actual implementation performs this grouping during bill construction.

---

# 🔐 Administrator System

TechnoFarm contains a separate administrator mode.

At startup, the user is asked:

```text
Are you an admin? (Y/N)
```

If the user chooses `Y`, an administrator code is requested.

Only if the entered code matches the stored administrator credential is:

```java
isAdmin = true;
```

The admin menu then becomes accessible.

The normal user does not receive access to the admin menu.

---

# ⚠️ Administrative Security Note

The current implementation stores the administrator code directly inside the source code.

This is appropriate for a school-level simulation but **not appropriate for production authentication**.

A production system should use:

* Password hashing
* Secure credential storage
* Environment variables
* Role-based access control
* Session management
* Audit logging

The current implementation is therefore best understood as an **educational authentication simulation** rather than a secure production authentication system.

---

# ✏️ Admin Menu Editing

Administrators can select:

```text
1 → Edit Menu Items
2 → Delete Menu Items
0 → Exit
```

The edit system supports all major menu categories.

The administrator selects:

```text
Menu
 ↓
Item
 ↓
New Name
 ↓
New Price
```

The user can also press Enter to retain an existing value.

The program uses:

```java
Integer.parseInt()
```

to convert the new price from a string into an integer.

If conversion fails, the original price is retained.

The updated array is then written back to the corresponding menu file.

---

# 🗑️ Menu Deletion Algorithm

Deleting a menu item does not physically remove an array slot.

Instead, the selected element is set to:

```java
null
```

Conceptually:

```text
Before:

[Item A]
[Item B]
[Item C]
[Item D]

Delete Item B

After:

[Item A]
[null]
[Item C]
[Item D]
```

The modified menu is then written to its associated file.

The program explicitly asks the administrator to confirm the deletion before performing the operation.

---

# 📁 File Handling

TechnoFarm uses Java file I/O to create, read, and modify menu files.

The application uses:

```java
FileWriter
PrintWriter
FileReader
BufferedReader
```

This creates a simple persistent storage layer without requiring a database.

---

# 💾 Menu Persistence

At startup, the program calls:

```java
exportAllMenus();
```

This writes the in-memory menu arrays into `.txt` files.

Examples include:

```text
MENU_FROZEN_MEATS.txt
MENU_FROZEN_DAIRY.txt
MENU_GRAINS_PULSES.txt
MENU_GRAINS_RICE.txt
MENU_SOFAS.txt
MENU_KITCHEN_APPLIANCES.txt
MENU_KITCHEN_UTENSILS.txt
MENU_VEG_STARTERS.txt
MENU_NONVEG_STARTERS.txt
MENU_VEG_MAINS.txt
MENU_ROTI.txt
MENU_NONVEG_MAINS.txt
MENU_CHINESE.txt
MENU_DESSERTS.txt
```

This provides a basic form of persistence between operations.

---

# 📖 Reading Menu Files

The method:

```java
readMenuFromFile(String filename)
```

uses a `BufferedReader` to read the file line-by-line.

Conceptually:

```text
Open file
   ↓
Read first line
   ↓
Print line
   ↓
Read next line
   ↓
Repeat until EOF
   ↓
Close file
```

The implementation uses:

```java
while ((line = br.readLine()) != null)
```

which provides a standard sequential file-reading algorithm.

---

# ✍️ Writing Menu Files

Menu data is serialized into text using:

```java
writeMenuToFile()
```

Each row is converted into a formatted text line.

Conceptually:

```text
Array
 ↓
Iterate through rows
 ↓
Extract serial number
 ↓
Extract item name
 ↓
Extract price
 ↓
Write formatted line
 ↓
Repeat
```

The implementation stops at the first `null` entry, allowing deletion to effectively remove that entry and everything after it from the written menu representation.

---

# 🧾 Bill File Generation

The generated bill can also be saved as:

```text
BILL.txt
```

The method:

```java
writeBillToFile()
```

creates a `PrintWriter`, writes the complete bill content, flushes the stream, and closes the writer.

---

# 🖥️ Graphical Bill Interface

Although most of TechnoFarm operates through the console, the final bill is presented through a Java Swing window.

The application creates:

```java
JFrame
JPanel
JTextArea
JScrollPane
JButton
JDialog
JOptionPane
```

The bill is displayed inside a `JTextArea` using a monospaced font.

This creates a hybrid architecture:

```text
Console Interface
       ↓
Shopping / Ordering
       ↓
Checkout
       ↓
Swing GUI
       ↓
Bill
```

The Swing bill window is created with a dedicated frame and scrollable text area.

---

# 🖨️ Bill "Printing"

The application includes a **Print Bill** button.

The current implementation treats printing as a bill-export operation rather than directly communicating with a physical printer.

When clicked:

```text
Print Bill
   ↓
Display "Printing..."
   ↓
Generate BILL.txt
   ↓
Close dialog
   ↓
Display confirmation
```

The bill is therefore persisted to:

```text
BILL.txt
```

and the user receives a confirmation dialog.

---

# ⏳ Realistic Loading Animation

The program includes a small loading animation:

```text
Loading.
Loading..
Loading...
```

This is implemented through:

```java
Thread.sleep()
```

with several short delays.

The method:

```java
realisticDelay()
```

introduces:

```text
250 ms
+
100 ms
+
120 ms
```

of delay while displaying the animation.

Although this does not perform computational work, it is used to make the console interaction feel more like a commercial application.

---

# 🔄 Main Program Flow

The main execution sequence is:

```text
main()
  ↓
Create TechnoFarm object
  ↓
run()
  ↓
Display opening screen
  ↓
Check admin access
  ↓
Export menu files
  ↓
Display main menu
  ↓
User selects category
  ↓
Navigate category hierarchy
  ↓
Purchase / order items
  ↓
Return to main menu
  ↓
Checkout
  ↓
Generate bill
  ↓
Display bill
```

The `main()` method creates a `TechnoFarm` instance and invokes `run()`.

---

# 🔁 Main Menu Loop

The primary application loop uses:

```java
while (true)
```

and continues until the user selects:

```text
9 → Proceed to check-out
```

The program handles invalid numeric input using:

```java
InputMismatchException
```

and clears the invalid input before continuing.

This prevents non-numeric input at the main menu from immediately terminating the program.

---

# 🧮 Price Lookup Algorithm

A reusable helper method is used to retrieve item prices:

```java
getPriceFromMenu(String[][] menu, int choice)
```

The algorithm performs several validation steps:

```text
1. Check whether choice is within range
2. Check whether selected row exists
3. Check whether price exists
4. Parse price as integer
5. Return price
6. Return -1 if any validation fails
```

Conceptually:

```text
Input:
menu + choice

       ↓

Is choice valid?
       │
   ┌───┴───┐
  NO      YES
   │        │
 -1      Is item valid?
            │
        ┌───┴───┐
       NO      YES
        │        │
       -1    Parse price
                  │
                  ▼
               Return
```

The implementation uses `-1` as a sentinel value for an invalid or unavailable price.

---

# 🛡️ Input Validation

TechnoFarm contains several layers of input validation.

Examples include:

### Main Menu

Invalid numeric input is caught using:

```java
InputMismatchException
```

### Menu Selection

The selected index is validated before accessing the array.

### Price Retrieval

Invalid or malformed prices result in:

```text
-1
```

### Administrator Editing

Invalid price input is caught using exception handling.

### Deletion

Invalid item numbers are rejected before modification.

This helps prevent common runtime errors such as invalid array indexing.

---

# 🧠 State Management

The application uses Boolean flags to track major transaction states.

## `isAdmin`

Determines whether the current user has administrator privileges.

## `OpenShop`

Indicates whether a supermarket purchase has actually been made.

## `OpenRestaurant`

Indicates whether the restaurant section has been accessed for the transaction.

## `checkoutRequested`

Indicates whether the user explicitly selected checkout.

These variables influence the final billing process.

---

# 📊 Data Structures Used

The project primarily uses arrays.

## 1D Arrays

Used for storing purchased restaurant and shop items.

Examples:

```java
String[] vegstarters
String[] nonvegstarters
String[] desserts
String[] chinesemains
String[] shopItems
String[] shopSections
```

## 2D Arrays

Used for menu databases.

Example:

```java
String[][] MENU_FROZEN_MEATS
```

## 2D Integer Array

Used for the recliner pricing matrix:

```java
int[][] RECLINER_PRICES
```

This makes the project a practical demonstration of both one-dimensional and multidimensional arrays.

---

# 📐 Algorithmic Complexity

Because most menu structures are represented as arrays, the computational complexity of common operations can be understood relatively simply.

## Price Lookup

`getPriceFromMenu()` directly indexes the selected row:

```text
menu[choice - 1]
```

Therefore:

```text
Time Complexity: O(1)
```

assuming the choice is already known.

---

## Menu Display

Displaying an entire menu requires iterating through all entries:

```text
Time Complexity: O(n)
```

where `n` is the number of menu entries.

---

## Bill Generation

The supermarket bill iterates through every stored shop item:

```text
Time Complexity: O(n)
```

where `n` is the number of purchased shop entries.

Restaurant bill generation similarly iterates through stored restaurant entries.

---

## File Reading

Reading a menu file is:

```text
O(n)
```

with respect to the number of lines in the file.

---

# 🧱 Memory Management

The program uses fixed-size arrays.

For example:

```java
String[] shopItems = new String[2000];
```

and:

```java
String[] vegstarters = new String[500];
```

This provides predictable memory allocation but also imposes a maximum capacity.

For example:

```text
Maximum shop entries = 2000
Maximum starter entries = 500
Maximum dessert entries = 500
```

The `addShopItem()` method checks the available capacity before adding a new item.

---

# 🧩 Object-Oriented Concepts

Although the project is primarily procedural in its organization, it still demonstrates important Java object-oriented concepts.

## Class

The entire application is encapsulated inside:

```java
public class TechnoFarm
```

## Objects

The application is instantiated using:

```java
new TechnoFarm()
```

## Instance Variables

Transaction state and menus are maintained as instance variables.

## Methods

Individual operations are separated into methods such as:

```text
run()
displayOpeningScreen()
checkAdminAccess()
adminMenu()
editMenuItems()
deleteMenuItems()
readMenuFromFile()
writeMenuToFile()
writeBillToFile()
showBillInFrame()
getPriceFromMenu()
realisticDelay()
addShopItem()
```

This makes the large program easier to organize and understand.

---

# 🔌 Imported Java Libraries

The application imports:

```java
java.util.*
java.io.*
javax.swing.*
java.awt.*
java.awt.event.*
```

These packages provide the main functionality required by the application.

### `java.util`

Used for:

* Scanner
* InputMismatchException
* Utility functionality

### `java.io`

Used for:

* FileReader
* FileWriter
* BufferedReader
* PrintWriter
* IOException

### `javax.swing`

Used for:

* JFrame
* JPanel
* JTextArea
* JButton
* JScrollPane
* JDialog
* JOptionPane

### `java.awt`

Used for:

* BorderLayout
* Font
* GUI layout and visual components

### `java.awt.event`

Used for:

* ActionListener
* Button event handling

---

# 🧭 Navigation Model

TechnoFarm uses a combination of:

```text
switch
+
if / else
+
while
+
break
+
continue
```

to implement navigation.

This produces a state-machine-like interaction pattern.

For example:

```text
MAIN MENU
   │
   ├── 1 → GROCERIES
   │        │
   │        ├── FROZEN
   │        ├── GRAINS
   │        ├── SAUCES
   │        └── ...
   │
   ├── 2 → FURNITURE
   │
   ├── 3 → CLOTHING
   │
   ├── 4 → RESTAURANT
   │
   ├── 5 → ADMIN
   │
   └── 9 → CHECKOUT
```

Each submenu can return to its parent menu using `break`, `continue`, or the relevant Boolean-controlled loop.

---

# 🧪 Error Handling

The application uses exception handling for operations that can fail.

Examples include:

```java
try {
    floor = sc.nextInt();
}
catch (InputMismatchException e) {
    ...
}
```

and:

```java
try {
    int newPrice = Integer.parseInt(newPriceStr);
}
catch (Exception e) {
    ...
}
```

File operations also catch:

```java
IOException
```

This prevents common input and file-related errors from immediately terminating the application.

---

# 🔄 Transaction Example

Consider a customer purchasing:

```text
2 × Chicken - 200gm
1 × Basmati Rice - 500gm
1 × Blender
```

The program calculates:

```text
Chicken:
2 × ₹200 = ₹400

Rice:
1 × ₹50 = ₹50

Blender:
1 × ₹2000 = ₹2000
```

Subtotal:

```text
₹400 + ₹50 + ₹2000
= ₹2450
```

GST:

```text
18% × ₹2450
= ₹441
```

Total:

```text
₹2450 + ₹441
= ₹2891
```

The transaction is then represented in the bill.

---

# 🍽️ Restaurant Example

Suppose the customer orders:

```text
2 × Paneer Tikka
1 × Schezwan Fried Rice
2 × Chocolate Ice-Cream
```

The program calculates individual line amounts and maintains separate category totals.

Conceptually:

```text
Starters
   ↓
tamt

Main Course
   ↓
tamt1

Desserts
   ↓
tamt2
```

The restaurant subtotal is then:

```text
Restaurant Subtotal
= tamt + tamt1 + tamt2
```

followed by:

```text
GST = 12% × Restaurant Subtotal
```

and:

```text
Final Restaurant Amount
= Subtotal + GST
```

---

# 🧾 Bill Architecture

The final bill is generated using a:

```java
StringBuilder
```

This is an appropriate choice for progressively constructing a large formatted string.

Instead of repeatedly creating immutable `String` objects, the program appends information to:

```java
StringBuilder billContent
```

The structure is approximately:

```text
Bill Header
    ↓
Shop Section
    ↓
Shop Items
    ↓
Shop GST
    ↓
Restaurant Section
    ↓
Restaurant Items
    ↓
Restaurant GST
    ↓
Closing Message
```

The completed `StringBuilder` is then converted to a string and displayed in the GUI.

---

# 🎨 Hybrid User Interface

TechnoFarm demonstrates an interesting combination of two interface paradigms.

### Console

Used for:

* Main navigation
* Product selection
* Quantity entry
* Administrator operations
* Restaurant ordering

### GUI

Used for:

* Final bill display
* Scrollable bill viewing
* Print/save interaction
* Confirmation dialogs

This makes the application a **hybrid console-GUI system**.

---

# 🧠 Why This Architecture Works

For a school-level Java application, the architecture has several practical advantages.

### Simple

The program can be understood using core Java concepts.

### Deterministic

Every menu choice leads to a predictable branch.

### Modular

Repeated functionality is moved into helper methods.

### Persistent

Menu modifications can be written to files.

### Extensible

Additional categories can be added as new arrays and menu branches.

### Demonstrative

The project covers a broad range of Java programming concepts in one application.

---

# 🚧 Current Limitations

The current implementation also has several architectural limitations.

## 1. Single-Class Architecture

Almost the entire application is contained within one class.

A larger production application would benefit from separating:

```text
Product
Cart
Restaurant
Admin
Billing
FileManager
UI
```

into independent classes.

---

## 2. Fixed-Size Arrays

The program relies on fixed-size arrays.

This imposes hard limits on the number of stored items.

A better approach would be:

```java
ArrayList
```

or a database-backed collection.

---

## 3. No Database

Menu data is stored using arrays and text files.

A production application would typically use:

```text
MySQL
PostgreSQL
SQLite
MongoDB
```

or another persistent data store.

---

## 4. Plain-Text Authentication

The administrator credential is stored directly in the Java source.

This is not secure for a production system.

---

## 5. Limited Input Validation

Some submenu inputs rely primarily on integer input and could be strengthened with more comprehensive validation.

---

## 6. File Naming Consistency

Some menu filenames in the implementation contain spaces before `.txt`, such as:

```text
MENU_GRAINS_OTHERS. txt
```

and:

```text
MENU_SAUCES_OTHERS. txt
```

This is functional only when the same filename is consistently used, but standardizing file names would make the system more maintainable.

---

## 7. No Inventory Management

The application simulates availability but does not maintain a real inventory quantity for every product.

A future version could track:

```text
Product
├── Price
├── Stock
├── Category
├── SKU
└── Availability
```

---

# 🔮 Future Improvements

TechnoFarm can be significantly expanded.

## 🗄️ Database Integration

Replace text files with a relational database.

Potential schema:

```text
PRODUCT
-------
product_id
name
category
subcategory
price
stock
availability
```

```text
ORDER
-----
order_id
customer_id
timestamp
subtotal
tax
total
```

```text
ORDER_ITEM
----------
order_id
product_id
quantity
unit_price
line_total
```

---

## 🛒 Proper Cart System

Instead of fixed arrays, create a dedicated:

```java
Cart
```

class.

For example:

```text
Cart
 ├── addItem()
 ├── removeItem()
 ├── updateQuantity()
 ├── getSubtotal()
 ├── calculateTax()
 └── generateBill()
```

---

## 👤 Customer Accounts

A future version could support:

```text
Register
Login
Profile
Order History
Saved Addresses
Previous Bills
```

---

## 📦 Inventory Management

Administrators could modify:

```text
Price
Stock
Availability
Category
Product Name
```

and the system could automatically prevent purchases exceeding available stock.

---

## 🖥️ Complete GUI

The current application uses console interaction for most operations and Swing primarily for billing.

A future version could migrate the complete interface to:

```text
Java Swing
```

or:

```text
JavaFX
```

creating a fully graphical shopping environment.

---

## 💳 Payment Simulation

A payment module could be introduced:

```text
Checkout
   ↓
Select Payment Method
   ↓
Cash / Card / UPI
   ↓
Payment Verification
   ↓
Transaction Complete
   ↓
Receipt
```

---

## 📊 Analytics Dashboard

An administrative dashboard could display:

```text
Total Sales
Top Products
Restaurant Revenue
Grocery Revenue
Average Order Value
GST Collected
Inventory Levels
```

---

# 🧪 Testing Strategy

A mature version of TechnoFarm should be tested at several levels.

## Functional Tests

Verify:

* Menu navigation
* Product selection
* Quantity calculations
* GST calculation
* Checkout
* Bill generation

## Validation Tests

Test:

* Invalid menu numbers
* Negative quantities
* Invalid administrator codes
* Invalid prices
* Missing files
* Empty menus

## File Tests

Verify:

* Menu creation
* Menu reading
* Menu modification
* Menu deletion
* Bill generation

## GUI Tests

Verify:

* Bill window opens
* Text renders correctly
* Scrollbar works
* Print button works
* Confirmation dialog appears

---

# 🧠 Key Algorithms Summary

| Feature          | Algorithm / Technique            | Complexity |
| ---------------- | -------------------------------- | ---------: |
| Price lookup     | Direct array indexing            |       O(1) |
| Menu display     | Sequential traversal             |       O(n) |
| File reading     | Sequential line reading          |       O(n) |
| Menu writing     | Sequential array traversal       |       O(n) |
| Bill generation  | Sequential transaction traversal |       O(n) |
| GST calculation  | Arithmetic calculation           |       O(1) |
| Recliner pricing | 2D array lookup                  |       O(1) |
| Input validation | Conditional checks               |       O(1) |

---

# 📚 Java Concepts Demonstrated

TechnoFarm demonstrates a broad range of fundamental Java concepts.

### Variables

Used for maintaining application state and transaction values.

### Primitive Data Types

Examples:

```text
int
double
boolean
```

### Strings

Used heavily for:

* Product names
* Menu information
* User input
* File contents
* Bill generation

### Arrays

Used for product databases and transaction storage.

### Two-Dimensional Arrays

Used to represent structured menu data.

### Loops

Used for:

* Main menu repetition
* Submenu navigation
* Menu traversal
* File reading
* Bill generation

### Conditional Statements

Used for:

* Validation
* Authentication
* Category selection
* GST processing
* Transaction state

### Switch Statements

Used heavily for hierarchical menu navigation.

### Exception Handling

Used for:

* Invalid input
* Invalid prices
* File errors

### File I/O

Used for persistent menu storage and bill generation.

### GUI Programming

Implemented through Java Swing.

### Event Handling

Implemented using `ActionListener`.

---

# 🏆 Project Significance

TechnoFarm demonstrates how multiple programming concepts can be integrated into one application rather than implemented as isolated exercises.

The project combines:

```text
Data Structures
      +
Control Flow
      +
File Handling
      +
Exception Handling
      +
Authentication
      +
Transaction Processing
      +
GUI Programming
      +
Business Logic
```

This makes it substantially more representative of a real software system than a collection of independent Java programs.

---

# 🎓 Educational Value

From an academic perspective, TechnoFarm provides practical implementation of:

* Arrays
* 2D arrays
* Methods
* Classes
* Objects
* Loops
* Switch statements
* Conditional statements
* Exception handling
* File handling
* GUI programming
* Event-driven programming
* Basic authentication
* Transaction processing

It also demonstrates an important software-engineering concept:

> **Complex applications can be constructed by decomposing a large problem into smaller logical operations.**

For example, instead of having one enormous block of code responsible for everything, the application delegates tasks such as:

```text
Reading files
Writing files
Calculating prices
Adding items
Editing menus
Deleting menus
Generating bills
Displaying the GUI
```

to separate methods.

---

# 🔬 Technical Architecture at a Glance

```text
                 ┌─────────────────────────┐
                 │       TechnoFarm        │
                 └────────────┬────────────┘
                              │
             ┌────────────────┼────────────────┐
             │                │                │
             ▼                ▼                ▼
       Menu System       Transaction       Admin System
             │             System              │
             │                │                │
      ┌──────┴──────┐        │          ┌─────┴─────┐
      │             │        │          │           │
 Groceries     Restaurant    │        Edit        Delete
      │             │        │
      └──────┬──────┘        │
             │               │
             └───────┬───────┘
                     ▼
               Billing Engine
                     │
            ┌────────┴────────┐
            ▼                 ▼
        GST Logic         Bill Builder
                              │
                    ┌─────────┴─────────┐
                    ▼                   ▼
               Swing GUI            BILL.txt
```

---

# 🚀 Getting Started

## Requirements

You need:

* Java Development Kit (JDK)
* A Java-compatible IDE or terminal
* File-system write permissions in the project directory

Recommended:

```text
JDK 8+
```

because the application uses standard Java APIs and Swing.

---

# ▶️ Compilation

From the project directory:

```bash
javac TechnoFarm.java
```

If compilation succeeds, Java generates:

```text
TechnoFarm.class
```

and other required class files.

---

# ▶️ Execution

Run:

```bash
java TechnoFarm
```

The application begins with the opening screen.

---

# 📁 Generated Files

When executed, TechnoFarm can generate menu files such as:

```text
MENU_FROZEN_MEATS.txt
MENU_FROZEN_DAIRY.txt
MENU_GRAINS_PULSES.txt
MENU_GRAINS_RICE.txt
MENU_SOFAS.txt
MENU_KITCHEN_APPLIANCES.txt
MENU_KITCHEN_UTENSILS.txt
MENU_VEG_STARTERS.txt
MENU_NONVEG_STARTERS.txt
MENU_VEG_MAINS.txt
MENU_ROTI.txt
MENU_NONVEG_MAINS.txt
MENU_CHINESE.txt
MENU_DESSERTS.txt
```

and, after bill export:

```text
BILL.txt
```

---

# 📁 Conceptual Project Structure

```text
TechnoFarm/
│
├── TechnoFarm.java
│
├── MENU_FROZEN_MEATS.txt
├── MENU_FROZEN_DAIRY.txt
├── MENU_GRAINS_PULSES.txt
├── MENU_GRAINS_RICE.txt
├── MENU_GRAINS_OTHERS.txt
├── MENU_SAUCES_MAIN.txt
├── MENU_SAUCES_OTHERS.txt
├── MENU_POWDERS.txt
├── MENU_MISC_MAIN.txt
├── MENU_MISC_DRINKS.txt
│
├── MENU_SOFAS.txt
├── MENU_RECLINER_MATERIAL.txt
├── MENU_KITCHEN_APPLIANCES.txt
├── MENU_KITCHEN_UTENSILS.txt
│
├── MENU_VEG_STARTERS.txt
├── MENU_NONVEG_STARTERS.txt
├── MENU_VEG_MAINS.txt
├── MENU_ROTI.txt
├── MENU_NONVEG_MAINS.txt
├── MENU_CHINESE.txt
├── MENU_DESSERTS.txt
│
└── BILL.txt
```

---

# ⚙️ Example End-to-End Execution

A complete customer session can be represented as:

```text
START
  │
  ▼
Opening Screen
  │
  ▼
Admin Authentication
  │
  ▼
Export Menu Files
  │
  ▼
Main Menu
  │
  ├───────────────┐
  │               │
  ▼               ▼
Groceries      Restaurant
  │               │
  ▼               ▼
Select Item    Select Dish
  │               │
  ▼               ▼
Quantity       Quantity
  │               │
  └───────┬───────┘
          ▼
    Update Transaction
          │
          ▼
    Return to Main Menu
          │
          ▼
       Checkout
          │
          ▼
    Build Bill Content
          │
          ├─────────────┐
          ▼             ▼
      Shop Bill    Restaurant Bill
          │             │
          └──────┬──────┘
                 ▼
            Display GUI
                 │
                 ▼
             Save BILL.txt
                 │
                 ▼
                END
```

---

# 🔮 Long-Term Vision

The current TechnoFarm implementation provides a strong foundation for transforming the project into a complete retail-management platform.

A future architecture could evolve from:

```text
Single Java Class
```

into:

```text
                    TechnoFarm
                        │
       ┌────────────────┼─────────────────┐
       │                │                 │
       ▼                ▼                 ▼
    Frontend          Backend          Database
       │                │                 │
       ▼                ▼                 ▼
 JavaFX / Web      Business Logic      SQL
       │                │
       │       ┌────────┼─────────┐
       │       │        │         │
       │       ▼        ▼         ▼
       │     Cart     Orders   Inventory
       │
       └───────────────┐
                       ▼
                    Billing
                       │
                       ▼
                    Payment
```

This would transform TechnoFarm from an educational simulation into a more realistic retail-management system.

---

# 💡 Design Takeaway

One of the most important lessons demonstrated by TechnoFarm is that **software complexity comes from combining simple components into a coherent system**.

A product-selection operation is simple.

A price lookup is simple.

A file-writing operation is simple.

A GST calculation is simple.

A GUI window is simple.

But when these components are combined:

```text
Product Selection
      +
Quantity Management
      +
Transaction State
      +
Persistent Data
      +
Billing
      +
GST
      +
GUI
```

they form a complete transactional workflow.

That integration is the central idea behind TechnoFarm.

---

# 👨‍💻 Author

**Akshay Banga**

Class: **XI-F**

Roll No.: **05**

---

# 📜 Project Type

**Educational / Academic Java Project**

TechnoFarm was developed as an academic programming project to demonstrate the practical application of Java programming concepts in a larger integrated system.

---

# ⭐ Conclusion

**TechnoFarm** is an integrated Java-based shopping and restaurant simulation that brings together multiple areas of programming into a single application.

Its architecture demonstrates:

> **Menu-driven interaction + Data Structures + File Handling + Transaction Processing + Authentication + GUI Programming**

The project progresses from basic console interaction to persistent menu management and graphical bill generation, making it a practical demonstration of how fundamental Java concepts can be combined to construct a complete application.

While the current implementation intentionally uses relatively simple structures such as arrays, text files, nested control flow, and a single primary class, it provides a strong conceptual foundation for more advanced versions involving databases, object-oriented domain models, graphical interfaces, inventory systems, customer accounts, payment processing, and analytics.

Ultimately, TechnoFarm demonstrates a fundamental principle of software development:

```text
Simple Components
       ↓
Logical Integration
       ↓
Structured Architecture
       ↓
Functional Application
```

**TechnoFarm turns fundamental Java programming concepts into a complete simulated retail and restaurant ecosystem.**
