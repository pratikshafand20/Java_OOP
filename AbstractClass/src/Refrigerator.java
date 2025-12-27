public class Refrigerator extends ProductForSale {

    public Refrigerator(String type, double price, String description) {
        super(type, price, description);
    }

    @Override
    public void showDetails() {
        System.out.println("Refrigerator Details:");
        System.out.println("Type" +" "+type);
        System.out.println("Price" +" " +price);
        System.out.println("Description" + " " +description);
    }
}
