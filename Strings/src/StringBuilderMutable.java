public class StringBuilderMutable {

    public static void main(String[] args) {
        String helloWorld = "Hello" + "World";
        helloWorld.concat("and Good bye");

        StringBuilder s = new StringBuilder("Hello" + "World");
        s.append("and Good bye");

        printInfo(helloWorld);
        printInfo(s);

        StringBuilder s2 = new StringBuilder();
        s2.append("A".repeat(17));
        StringBuilder s3 = new StringBuilder(32);
        s3.append("A".repeat(34));

        printInfo(s2);
        printInfo(s3);

        StringBuilder s4 = new StringBuilder("Hello" + "World");
        s.append("and Good bye");
        s4.deleteCharAt(5).insert(5,"WW");
        System.out.println(s4);
        s4.replace(5,7,"RRRR");
        System.out.println(s4);
        s4.reverse();
        System.out.println(s4);

    }

    public static void printInfo(String string){
        System.out.println("String"+string);
        System.out.println("String length"+string.length());
    }

    public static void printInfo(StringBuilder builder){
        System.out.println("String"+builder);
        System.out.println("String length"+builder.length());

        System.out.println("capacity"+builder.capacity());

    }
}
