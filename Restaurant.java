import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Parent class for a restaurant. Holds the menu read from a file, the customer's order,
 * the total, and prints and saves the receipt.
 */
public class Restaurant {

    // half a cent, so a double total like 17.240000000000002 still accepts 17.24
    private static final double PAYMENT_SLACK = 0.005;

    // menu data
    protected String name;
    protected ArrayList<String> baseNames;
    protected ArrayList<Double> basePrices;
    protected ArrayList<String> addonNames;
    protected ArrayList<Double> addonPrices;

    // customer order
    protected int chosenBase;
    protected int[] addonCounts;

    /**
     * Makes a restaurant and fills its menu from a menu file.
     *
     * @param menuFileName the name of the menu file to read, like restaurant1_menu.txt
     * @throws FileNotFoundException if the menu file can't be found
     */
    public Restaurant(String menuFileName) throws FileNotFoundException {
        baseNames = new ArrayList<>();
        basePrices = new ArrayList<>();
        addonNames = new ArrayList<>();
        addonPrices = new ArrayList<>();
        chosenBase = -1;
        loadMenu(menuFileName);
    }

    /**
     * Reads the menu file. Line 1 is the restaurant name and every other line is
     * BASE,Name,Price or ADDON,Name,Price. Lines with a bad price are skipped.
     *
     * @param fileName the name of the menu file to read
     * @throws FileNotFoundException if the menu file can't be found
     */
    public void loadMenu(String fileName) throws FileNotFoundException {
        Scanner fileScanner = new Scanner(new File(fileName));   // Main catches it if the file is missing

        // line 1 is the restaurant name
        name = fileScanner.nextLine().trim();

        // every other line is item, name, price
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();
            if (line.isEmpty()) {   // skip them blank lines
                continue;
            }

            String[] parts = line.split(",");   // "BASE,Small Pizza,8.99" -> ["BASE", "Small Pizza", "8.99"]
            if (parts.length != 3) {
                continue;                       // skip bad lines in menu file
            }
            // pull 3 pieces : Type, Name, Price
            String type = parts[0].trim();
            String itemName = parts[1].trim();
            double price;
            try {
                price = Double.parseDouble(parts[2].trim());
            } catch (NumberFormatException e) {
                continue;                       // skip lines where the price isn't a number
            }
            // sort items into base and or addon list
            if (type.equalsIgnoreCase("BASE")) {
                baseNames.add(itemName);
                basePrices.add(price);
            } else if (type.equalsIgnoreCase("ADDON")) {
                addonNames.add(itemName);
                addonPrices.add(price);
            }
        }
        fileScanner.close();

        // using the number of add-ons make the array
        addonCounts = new int[addonNames.size()];
    }

    /**
     * Gives the heading shown above the base items. Child classes change it.
     *
     * @return the base item heading
     */
    protected String getBaseHeading() {
        return "BASE ITEMS";
    }

    /**
     * Gives the heading shown above the add-ons. Child classes change it.
     *
     * @return the add-on heading
     */
    protected String getAddonHeading() {
        return "ADD-ONS";
    }

    /**
     * Gives the restaurant's name from line 1 of the menu file.
     *
     * @return the restaurant name
     */
    public String getName() {
        return name;
    }

    /**
     * Gives how many base items are on the menu.
     *
     * @return the number of base items
     */
    public int getBaseCount() {
        return baseNames.size();
    }

    /**
     * Gives how many add-ons are on the menu.
     *
     * @return the number of add-ons
     */
    public int getAddonCount() {
        return addonNames.size();
    }

    /**
     * Prints the restaurant name, the base items and the add-ons with their prices.
     */
    public void displayMenu() {
        System.out.println("\n=== " + name + " ===");

        System.out.println("\n--- " + getBaseHeading() + " ---");
        for (int i = 0; i < baseNames.size(); i++) {
            System.out.printf("%d. %-20s $%.2f%n", i + 1, baseNames.get(i), basePrices.get(i));
        }

        System.out.println("\n--- " + getAddonHeading() + " ---");
        for (int i = 0; i < addonNames.size(); i++) {
            System.out.printf("%d. %-20s $%.2f%n", i + 1, addonNames.get(i), addonPrices.get(i));
        }
    }

    /**
     * Saves the customer's base item if the number is on the menu.
     *
     * @param choice the base item number the customer typed, counting from 1
     * @return true if the number was on the menu, false if it wasn't
     */
    public boolean selectBase(int choice) {
        int index = choice - 1;
        if (index < 0 || index >= baseNames.size()) {
            return false;
        }
        chosenBase = index;
        return true;
    }

    /**
     * Adds one of an add-on to the order if the number is on the menu. Repeats are allowed.
     *
     * @param choice the add-on number the customer typed, counting from 1
     * @return true if the number was on the menu, false if it wasn't
     */
    public boolean addAddon(int choice) {
        int index = choice - 1;
        if (index < 0 || index >= addonNames.size()) {
            return false;
        }
        addonCounts[index]++;
        return true;
    }

    /**
     * Works out the order total: the base item plus every add-on, rounded to cents.
     *
     * @return the order total in dollars
     */
    public double getTotal() {
        double total = basePrices.get(chosenBase);
        for (int i = 0; i < addonNames.size(); i++) {
            total += addonCounts[i] * addonPrices.get(i);
        }
        return Math.round(total * 100) / 100.0;
    }

    /**
     * Checks that the cash covers the order total. Allows half a cent of slack so
     * paying the exact total is always accepted.
     *
     * @param cash the money the customer handed over
     * @throws InsufficientPaymentException if the cash is less than the total
     */
    public void validatePayment(double cash) throws InsufficientPaymentException {
        double total = getTotal();
        if (cash + PAYMENT_SLACK < total) {
            double amountOwed = Math.round((total - cash) * 100) / 100.0;
            throw new InsufficientPaymentException(amountOwed);
        }
    }

    /**
     * Prints the receipt to the screen and adds it to the end of receipts.txt.
     *
     * @param cash the money the customer paid
     */
    public void printReceipt(double cash) {
        double total = getTotal();
        double change = Math.max(0.0, Math.round((cash - total) * 100) / 100.0);

        // builds the receipt as one String then prints it and saves it
        String receipt = "\n----- " + name + " -----\n";
        receipt += String.format("%-20s $%.2f%n", baseNames.get(chosenBase), basePrices.get(chosenBase));

        for (int i = 0; i < addonNames.size(); i++) {
            if (addonCounts[i] > 0) {
                receipt += String.format("%dx %-17s $%.2f%n",
                        addonCounts[i], addonNames.get(i), addonCounts[i] * addonPrices.get(i));
            }
        }

        receipt += String.format("TOTAL: $%.2f%n", total);
        receipt += String.format("PAID: $%.2f%n", cash);
        receipt += String.format("CHANGE: $%.2f%n", change);

        // 1) show receipt on screen
        System.out.print(receipt);

        // 2) append receipt to receipts.txt which adds the data to the end of the file and doesnt overwrite
        try {
            FileOutputStream fileStream = new FileOutputStream("receipts.txt", true);
            PrintWriter writer = new PrintWriter(fileStream);
            writer.print(receipt);
            writer.close();               // without this, nothing gets saved
        } catch (FileNotFoundException e) {
            // Prints an error when the receipt can't be saved to receipts.txt
            System.out.println("Error can't save receipt kid...good luck on your taxes");
        }
    }
}
