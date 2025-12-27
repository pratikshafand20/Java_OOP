public class Movie {

    private String title;

    public Movie(String title) {
        this.title = title;
    }

    public void watchMovie() {
        //2️⃣ getClass- Method from the Object class
        //Returns the actual runtime class of the object because we used this here

        //        3️⃣ getSimpleName()
        //        Returns the class name without package
        //        Output: "Adventure" instead of "com.example.Adventure"

        String instanceType=this.getClass().getSimpleName();
        System.out.println(title + " this is " + instanceType + " film");
    }

//    This is a factory method. 👉 It decides which Movie object to create based on the type
//    It returns a Movie reference, not a specific subclass even though different objects created.
//    Object creation logic is hidden from the caller.
//    Here static Movie is used in method so whenever it creates new object So Java upcasts:Movie to Adventure specific class
    public static Movie getMovie(String type, String title){
        return switch(type.toUpperCase().charAt(0)){
            case 'A' -> new Adventure(title);
            case 'C' -> new Comedy(title);
            case 'D' -> new ScienceFiction(title);
            default -> new Movie(title);
        };
    }
}

class Adventure extends Movie {
    public Adventure(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3),
                "Pleasant Scene",
                "Scary Music",
                "Something Bad Happens");
    }
}

class ScienceFiction extends Movie{
    public ScienceFiction(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3),
                "Bad Aliens do Bad Stuff",
                "Space Guys Chase Aliens",
                "Planet Blows Up");
    }
}

class Comedy extends Movie{
    public Comedy(String title) {
        super(title);
    }

//    overriding parent call methods
    @Override
    public void watchMovie() {
        super.watchMovie();
        System.out.printf(".. %s%n".repeat(3),
                "Something funny happens",
                "Something even funnier happens",
                "Happy Ending");
    }
}
