public class Dog extends Mammal {

    public Dog(String type, String size, double weight) {
        super(type, size, weight);
    }

    // subclasses must implement the abstarct methods
    @Override
    public void move(String speed) {
        if(speed.equals("slow")){
            System.out.println(getExplicittype()+" walking");
        }else
        {
            System.out.println(getExplicittype()+" running");
        }
    }

    @Override
    public void shedHair() {
        System.out.println(getExplicittype()+" Dog always has shed hair");
    }

    @Override
    public void makeNoise() {
        if(type=="wolf"){
            System.out.println("Howling");
        }
        else{
            System.out.println("woof");
        }
    }

    @Override
    public String getExplicittype() {
        return super.getExplicittype();
    }
}
