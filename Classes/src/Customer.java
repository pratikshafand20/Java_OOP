public class Customer {
    private String name;
    private double creditLimit;
    private String email;

    public String getName() {
        return name;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public Customer(String name, String email) {
        this("Carls",12000.5,"carls@gmail.com");
        System.out.println("Constructor with two parameters");
        this.name = name;
        this.email = email;
    }

    public Customer() {
        this("Richa",1500.5,"ant@gmail.com");
        System.out.println("Constructor with no parameters");

    }

    public Customer(String name, double creditLimit, String email) {
        System.out.println("Constructor with three parameters");
        this.name = name;
        this.creditLimit = creditLimit;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
