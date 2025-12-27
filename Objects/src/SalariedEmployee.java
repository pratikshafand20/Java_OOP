public class SalariedEmployee extends Employee {

    private double annualSalary;
    boolean isRetired;

    public SalariedEmployee(String name, String birthDate, String endDate, long employeeId, String hireDate, double annualSalary) {
        super(name, birthDate, endDate, hireDate);
        this.annualSalary = annualSalary;
//        this.isRetired = isRetired;
    }

    @Override
    public String toString() {
        return "SalariedEmployee{" +
                "annualSalary=" + annualSalary +
                ", isRetired=" + isRetired +
                '}'+super.toString();
    }

    public void retire(){
        terminate(endDate);
          isRetired=true;
    }

    @Override
    public double collectPay() {
        double payCheck=annualSalary/26;
        double totalPay=(isRetired)?0.9*payCheck:payCheck;
        return (int) totalPay ;
    }
}
