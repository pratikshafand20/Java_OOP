public class Mobile extends ProductForSale{

    public Mobile(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public void showDetails() {
        System.out.println("Mobile Details:");
        System.out.println("Type" +" "+type);
        System.out.println("Price" +" " +price);
        System.out.println("Description" + " " +description);
    }
}
