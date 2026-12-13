import java.io.FileNotFoundException;

/**
 * Pizza restaurant. Uses restaurant1_menu.txt and the Sizes / Toppings headings.
 */
public class PizzaRestaurant extends Restaurant {

    /**
     * Makes the pizza restaurant using restaurant1_menu.txt.
     *
     * @throws FileNotFoundException if restaurant1_menu.txt can't be found
     */
    public PizzaRestaurant() throws FileNotFoundException {
        super("restaurant1_menu.txt");
    }

    /**
     * Gives the pizza heading for the base items.
     *
     * @return the heading SIZES
     */
    @Override
    protected String getBaseHeading() {
        return "SIZES";
    }

    /**
     * Gives the pizza heading for the add-ons.
     *
     * @return the heading TOPPINGS
     */
    @Override
    protected String getAddonHeading() {
        return "TOPPINGS";
    }
}