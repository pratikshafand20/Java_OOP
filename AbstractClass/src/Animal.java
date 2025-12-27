public abstract class Animal {
    //We cannot create instance f abstract class
    protected String type;
    private String Size;
    private double weight;

    public Animal(String type, String size, double weight) {
        this.type = type;
        Size = size;
        this.weight = weight;
    }

    //Abstract methods don't have implementation
    //abstract methods are never be private because if write method as private
    //abstract then this methods will no longer be visible to subclasses hence they not able to implements it
    public abstract void move(String speed);

    public abstract void makeNoise();

    //abstract classes can have concrete methods as well
    //we can ovveride the concreate methods in subclass
    public String getExplicittype() {
        return getClass().getSimpleName() + "(" + type + ")";
    }
}

//one abstract class can extends animal extend class
//and it is not mandatory for child abstract class to implement parent astract methods
abstract class Mammal extends Animal {

    public Mammal(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed) {
        System.out.println(getExplicittype() + " " );
        System.out.println("Mammal " + (speed.equals("slow")?"walks":"runs"));
    }

    public abstract void shedHair();
}
