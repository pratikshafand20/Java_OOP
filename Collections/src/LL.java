import java.util.LinkedList;

public class LL {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addFirst("is");
        list.addFirst("This");
        System.out.println(list);
        list.removeFirst();
        System.out.println(list);
        list.addFirst("is");
        list.remove(1);
        list.add(0,"This");
        list.get(0);
        list.addLast("linked list");
        System.out.println(list);
        list.size();
        list.removeLast();
        System.out.println(list);
        list.removeFirst();
        System.out.println(list);
        list.indexOf("is");
        list.lastIndexOf("this");
        System.out.println(list);
    }
}
