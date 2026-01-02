 class QueueDemo {
    int[] arr;
    int rear;
    int size;
    int front;

    public QueueDemo(int size) {
        this.arr = new int[size];
        this.size = size;
        this.rear=-1;
    }

    //if rear=-1 queue is empty
    public boolean isEmpty() {
        return front > rear;
    }
    //if rear=length-1 the queue is fulll
    public boolean isFull() {
        return rear == size- 1;
    }
    //before adding check if queue is full, if not increment rear and then place data in place of rear
    public void add(int data){
        if(isFull()){
            System.out.println("Queue is full");
            return;
        }
        rear++;
        arr[rear]=data;
        System.out.println("add data:"+data);
    }
    //first check if queue is empty, if not first take the value of front in varibale and
    // the increment front so that it can point to next element
    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        int value=arr[front];
        System.out.println("removed:"+value);
        //after removing fron shift elemets by 1
        for(int i=0; i<rear; i++) {
            arr[i] = arr[i+1];
        }
        //once element remeoved from front then decrease the rear as we shifted elements next to front
        rear--;
        return front;
    }
     //whatever element is at front give that
    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    //print start from front and goo till rear
    public void displayQueue(){
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for(int i=front;i<=rear;i++){
            System.out.print(arr[i]+",");
        }
    }

     public static void main(String[] args) {
         QueueDemo q = new QueueDemo(5);
         q.add(1);
         q.add(2);
         q.add(3);
         q.add(4);
         q.add(5);
         System.out.println(q.isFull());
         q.displayQueue();
         q.remove();
         q.remove();
         q.displayQueue();
         System.out.println(q.isEmpty());
         System.out.println("Peek:"+q.peek());
         q.remove();
         q.remove();
         q.remove();
         q.remove();
         q.displayQueue();
         System.out.println(q.isEmpty());
     }
}

