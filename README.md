# Exceptional Restaurants

A Java console app for ordering from one of two restaurants: a pizza place or a sub shop. Built for CSCI 122 (Programming in Java II) at MCLA.

## What it does
- Lets the customer pick a restaurant, a base item, and any number of add-ons (repeats allowed)
- Reads each menu from a text file, so nothing is hardcoded
- Shows the total, takes cash, and prints a receipt with TOTAL, PAID, and CHANGE
- Adds every receipt to the end of receipts.txt

## Error handling
- Letters or numbers that aren't on the menu print an error and ask again
- Not paying enough throws a custom InsufficientPaymentException that shows how much is still owed
- A missing menu file prints an error and ends the program without crashing
- Only specific exceptions are caught, never the general Exception

## How to run
From the project's top folder:
    javac *.java
    java Main

## Files
- Main.java — runs the conversation with the customer
- Restaurant.java — parent class: menu, order, total, receipt
- PizzaRestaurant.java / SubShop.java — the two restaurant subclasses
- InsufficientPaymentException.java — custom exception for short payments
- restaurant1_menu.txt / restaurant2_menu.txt — the menus
- receipts.txt — saved receipts

## Author
Nathan Pierce