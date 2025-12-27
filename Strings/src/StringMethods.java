public class StringMethods {

    public static void main(String[] args) {
        String birthDate="25/11/1982";
        String hello="Hello";
        String world="World";
        int startingIndex=birthDate.indexOf("1982");
        System.out.println("Stating index "+startingIndex);
        System.out.println("Birth year "+birthDate.substring(startingIndex));
        System.out.println("Month " +birthDate.substring(3,5));
        String newDate=birthDate.join("/","25","11","1980");
        System.out.println(newDate);
        String helloWorld=String.join(",",hello, world);
        System.out.println(helloWorld);
        String helloWorld2=helloWorld.concat("/ Java");
        System.out.println(helloWorld2);
        System.out.println(helloWorld.replace("Hello","Namaste"));
        System.out.println(helloWorld.replaceFirst("He","/"));
        System.out.println(helloWorld.replaceAll("Hello","Namaste Java"));
        System.out.println(helloWorld.repeat(3));
        System.out.println(helloWorld.indent(15));



    }
}
