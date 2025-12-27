public class Main {
    public static void main(String[] args) {
//        printInformation("Hello World");
//        printInformation(" ");
//        printInformation("");


        String hello="Hello World";
        String helloUpper = hello.toUpperCase();
        String helloLower = hello.toLowerCase();
        boolean result= helloUpper.equals(helloLower);
        System.out.println(result);

        boolean result2=hello.equalsIgnoreCase(helloLower);
        System.out.println(result2);

        boolean result3= helloUpper.startsWith("HEllo");
        System.out.println(result3);

        boolean result4=hello.endsWith("World");
        System.out.println(result4);

        boolean result5=hello.contains("World");
        System.out.println(result5);

        boolean result6= hello.contentEquals("Hello World");
        System.out.println(result6);

    }
    }
/*
    public static void printInformation(String message) {
        int length=message.length();
        System.out.printf("Length= %d %n",length);
        if(message.isEmpty()){
            System.out.printf("Empty String%n");
            return;
        }
        if(message.isBlank()){
            System.out.printf("Blank String%n");
            return;
        }
        System.out.printf("First char= %c %n",message.charAt(0));
        System.out.printf("First char= %c %n",message.charAt(length-1));
        System.out.printf("Index of r= %d %n",message.indexOf("r"));
        System.out.printf("Index of world= %d %n",message.indexOf("World"));
        System.out.printf("Index of r= %d %n",message.lastIndexOf("l"));
        System.out.printf("Index of r= %d %n",message.indexOf("l"));
        System.out.printf("Index of l= %d %n",message.lastIndexOf("l",3));
        System.out.printf("Index of l= %d %n",message.indexOf("l",8));


    }

    } */
