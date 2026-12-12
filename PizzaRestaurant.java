public class PizzaRestaurant extends Restaurant {

    public PizzaRestaurant() {
        super("restaurant1_menu.txt");
    }

    @Override
    protected String getBaseHeading() {
        return "SIZES";
    }

    @Override
    protected String getAddonHeading() {
        return "TOPPINGS";
    }
}