public abstract class ProductForSale {
    protected String type;
    protected double price;
    protected String description;

    public ProductForSale(String type, double price, String description) {
        this.type = type;
        this.price = price;
        this.description = description;
    }

    public void printPricedItem(int quantity) {
        System.out.println("Product for sale: " + this.type + "Price " + this.price + " Description" + this.description + " Quantity " + quantity);
    }
    public double getSalePrice(int quantity) {
        return price*quantity;
    }
    public abstract void showDetails();
}

