public class Main {

    public static void main(String[] args) {
        ComputerCase computerCase=new ComputerCase("2208","dell", "240");
        Monitor monitor=new Monitor("27incBeast", "acer", 27, "2540 x 1440");
        Motherboard motherboard=new Motherboard("BJ-200","Asus",4,6,"v2.44");

//        👉 You assembled the PC using those parts.
        PersonalComputer pc=new PersonalComputer("2208","Dell",computerCase,monitor,motherboard);

        pc.powerUp();
/*
//        📌 PC is delegating work to its monitor, motherboard and computercase
//          Ask PC for its monitor. Ask monitor to draw a pixel
//          Ask PC for its motherboard. Ask motherboard to load OS
//          Ask PC for its case. Press power button

        pc.getMonitor().drawPixelAt(10,10,"red");
        pc.getMotherboard().loadProgram("Windows Os");
        pc.getComputerCase().pressPowerButton();
 */

    }

}
