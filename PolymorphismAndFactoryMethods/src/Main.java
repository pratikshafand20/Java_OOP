import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
/*
        this is general way to call the methods using creating new object every time for each subclass

        //Reference type: Movie and Object type: Movie
        //A Movie object is created and Constructor of Movie is called
        Movie movie=new Movie("RRR");

        //Calls watchMovie() of Movie class Since the object is a Movie, no polymorphism yet
        movie.watchMovie();

        //Reference type remains: Movie and Object type changes to: Adventure
        //This is allowed because: Adventure IS-A Movie-->This is the foundation of polymorphism.

        movie=new Adventure("The superman");
        //Java checks the actual object type at runtime-->Since the object is Adventure,
        // Java calls: Adventure class methods. Even though the reference is Movie,✅ the Adventure implementation runs
        movie.watchMovie();

*/
//Calling the factory method--
// by using factory method we don't need to change anything in Main method if we add any new class
// then we can just add new case statement in factory method
        Movie movie=Movie.getMovie("Adventure","The Superman");
// Java checks the actual object type at runtime-->Since the object is Adventure-->Java calls:Adventure.watchMovie()
// Not Movie.watchMovie() --> This is runtime polymorphism
        movie.watchMovie();

//        To get input from user
        while(true) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Type (A for Adventure, C for Comedy, " +
                    "S for Science Fiction, or Q to quit): ");
            String type = sc.nextLine();
            if (type.contains("Q")) {
                break;
            }
            System.out.print("Enter Movie Title: ");
            String title = sc.nextLine();
            movie = Movie.getMovie(type, title);
            movie.watchMovie();
        }
    }
}
