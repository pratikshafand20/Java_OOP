import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Dog dog=new Dog("wolf","big",100);
        dog.makeNoise();
        doAnimalStuff(dog);

        ArrayList<Animal> animal=new ArrayList<>();
        animal.add(dog);
        animal.add(new Dog("German shepard","big",150));
        animal.add(new Fish("Goldfish","small",10));
        animal.add(new Fish("shepard","big",67));
        animal.add(new Dog("Pug","small",150));
        animal.add(new Horse("Clydesdale","large",1500));


        for(Animal animal1:animal){
            //calling method for every animal added in list
            doAnimalStuff(animal1);
            //checking if object is of mammal class then call mammal hosrse method
            if(animal1 instanceof Mammal currentMammal){
                currentMammal.shedHair();
            }
        }

    }

    private static void doAnimalStuff(Animal animal) {
        animal.makeNoise();
        animal.move("slow");
    }

}
