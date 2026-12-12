public class SubShop extends Restaurant {

    public SubShop() {
        super("restaurant2_menu.txt");
    }

    @Override
    protected String getBaseHeading() {
        return "SUBS";
    }

    @Override
    protected String getAddonHeading() {
        return "EXTRAS";
    }
}