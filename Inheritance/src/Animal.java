//Declared base class
public class Animal {

    //accessible only to the child class, and not outside the package
    protected String type;
    private String size;
    private double weight;

    //Default constructor- Allows creating an Animal object without passing values.
    public Animal(){

    }

    //Overrides toString() so that: it print the meaningful message
    @Override
    public String toString() {
        return "Animal{" +
                "type='" + type + '\'' +
                ", size='" + size + '\'' +
                ", weight=" + weight +
                '}';
    }
    //Parameterized constructor-
    public Animal(String type, String size, double weight) {
        //this.type--current object variable
        this.type = type;//Initializes Animal properties
        this.size=size;
        this.weight = weight;
    }

    //below both are generic method in class which can be overridden in child class
    public void move(String speed){
        System.out.println(type + "move" + speed);
    }


    public void makeNoise(){
        System.out.println(type + "make some kind of noise");
    }
}
