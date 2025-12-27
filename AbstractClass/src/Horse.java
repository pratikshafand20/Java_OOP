public class Horse extends Mammal{

    public Horse(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed) {
        System.out.println("horse has so speed"+ speed);
    }

    @Override
    public void shedHair() {
        System.out.println(getExplicittype() + " Shed in the spring " );
    }

    @Override
    public void makeNoise() {
        System.out.println(" Horse doesnt Making noise");
    }
}
