public class Worker {
    private String name;
    private String birthDate;
    protected String endDate;

    public Worker(String name, String birthDate, String endDate) {
        this.name = name;
        this.birthDate = birthDate;
        this.endDate = endDate;

    }

    public int getAge(){
        int currentYear=2025;
        //date is in mm/dd/yy foramt hence to take year only string from 6th index
       int birthdate=Integer.parseInt(birthDate.substring(6));
       return currentYear - birthdate;
    }

    public double collectPay(){
          return 0.0 ;
      }

    public void terminate(String endDate){
        System.out.println("Terminating " + this.name + " on" + this.endDate + " day");
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", endDate='" + endDate + '\'' +
                '}';
    }
}


