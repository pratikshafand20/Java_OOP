public class CarChallenge {
    private String description;

    public CarChallenge(String description) {
        this.description = description;
    }

    public void startEngine() {
        System.out.println("Car Challenge started");
    }
    public void drive(){
        System.out.println("Car Challenge driving");
    }

    protected void runEngine(){
        System.out.println("Car Challenge run");
    }

}
class GasPoweredCar extends CarChallenge {
    private double avgKmLitre;
    private int cylinders;

    public GasPoweredCar(String description, double avgKmLitre, int cylinders) {
        super(description);
        this.avgKmLitre = avgKmLitre;
        this.cylinders = cylinders;
    }

    @Override
    public void startEngine() {
        super.startEngine();
        System.out.println("It has gas power engine");
    }
}
class ElectricCar extends CarChallenge {
    private double avgKmPerCharge;
    private int batterySize;

    public ElectricCar(String description, double avgKmPerCharge, int batterySize) {
        super(description);
        this.avgKmPerCharge = avgKmPerCharge;
        this.batterySize = batterySize;
    }

    @Override
    public void drive() {
        super.drive();
        System.out.println("It is electric car. Driving experience is too good");
    }
}
class HybridCar extends CarChallenge {
    private double avgKmPerLitre;
    private int batterySize;
    private int cylinders;

    public HybridCar(String description, double avgKmPerLitre, int batterySize) {
        super(description);
        this.avgKmPerLitre = avgKmPerLitre;
        this.batterySize = batterySize;
        this.cylinders = batterySize;
    }

    @Override
    protected void runEngine() {
        super.runEngine();
        System.out.println("It has both engines Gas and Electric ");
    }
}
