public class Main extends Object{

    public static void main(String[] args) {

        Employee emp=new Employee("Tim","10/02/1999","12/09/2027","11/11/2015");
        System.out.println(emp);
        System.out.println("Age="+emp.getAge());
        System.out.println("Pay="+emp.collectPay());


        SalariedEmployee salEmp=new SalariedEmployee("jakson",
                "10/12/2005","12/12/2027",12290,"12/03/2015",13000);

        System.out.println(salEmp);
        System.out.println("Salary="+salEmp.collectPay());
        System.out.println("age="+salEmp.getAge());
        salEmp.retire();
        System.out.println("Pension="+salEmp.collectPay());


        HourlyEmployee merry=new HourlyEmployee("mary","12/12/1999","24/05/2028","12/10/2016",4000);
        System.out.println(merry);
        System.out.println("Salary="+merry.collectPay());
        System.out.println("age="+merry.getAge());
        salEmp.retire();
        System.out.println("Pension="+merry.getDoublePay());

    }
}
