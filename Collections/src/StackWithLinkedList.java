class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class stackLinkedList{
    Node top;

    public void push(int data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    public int pop(){
        if(top == null){
            System.out.println("Stack is empty");
            return -1;
        }
        int value = top.data;
        top=top.next;
        return value;
    }

    public int peek(){
        if(top == null){
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Stack(top → bottom): ");
        Node current = top;
        while (current != null) {
            sb.append(current.data).append(" ");
            current = current.next;
        }
        return sb.toString();
    }

}


public class StackWithLinkedList {
    public static void main(String[] args) {
        stackLinkedList stack = new stackLinkedList();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack);
        System.out.println("Top: " + stack.peek());

        System.out.println("Popped: " + stack.pop());
        System.out.println(stack);

        System.out.println("Is empty? " + stack.isEmpty());
    }
}
