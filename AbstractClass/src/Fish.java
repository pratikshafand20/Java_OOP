public class Fish extends Animal{
    //in abstract class if there is no argument/default constructor present then subclass
    // must explicitly call one of abstarct class constructor using super
    public Fish(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed) {
        if(speed.equals("slow")){
            System.out.println(getExplicittype()+" lazily simming");
        }else
        {
            System.out.println(getExplicittype()+" darting frantically");
        }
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
}
