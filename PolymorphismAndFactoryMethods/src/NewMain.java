public class NewMain {
    public static void main(String[] args) {
        CarChallenge car=new CarChallenge("Tata Sierra");
        runRace(car);

        CarChallenge ferrari=new GasPoweredCar("Ferrari 2230 GTS ",15.4,7);
        runRace(ferrari);
    }

    public static void runRace(CarChallenge car){
        car.startEngine();
        car.drive();
        car.runEngine();
    }
}
