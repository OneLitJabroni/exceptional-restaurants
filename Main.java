import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // pick a restaurant 1 for pizza 2 for subs
        Restaurant restaurant = null;
        while (restaurant == null) {
            System.out.print("Choose a restaurant (1 = Pizza, 2 = Subs): ");
            int pick = readInt(input);
            if (pick == 1) {
                restaurant = new PizzaRestaurant();
            } else if (pick == 2) {
                restaurant = new SubShop();
            } else {
                System.out.println("Wrong! You're disappointing your ancestors...");
            }
        }

        System.out.println("Welcome to " + restaurant.getName() + "!");
        restaurant.displayMenu();

        // base item choice
        boolean baseChosen = false;
        while (!baseChosen) {
            System.out.print("\nChoose a base item (1-" + restaurant.getBaseCount() + "): ");
            int choice = readInt(input);
            baseChosen = restaurant.selectBase(choice);
            if (!baseChosen) {
                System.out.println("Wrong try again.");
            }
        }

        // add-ons, 0 means done
        while (true) {
            System.out.print("Add-on number (1-" + restaurant.getAddonCount() + ", 0 when done): ");
            int choice = readInt(input);
            if (choice == 0) {
                break;
            }
            if (restaurant.addAddon(choice)) {
                System.out.println("We threw it on there");
            } else {
                System.out.println("Wrong! Try again.");
            }
        }

        // total
        double total = restaurant.getTotal();
        System.out.printf("%nYour total is $%.2f%n", total);

        // cash
        double cash = 0;
        while (cash < total) {
            System.out.print("Give me your payment (NO COMMAS!): $");
            cash = readDouble(input);
            if (cash < total) {
                System.out.println("Whats wrong you poor?");
            }
        }

        // receipt (prints AND saves to receipts.txt)
        restaurant.printReceipt(cash);
        input.close();
    }

    private static int readInt(Scanner input) {
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Why are you trying to enter anything other than a whole number right now?\nYou okay dood?\n ");
        }
        return input.nextInt();
    }

    private static double readDouble(Scanner input) {
        while (!input.hasNextDouble()) {
            input.next();
            System.out.print("Stop using COMMAS PLEASE! Heres an example: 8000001.00: ");
        }
        return input.nextDouble();
    }
}