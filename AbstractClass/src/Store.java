import java.util.ArrayList;

record OrderItem(int quantity,ProductForSale product) {}

public class Store {
    private static ArrayList<ProductForSale> storeProduct=new ArrayList<>();

    public static void main(String[] args) {

        //Enables polymorphism
        storeProduct.add(new Mobile("Smartphone",15000,"Redmi note 5g"));
        storeProduct.add(new Mobile("Keyphone",1500,"Nokia 5g"));
        storeProduct.add(new Mobile("Godrej Fridge",15000,"Fride double door"));
        storeProduct.add(new Mobile("LG Fridge",1500,"Fridge Single door"));

        listProduct();
        System.out.println("\n Order 1");
        var order1=new ArrayList<OrderItem>();
        addItemToOrder(order1,1,2);
        addItemToOrder(order1,0,1);
        printOrder(order1);

        System.out.println("\n Order 2");
        var order2=new ArrayList<OrderItem>();
        addItemToOrder(order2,3,5);
        addItemToOrder(order2,2,1);
        addItemToOrder(order2,0,1);
        printOrder(order2);

    }

    public static void listProduct(){
        for(var product:storeProduct){
            System.out.println("-".repeat(20));
            product.showDetails();
        }
    }

    public static void addItemToOrder(ArrayList<OrderItem> order, int orderIndex,int quantity){
        order.add(new OrderItem(quantity, storeProduct.get(orderIndex)));
    }

    public static void printOrder(ArrayList<OrderItem> order){
        double salesTotal=0;
        for(var item:order){
            item.product().printPricedItem(item.quantity());
            salesTotal+=item.product().getSalePrice(item.quantity())
            ;
        }
        System.out.println("Total sales: "+salesTotal);
    }
}
