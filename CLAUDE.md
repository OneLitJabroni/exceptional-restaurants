# Project: Exceptional Restaurants (CSCI 122, Java)
The program asks user for what restaurant they want to order from then what item from the restaurant they want. then checks them out. data goes to receipts.txt and print reciept to the screen.
This version adds exception handling: bad input and missing files must not crash the program, and I need my own exception class for not paying enough.

## Files
- Main.java — Asks the customer which restaurant, base item, add-ons, and cash, then calls Restaurant methods to run the order. main() should only call other methods.
- Restaurant.java — Parent class. Reads the menu file, stores the order, works out the total, and prints the receipt and adds it to receipts.txt.
- PizzaRestaurant.java — Child of Restaurant. Loads restaurant1_menu.txt and changes the menu headings to Sizes / Toppings.
- SubShop.java — Child of Restaurant. Loads restaurant2_menu.txt and changes the menu headings for the sub shop.
- restaurant1_menu.txt / restaurant2_menu.txt — The menus. Line 1 is the restaurant name; every other line is BASE,Name,Price or ADDON,Name,Price.
- receipts.txt — Every receipt gets added to the end of this file.
- docs/ — The assignment, task list, tests, and pseudocode.


## How to compile and run
- Compile: javac *.java
- Run: java Main
- Always run from the top folder (where the menu .txt files are), or the menus won't be found.

## Hard rules
- Never catch Exception or Throwable. Only catch specific ones (like FileNotFoundException, InputMismatchException, or my own exception).
- main() only calls other methods.
- LEAVE THE MESSAGE TEXT TO ME: use "Error: TODO" as a placeholder and put a // TODO: I write the messages comment above them.
- Receipt labels must be exactly TOTAL:, PAID:, CHANGE: with a $ and two decimals (%.2f, no commas).
- The program ends after the receipt. No "order again?" question. (unless I specify)
- Read input with Scanner(System.in) only.
- Every method gets a Javadoc comment (/** */) with a plain english description, @param, and @return.
- Follow Java naming: camelCase for methods and variables, PascalCase for classes, ALL_CAPS only for constants.
- Don't hardcode menu items or prices. They come from the menu files.

## How to work
- Do one task from TASKS.md at a time, and check it off when it's done.
- Before changing a file, tell me what you're changing and why.
- After changes, compile with javac *.java and run the tests in TESTS.md.
- Don't touch docs/PSEUDOCODE.md. I'm writing that myself.

## Tasks and tests
@docs/TASKS.md
@docs/TESTS.md

## Full assignment
@docs/assignment.md