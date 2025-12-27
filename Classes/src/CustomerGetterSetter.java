public class CustomerGetterSetter {
    public static void main(String[] args) {
        Customer hari=new Customer();
        System.out.println(hari.getCreditLimit());
        System.out.println(hari.getEmail());
        System.out.println(hari.getName());

        Customer om=new Customer();
        System.out.println(om.getCreditLimit());
        System.out.println(om.getEmail());
        System.out.println(om.getName());

        Customer max=new Customer("Maxwell",12345.56,"max@gmail.com");
        System.out.println(max.getCreditLimit());
        System.out.println(max.getEmail());
        System.out.println(max.getName());

    }

}
