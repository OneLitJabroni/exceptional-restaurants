Project: Exceptional Restaurants
CSCI 122 · Week 15 · Programming Project (Non-zyBooks) · 100 points (70 auto-graded, 30 instructor-graded)

Assigned Wednesday, Oct 28, 2026 · Due Sunday, Dec 13, 2026, 11:59pm. Exact availability window will be confirmed on Canvas.

Assignment Overview
This project tests your knowledge of exceptions (Ch 12). You may extend your Two Restaurants code, or start new — either is fine, but everything from that project still applies here on top of the new exception-handling requirements.

You'll build another restaurant-ordering app, but this time your code needs to anticipate what can go wrong and handle it gracefully instead of crashing. That means writing at least one user-defined exception class of your own, plus catching relevant predefined exceptions from the Java standard library wherever your program can realistically encounter them.

Learning Goals
By the time you submit, you should be able to:

Catch specific predefined exceptions (Ch 12) for bad input and file problems, and recover by asking again instead of crashing.
Write your own exception class that extends Exception, then throw it from one method and catch it in another.
Explain why catching the general Exception type is a bad habit.
Keep everything from Two Restaurants working (inheritance, menus from files, appended receipts) while adding error handling on top.
This is important: do not catch the Exception superclass (or Throwable). Catch specific exceptions only — for example FileNotFoundException, InputMismatchException, NumberFormatException, or your own custom exception class. Catching the general type hides real bugs instead of handling known failure cases. The autograder scans your source for it (test S2).
Where Exceptions Should Show Up
Anywhere you expect user input, catch the relevant exception for bad input and re-ask the user instead of crashing (for example, InputMismatchException or NumberFormatException if a customer types letters where a number is expected).
Anywhere you do file I/O, catch the exceptions that operation can actually throw (for example, FileNotFoundException if a menu file is missing).
Somewhere in your order logic, throw your own custom exception for a business rule that doesn't map to a built-in exception — for example, an InvalidSelectionException for a menu number that isn't on the menu, or an InsufficientPaymentException when the cash tendered is less than the total.
For example: a customer tries to pay $5.00 cash for an $11.74 order. Instead of letting the math produce a negative change amount, your payment method throws a custom InsufficientPaymentException, which is caught where the payment is collected. The program tells the customer they still owe $6.74 and asks for payment again.
Everything from Two Restaurants Still Applies
This project builds on, rather than replaces, what you've already done. I'll be scrutinizing organization and clean code practices more thoroughly this time, on top of expecting:

Two restaurants, chosen at runtime, built on a Restaurant superclass with subclasses
Menus read from restaurant1_menu.txt and restaurant2_menu.txt, and receipts appended to receipts.txt
A formatted receipt for every order, with repeated add-ons shown as quantities
Good formatting and a friendly, readable console interface
Grading Contract
Seventy of the 100 points are scored by an autograder. It compiles your code, runs it, types in orders — including deliberately bad input — and reads what your program prints. The contract is the same one from Two Restaurants, plus four rules for handling errors. Your class design, prompt wording, and menu layout are still up to you.

1. Menu files, input order, and receipt (same as Two Restaurants)
Restaurant 1 reads restaurant1_menu.txt; restaurant 2 reads restaurant2_menu.txt. Line 1 is the restaurant name; every other line is BASE,Item Name,Price or ADDON,Item Name,Price. Open them by name only, not a full path.
Inputs arrive one per line in this order: restaurant number (1 or 2); base item number; add-on numbers, repeats allowed, 0 when done; cash tendered. Item numbers count from 1 in menu-file order.
The receipt shows the base item, one line per distinct add-on with its count first, even when the count is 1 (2x Bacon, 1x Avocado), and three labeled lines with a $ and two decimals: TOTAL: $12.99, PAID: $20.00, CHANGE: $7.01. The receipt is also appended to receipts.txt.
The program ends after printing the receipt (no “order again?” prompt), reads input with Scanner(System.in), and prices each order as the base item plus its add-ons. If you have more than one main, the grader runs the one in the class named Main.
2. Error-handling rules (new)
Invalid entry — letters where a number belongs, or a number that isn't on the menu (such as 99, 5 when there are 4 add-ons, or -1): print a line containing the word Error or Invalid, then ask for the same value again. Every bad entry gets its own message.
Not enough cash: print a line containing Error or Invalid that includes how much more is owed, formatted like $7.99, then ask for the full cash amount again. PAID on the receipt is the amount you finally accept.
Missing menu file: print a line containing Error, then either end the program or let the customer choose again — both are fine.
No stack traces, ever. An uncaught exception or a call to e.printStackTrace() counts as a crash.
Two traps to avoid:

1. The endless error loop. The Ch 12 example catches InputMismatchException from nextDouble() once. When you put that in a loop to re-prompt, there's a catch: the bad text (like abc) is still sitting in the Scanner, so the next nextInt() fails on it again, forever. Inside your catch block, call scnr.next() to throw the bad word away. (Alternative: read every line with nextLine() and convert it with Integer.parseInt / Double.parseDouble, catching NumberFormatException.)

2. Exact payment rejected. Prices stored as double can be off by a tiny fraction, so a check like paid < total can reject a customer who pays the exact amount. Try it: a Large Pizza with 3 Extra Cheese is $17.24, but the double total is 17.240000000000002, so paying exactly 17.24 fails (test E3 checks this). Compare with a half-cent of slack (paid + 0.005 < total), or do the comparison in whole cents. The same rounding can make exact change print as $-0.00; Math.max(0.0, paid - total) fixes that.
Sample run with errors
Bold text is what the customer types. Your wording can differ, as long as each error line contains Error or Invalid and the receipt labels line up.

Choose a restaurant (1 = Pizza, 2 = Subs): abc
Error: 'abc' is not a whole number.
Choose a restaurant (1 = Pizza, 2 = Subs): 1

=== Grader Pizza Co ===
Sizes:
  1) Small Pizza        $8.99
  2) Medium Pizza       $10.99
  3) Large Pizza        $13.49
Toppings (enter 0 when done):
  1) Pepperoni          $0.75
  2) Mushroom           $0.75
  3) Extra Cheese       $1.25
  4) Olives             $0.50
Choose a base item number: 2
Add-on number (0 when done): 7
Error: 7 is not on the menu. Enter a number from 0 to 4.
Add-on number (0 when done): 1
Add-on number (0 when done): 0
Your total is $11.74. Enter cash tendered: 5.00
Error: Insufficient payment: you still owe $6.74. Please enter the full amount.
Your total is $11.74. Enter cash tendered: 20.00

----- Grader Pizza Co -----
Medium Pizza         $10.99
1x Pepperoni         $0.75
TOTAL: $11.74
PAID: $20.00
CHANGE: $8.26
Guidelines
Details
Use methods to organize your code.
Use a standard, consistent naming convention for your variables and CONSTs — self-describing names cut down on how much documentation you need to write.
Follow Java's standard naming conventions for classes and methods (capitalization matters here).
Use appropriate data types for the values you're storing.
Use branches, loops, and arrays wherever they make sense.
Keep each method “Single Responsibility” — it should be in charge of one set of logic.
Your main method should contain no real logic. As this project grows in size, main should only call extracted methods.
Document your code as needed. Every receipt and money value needs to be cleanly formatted — this is a graded expectation, not a nice-to-have.
Each method should have, at minimum:
Expected parameter types
Return type
A short description of what the method does
This is the same Javadoc style as zyBooks 7.17 and Two Restaurants.

Java Naming Conventions
Methods and variables use camelCase, first letter lowercase — e.g., validatePayment(double amountTendered)
Classes use PascalCase, first letter uppercase — e.g., InsufficientPaymentException
Only constants are written in all caps — e.g., MAX_TOPPINGS = 10
Testbench: The Autograder's Tests
These are the exact tests the autograder runs. E1–E4 use the two menu files below; R1 swaps in a menu with different names and prices to confirm nothing is hardcoded. In E1–E3 the bad input comes first, then valid input, so a program that recovers finishes the order normally. Each check earns its points independently.

The grader's two standard menu files
restaurant1_menu.txt	restaurant2_menu.txt
Grader Pizza Co
BASE,Small Pizza,8.99
BASE,Medium Pizza,10.99
BASE,Large Pizza,13.49
ADDON,Pepperoni,0.75
ADDON,Mushroom,0.75
ADDON,Extra Cheese,1.25
ADDON,Olives,0.50	Grader Sub Shop
BASE,Six-Inch Sub,6.49
BASE,Footlong Sub,9.99
ADDON,Bacon,1.50
ADDON,Avocado,1.25
ADDON,Extra Meat,2.00
Autograder tests for Project: Exceptional Restaurants (70 points)
Test	What the grader types or does	What's checked (points)	Points
A1 Compiles and runs	Compiles every .java file you submit	All files compile (4); a main method is found (1)	5
R1 Normal order still works	Replaces restaurant1_menu.txt with a menu of different names and prices, then orders 1, 2, 3, 3, 1, 0, 50.00	2x and 1x quantities on the receipt (2); TOTAL (3); CHANGE (2); receipt appended to receipts.txt (1); a superclass with at least two restaurant subclasses (2)	10
E1 Non-numeric input	abc, 1, two, 2, x, 1, 0, twenty, 20.00 (letters at every prompt, each followed by a valid value)	No crash or hang (4); at least 4 error lines (3); TOTAL: $11.74 and CHANGE: $8.26 (3)	10
E2 Out-of-range numbers	3, 1, 99, 1, 5, -1, 2, 0, 20.00 (restaurant 3, base item 99, add-ons 5 and -1)	No crash or hang (4); at least 4 error lines (3); TOTAL: $9.74 and CHANGE: $10.26 (3)	10
E3 Not enough cash, then exact cash	1, 3, 3, 3, 3, 0, 5.00, 17.24, 20.00 (a $17.24 order paid with $5.00, then exactly $17.24; the 20.00 is only used if the exact amount is rejected)	No crash or hang (3); an error line (2); the shortfall $12.24 is shown (2); the exact payment is accepted: PAID: $17.24 and CHANGE: $0.00 (3)	10
E4 Missing menu file	Deletes restaurant1_menu.txt, then types 1, 2, 1, 0, 20.00 (so a program that lets the customer choose again can order from restaurant 2)	Program ends on its own (3); no crash or stack trace (4); an error line (3)	10
S1 Custom exception	Reads your source code (no program run)	A class extends an Exception type (4); it's thrown with throw new (3); it's named in a catch block (3)	10
S2 No broad catches	Reads every catch block in your source	At least one catch block exists, and none catches Exception or Throwable (5)	5
Before you submit, type the E1 inputs into your own program. If it prints four error lines and still finishes with TOTAL: $11.74, your input handling is in good shape.
Rubric
Seventy points come from the autograder tests above; the other 30 are graded by hand. If your code doesn't compile, the auto-graded portion is 0, so compile and run it one last time before you zip it up.

Grading rubric for Project: Exceptional Restaurants (100 points total)
Criterion	What we're looking for	Graded by	Points
Compiles & Runs	Every .java file compiles and a main method is found.	Autograder (A1)	5
Core Restaurant Functionality	Menus from files, repeated add-ons, correct totals and change, receipt file, and inheritance — the Two Restaurants expectations.	Autograder (R1)	10
Input Validation & Re-Prompting	Letters and out-of-range numbers are caught, explained, and asked for again, and the order still completes.	Autograder (E1, E2)	20
Insufficient Payment	Short payments are rejected with the amount still owed, then payment is collected again; an exact payment is accepted.	Autograder (E3)	10
Missing Menu File	A missing menu file produces an error message instead of a crash.	Autograder (E4)	10
Custom Exception	At least one user-defined exception class is thrown and caught in a meaningful place.	Autograder (S1)	10
No Broad Catches	Only specific exceptions are caught; Exception and Throwable never are.	Autograder (S2)	5
Design & Planning	Pseudocode, written before coding, maps out where exceptions are thrown and caught.	Instructor	10
Code Organization & Documentation	main() only calls other methods; every method is single-responsibility and documents its parameter types, return type, and purpose.	Instructor	10
Naming Conventions & Formatting	Java naming conventions are followed throughout; the console interface is clean and readable.	Instructor	10
