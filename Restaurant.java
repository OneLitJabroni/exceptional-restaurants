import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Restaurant {

    // menu data
    protected String name;
    protected ArrayList<String> baseNames;
    protected ArrayList<Double> basePrices;
    protected ArrayList<String> addonNames;
    protected ArrayList<Double> addonPrices;

    // customer order
    protected int chosenBase;
    protected int[] addonCounts;

    // constructor
    public Restaurant(String menuFileName) {
        baseNames = new ArrayList<>();
        basePrices = new ArrayList<>();
        addonNames = new ArrayList<>();
        addonPrices = new ArrayList<>();
        chosenBase = -1;
        loadMenu(menuFileName);
    }

    // read the menu file
    public void loadMenu(String fileName) {
        try {
            Scanner fileScanner = new Scanner(new File(fileName));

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
                double price = Double.parseDouble(parts[2].trim());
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

        } catch (FileNotFoundException e) {
            System.out.println("Could not find menu file: " + fileName);
            System.exit(1);
        }

        // using the number of add-ons make the array
        addonCounts = new int[addonNames.size()];
    }

    // headings subclasses override these!
    protected String getBaseHeading() {
        return "BASE ITEMS";
    }

    protected String getAddonHeading() {
        return "ADD-ONS";
    }

    //getters for main
    public String getName() {
        return name;
    }

    public int getBaseCount() {
        return baseNames.size();
    }

    public int getAddonCount() {
        return addonNames.size();
    }

    // show the menu 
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

    // customer picks a base item
    public boolean selectBase(int choice) {
        int index = choice - 1;
        if (index < 0 || index >= baseNames.size()) {
            return false;
        }
        chosenBase = index;
        return true;
    }

    // customer adds an add-on (repeats allowed)
    public boolean addAddon(int choice) {
        int index = choice - 1;
        if (index < 0 || index >= addonNames.size()) {
            return false;
        }
        addonCounts[index]++;
        return true;
    }

    // total cost
    public double getTotal() {
        double total = basePrices.get(chosenBase);
        for (int i = 0; i < addonNames.size(); i++) {
            total += addonCounts[i] * addonPrices.get(i);
        }
        return Math.round(total * 100) / 100.0;
    }

    // print the receipt AND append it to receipts.txt
    public void printReceipt(double cash) {
        double total = getTotal();
        double change = Math.round((cash - total) * 100) / 100.0;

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
            System.out.println("Could not save receipt.");
        }
    }
}