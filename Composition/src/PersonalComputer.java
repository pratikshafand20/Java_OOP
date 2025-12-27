public class PersonalComputer extends Product{
//    computercase and other all are 👉references to the objects
    private ComputerCase computerCase;
    private Monitor monitor;
    private Motherboard motherboard;

    public PersonalComputer(String model, String manufacturer, ComputerCase computerCase, Monitor monitor, Motherboard motherboard) {
        super(model, manufacturer);
        this.computerCase = computerCase;
        this.monitor = monitor;
        this.motherboard = motherboard;
    }

    private void drawLogo(){
        //call the methods using references only
        monitor.drawPixelAt(1240,50,"yello");
    }

    public void powerUp(){
        computerCase.pressPowerButton();
        drawLogo();
    }
// if we use getter methods here the it will give access to main class “Here, take my monitor and do whatever you want”
//You lose control.--> Anyone can misuse it, Your PC becomes useless as a controller

  /*
  public ComputerCase getComputerCase() {
       return computerCase;
    }
   public Monitor getMonitor() {
       return monitor;
   }
   public Motherboard getMotherboard() {
       return motherboard;
   }
   */
}
