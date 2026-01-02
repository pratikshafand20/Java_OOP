class MyStack{
    private int arr[];
    private int top=-1;

    public MyStack(int size){
        arr=new int[size];
    }

    public boolean isEmpty(){
        if(top==-1){
            System.out.println("Stack is empty");
            return true;
        }
        return false;
    }

    public boolean isFull(){
        if(top==arr.length-1){
            System.out.println("Stack is Full");
            return true;
        }
        return false;
    }

    public void push(int data){
        if(isFull()){
            System.out.println("Stack Overflow");
        }
       arr[++top]=data;
    }

    public int pop(){
        if(top==-1){
            System.out.println("Stack Underflow");
            return -1;
        }
        else{
            return  arr[top--];
        }
    }

    public int peek(){
        if(top==-1){
            return -1;
        }
        return arr[top];

    }

    @Override
    public String toString() {
        System.out.print("Stack: ");
        for(int i=0;i<=top;i++){
            System.out.print(arr[i]+" ");
        }
        return "";
    }
}

public class StackDemo {
    public static void main(String[] args) {
        MyStack stack=new MyStack(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);

        System.out.println(stack.toString());
        stack.pop();
        System.out.println("Top element is: " + stack.peek());
        System.out.println(stack.toString());
        System.out.println("Is stack empty? " + stack.isEmpty());
        stack.push(3);
        stack.push(4);
        System.out.println("Is stack full? " + stack.isFull());
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        stack.pop();
        System.out.println("Is stack full? " + stack.isFull());
        System.out.println("Is stack empty? " + stack.isEmpty());

    }
}
