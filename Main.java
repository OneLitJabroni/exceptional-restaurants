import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Runs the restaurant ordering program: pick a restaurant, order, pay, and get a receipt.
 */
public class Main {

    /**
     * Starts the program. Makes the Scanner, runs one order, then closes the Scanner.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        runOrder(input);
        input.close();
    }

    /**
     * Runs one whole order: restaurant, menu, base item, add-ons, payment and receipt.
     * Ends early if the menu file is missing.
     *
     * @param input the Scanner reading what the customer types
     */
    private static void runOrder(Scanner input) {
        Restaurant restaurant = chooseRestaurant(input);
        if (restaurant == null) {
            return;   // menu file is missing, so end the program
        }

        System.out.println("Welcome to " + restaurant.getName() + "!");
        restaurant.displayMenu();

        chooseBase(input, restaurant);
        chooseAddons(input, restaurant);

        System.out.printf("%nYour total is $%.2f%n", restaurant.getTotal());
        double cash = collectPayment(input, restaurant);

        // receipt (prints AND saves to receipts.txt)
        restaurant.printReceipt(cash);
    }

    /**
     * Asks which restaurant to order from until the customer picks 1 or 2.
     *
     * @param input the Scanner reading what the customer types
     * @return the chosen restaurant, or null if its menu file is missing
     */
    private static Restaurant chooseRestaurant(Scanner input) {
        while (true) {
            int pick = readInt(input, "Choose a restaurant (1 = Pizza, 2 = Subs): ");
            try {
                if (pick == 1) {
                    return new PizzaRestaurant();
                } else if (pick == 2) {
                    return new SubShop();
                }
            } catch (FileNotFoundException e) {
                // Prints an error when the chosen restaurant's menu file is missing
                System.out.println("Technical Difficulties: Please hold");
                return null;
            }
            // Prints an error when the restaurant number isn't 1 or 2
            System.out.println("Wrong! Enter 1 or 2 is it that hard?");
        }
    }

    /**
     * Asks for a base item until the customer picks one that is on the menu.
     *
     * @param input the Scanner reading what the customer types
     * @param restaurant the restaurant being ordered from
     */
    private static void chooseBase(Scanner input, Restaurant restaurant) {
        boolean baseChosen = false;
        while (!baseChosen) {
            int choice = readInt(input, "\nChoose a base item (1-" + restaurant.getBaseCount() + "): ");
            baseChosen = restaurant.selectBase(choice);
            if (!baseChosen) {
                // Prints an error when the base item number isn't on the menu
                System.out.println("Wrong! Is that one of the options? Use your eyes pal. (1-" + restaurant.getBaseCount() + ")");
            }
        }
    }

    /**
     * Asks for add-ons until the customer types 0. Repeats are allowed.
     *
     * @param input the Scanner reading what the customer types
     * @param restaurant the restaurant being ordered from
     */
    private static void chooseAddons(Scanner input, Restaurant restaurant) {
        while (true) {
            int choice = readInt(input, "Add-on number (1-" + restaurant.getAddonCount() + ", 0 when done): ");
            if (choice == 0) {
                return;
            }
            if (restaurant.addAddon(choice)) {
                System.out.println("We threw it on there");
            } else {
                // Prints an error when the add-on number isn't on the menu
                System.out.println("Wrong! That ain't even on the menu, what are you the chef now? (1-" + restaurant.getAddonCount() + ")" + " buddy.");
            }
        }
    }

    /**
     * Asks for cash until it covers the total. Catches InsufficientPaymentException
     * and shows how much more is owed.
     *
     * @param input the Scanner reading what the customer types
     * @param restaurant the restaurant being ordered from
     * @return the cash amount that was accepted
     */
    private static double collectPayment(Scanner input, Restaurant restaurant) {
        while (true) {
            double cash = readDouble(input, "Give me your payment (NO COMMAS!): $");
            try {
                restaurant.validatePayment(cash);
                return cash;
            } catch (InsufficientPaymentException e) {
                // Prints an error with how much more the customer still owes
                System.out.printf("NEED MORE MONEY! What are ya poor? you're still $%.2f%n", e.getAmountOwed() + " short bozo.");
            }
        }
    }

    /**
     * Shows the question and keeps asking it until a whole number is typed.
     *
     * @param input the Scanner reading what the customer types
     * @param prompt the question to show
     * @return the whole number the customer typed
     */
    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return input.nextInt();
            } catch (InputMismatchException e) {
                input.next();   // throw away the bad word so we don't loop forever
                // Prints an error when the customer types something that isn't a whole number
                System.out.println("Wrong! You gotta enter a whole number my guy.");
            }
        }
    }

    /**
     * Shows the question and keeps asking it until a number is typed.
     *
     * @param input the Scanner reading what the customer types
     * @param prompt the question to show
     * @return the number the customer typed
     */
    private static double readDouble(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return input.nextDouble();
            } catch (InputMismatchException e) {
                input.next();   // throw away the bad word so we don't loop forever
                // Prints an error when the customer types something that isn't a number
                System.out.println("Wrong! You okay bro? Enter a WHOLE number.");
            }
        }
    }
}
