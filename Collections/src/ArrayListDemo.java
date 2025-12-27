import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);
        list.add(2);
        System.out.println(list);
        list.remove(0);
        list.remove(Integer.valueOf(3));
        System.out.println(list);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(9);
        list.add(10);
        list.add(9);
        list.add(10);
        list.contains(10);
        list.indexOf(10);
        list.lastIndexOf(10);
        list.set(4,44);
        System.out.println(list);

    }
}
