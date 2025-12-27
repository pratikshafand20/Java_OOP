

public class BankAccount {

    private String accountNumber;
    private double accountBalance;
    private String customerName;
    private String email;
    private String phoneNumber;


    //Empty constructor
    public BankAccount(){
//        Constructor chaining
//        This constructor is called when an object is created without passing any values:
//        this default values are passed to initialize the object.
//        This keyword calls the parameterized constructor. this line should be on first line.
        this("5683987",2.30,"Default name","default address","Default phone");
        System.out.println("Empty Constructor");
    }

    //parameterized constructor
    public BankAccount(String accountNumber, double accountBalance,
                       String customerName, String email, String phoneNumber)
    {
        System.out.println("Account constructor with parameters called");
//       assigning parameter values to class fields
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.customerName = customerName;
        this.email=email;
//        here, if write the fields without this then java thinks this phonNumber as parameter not class variable
        phoneNumber=phoneNumber;
    }

//    constructor overloading
    public BankAccount(String email, String phoneNumber, String customerName) {
        this("9999",100.05,customerName,email,phoneNumber);
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.customerName = customerName;
    }

    public void depositFunds(double depositAmount)
    {
        accountBalance +=depositAmount;
        System.out.println("Deposit of $"+depositAmount+"made. New balance is $"+accountBalance);
    }
    public void withdrawFunds(int withdrawAmount){

        if(accountBalance - withdrawAmount <0) {
            System.out.println("Insufficient funds! You only have $"+accountBalance);
        }
        else{
            accountBalance-=withdrawAmount;
            System.out.println("Withdrawal  of $"+withdrawAmount+"made. Remaining balance is $"+accountBalance);

        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
