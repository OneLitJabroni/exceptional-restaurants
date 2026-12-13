import java.io.FileNotFoundException;

/**
 * Sub shop. Uses restaurant2_menu.txt and the Subs / Extras headings.
 */
public class SubShop extends Restaurant {

    /**
     * Makes the sub shop using restaurant2_menu.txt.
     *
     * @throws FileNotFoundException if restaurant2_menu.txt can't be found
     */
    public SubShop() throws FileNotFoundException {
        super("restaurant2_menu.txt");
    }

    /**
     * Gives the sub shop heading for the base items.
     *
     * @return the heading SUBS
     */
    @Override
    protected String getBaseHeading() {
        return "SUBS";
    }

    /**
     * Gives the sub shop heading for the add-ons.
     *
     * @return the heading EXTRAS
     */
    @Override
    protected String getAddonHeading() {
        return "EXTRAS";
    }
}