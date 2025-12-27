public class Main {

    //Program execution starts here
    public static void main(String[] args) {
        //Normal Animal object
        Animal animal = new Animal("Generic Animal", "Huge", 400);
        doAnimalStuff(animal, "slow");

        Dog dog = new Dog();
        //Dog object passed as Animal reference
        doAnimalStuff(dog, "fast");

        Dog yorkie = new Dog("Yorkie", 15);
        doAnimalStuff(yorkie, "fast");
        Dog retriever = new Dog("Labrador Retriever", 65,
                "Floppy", "Swimmer");
        doAnimalStuff(retriever, "slow");

        Dog wolf = new Dog("Wolf", 40);
        doAnimalStuff(wolf, "slow");

        //Fish behaves differently even though same method is called
        Fish goldie = new Fish("Goldfish", 0.25, 2, 3);
        doAnimalStuff(goldie, "fast");
    }
    //Polymorphic method- Accepts any Animal or subclas
    public static void doAnimalStuff(Animal animal, String speed) {

        //Java decides at runtime which method to call:
        //Dog → Dog’s move
        //Fish → Fish’s move
        //Animal → Animal’s move
        animal.makeNoise();
        animal.move(speed);
        System.out.println(animal);
        System.out.println("_ _ _ _");
    }
}
//Animal (Parent)
//   ↑
//           ├── Dog (Child)
//   └── Fish (Child)
//
//Main → uses Animal reference
//      → passes Dog & Fish objects
//      → Java decides behavior at runtime
