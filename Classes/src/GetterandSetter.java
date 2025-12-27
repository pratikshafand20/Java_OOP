public class GetterandSetter {
    public static void main(String[] args) {

//        Creating a object
        BankAccount bobsAcc=new BankAccount();

//        creating a constructor and passing values to it
        BankAccount bobsAcc2=new BankAccount(
                "12345",1000.00, "bob", "bob@gmail.com", "3742685760");
    System.out.println(bobsAcc2.getAccountBalance());
    System.out.println(bobsAcc2.getPhoneNumber());
    System.out.println(bobsAcc2.getCustomerName());

//  calling overloaded constructor
        BankAccount timsAcc=new BankAccount("Talyor","tim@gmail.com","12345");
        System.out.println(timsAcc.getAccountBalance());
        System.out.println(timsAcc.getEmail());
        System.out.println(timsAcc.getPhoneNumber());

//        Accessing private properties/ fields of class using getter and setters
        bobsAcc.depositFunds(5000);
        bobsAcc.withdrawFunds(100);
        bobsAcc.withdrawFunds(4800);
        bobsAcc.withdrawFunds(150);
        bobsAcc.setAccountBalance(10000);
        bobsAcc.setCustomerName("Bobs");
        bobsAcc.setPhoneNumber("9867542134");
        bobsAcc.setEmail("bobs@gmail.com");
        bobsAcc.setAccountNumber("8364857832190374");
        System.out.println("The account number is: " + bobsAcc.getAccountBalance());
        System.out.println("The account : " +  bobsAcc.getEmail());
        System.out.println("The account : " + bobsAcc.getPhoneNumber());
        System.out.println("The account : " +  bobsAcc.getAccountNumber());
        System.out.println("The account : " + bobsAcc.getPhoneNumber());


    }
}
