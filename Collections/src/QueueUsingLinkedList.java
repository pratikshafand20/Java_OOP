class Node1{
    int data;
    Node1 next;
    Node1(int data){
        this.data=data;
        next=null;
    }
}
public class QueueUsingLinkedList {
    private Node1 front;
    private Node1 rear;

    //if front is null then queue is empty
    public boolean isEmpty(){
        return  front == null;
    }

    public void enqueue(int data){
        Node1 newNode=new Node1(data);
        //check if list/queue is empty if not then set front and rear both to new node
        //because initially front and rear points to same position
        if (isEmpty()){
            front = newNode;
            rear=newNode;
        }
        else{
            //other than first element then set the rear of current element to next node and then set next node as rear
            rear.next=newNode;
            rear=newNode;
        }
    }

    public int dequeue(){
        if (isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }

        //store the value of front first
        int value=front.data;
        //then point the front to next node of front
        front = front.next;
        if (front == null) {   // ✅ queue became empty
            rear = null;
        }
        return value;
    }

    public int peek(){
        if (isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return front.data;
    }

    public void display(){
        if (isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        Node1 temp=front;
        while (temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        QueueUsingLinkedList queue=new QueueUsingLinkedList();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.display();
        System.out.println("peek:"+queue.peek());
        System.out.println("dequeue:"+queue.dequeue());
        System.out.println("peek:"+queue.peek());
        System.out.println("Empty:"+queue.isEmpty());
        queue.display();
        queue.dequeue();
        queue.dequeue();
        System.out.println("Empty:"+queue.isEmpty());
        queue.enqueue(3);
        queue.display();
    }
}
