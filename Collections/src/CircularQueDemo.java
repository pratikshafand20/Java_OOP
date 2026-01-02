public class CircularQueDemo {

    int[] arr;
    int front;
    int rear;
    int size;
    public CircularQueDemo(int size){
        this.size = size;
        arr=new int[size];
        this.rear=-1;
        this.front=-1;
    }

    //whenever front is -1 then queue is empty, he we cant check rear=-1 becaus rear can be anaywhere in circular queue
    public boolean isEmpty(){
        return front==-1;
    }


    //here, at first (rear + 1) % size give 0 and fron is -1 hence 0==-1 is false hence queue is not full
    public boolean isFull(){
        return (rear + 1) % size == front;
    }


    //here first we check if queue is full, if no then we check if it is empty then move the front to 0
    //then at first rear also becomes zero and at next iteration it increments automatically
    public void enqueue(int value){
        if(isFull()){
            System.out.println("Queue is full, cannot add element");
            return;
        }
        //if it's the first element then only move the front
        if (isEmpty()) {
            front = 0;
        }
        rear=(rear+1)%size;
        arr[rear]=value;
    }


    //take front value in varible then check if only one element left in queue if yes reset front and rear to -1
    //else increment and set it to next element
    public int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty, cannot remove element");
            return -1;
        }
        int value=arr[front];
        if (front == rear) {  // if only one element left
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % size;
        }
        return value;
    }


    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    public void displayQueue(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        //starting from front till rear and when bot equal break
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println();

    }

    public static void main(String[] args) {
        CircularQueDemo q=new CircularQueDemo(5);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.displayQueue();
        System.out.println("removed:"+q.dequeue());
        q.displayQueue();
        System.out.println("front:" + q.peek());
        System.out.println("removed:"+q.dequeue());
        q.displayQueue();
        q.enqueue(4);
        q.enqueue(5);
        q.enqueue(4);
        q.displayQueue();
        q.enqueue(5);
        q.isFull();
        System.out.println("empty:"+q.isEmpty());
        q.displayQueue();

    }
}
