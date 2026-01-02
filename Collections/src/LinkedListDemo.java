//class Node{
//
//    String data;
//    Node next;
//    Node(String data){
//        this.data = data;
//        this.next=null;
//    }
//}
//
//class MyLinkedList{
//    private Node head;
//
//    public void insertFirst(String data) {
//        //creating new node
//        Node newNode = new Node(data);
//        newNode.next = head;
//        head = newNode;
//    }
//
//    //Insert at end of list
//    public void insertLast(String data){
//        //creating new node
//        Node newNode = new Node(data);
//        //if head is null means there is no node
//        if(head==null){
//            //assign new node to head
//            head=newNode;
//            return;
//        }
//        //if element present in list then assign head to current, so that we cannot lost the head
//        Node current=head;
//        //check till the current nodes next is not null
//        while(current.next!=null){
//
//            current=current.next;
//        }
//        //if null then set current.next=null
//        current.next=newNode;
//    }
//
//    //delete first node
//    public boolean deleteFirst(String data) {
//        if (head == null) {
//            return false;
//        }
//        //delete first node and assign head to next node
//        if (head.data.equals(data)) {
//            head = head.next;
//        }
//        return true;
//    }
//    public boolean deleteNode(String data) {
//        Node current=head;
//        //delete any node in between
//        while(current.next!=null && current.next.data !=data){
//            current=current.next;
//        }
//        //if passed element is not present in list
//        if(current.next==null){
//            return false;
//        }
//        current.next=current.next.next;
//        return true;
//    }
//
//    //Search element in list
//    public boolean searchNode(String data){
//        Node current=head;
//        while(current!=null)
//        {
//            if(current.data.equals(data)){
//                return true;
//            }
//            current=current.next;
//        }
//        return false;
//    }
//
//    //print list
//    public void printList(){
//        Node current=head;
//        while(current!=null){
//            System.out.print(current.data + "->");
//            current=current.next;
//        }
//        System.out.println("NULL");
//    }
//
//    //insert at any index
//    public void insertAt(String data,int index){
//        Node newNode = new Node(data);
//        if(head==null){
//            return;
//        }
//        //if index is 0 then shift head and insert there
//        if(index==0){
//            newNode.next=head;
//            head=newNode;
//            return;
//        }
//        Node current=head;
//        //taking till the index whenever node needs to insert
//        for(int i=0;i<index-1;i++){
//            //because if given index is not present it should return
//            if(current.next==null){
//                return;
//            }
//            current=current.next;
//        }
//        //on that index first current elemnts next to new elements next because if we dont then then connection to next node gets break up
//        newNode.next=current.next;
//        //set current node next value to new node
//        current.next=newNode;
//    }
//}
//public class LinkedListDemo {
//
//    public static void main(String[] args) {
//        MyLinkedList list = new MyLinkedList();
//        list.printList();
//        list.insertFirst("is");
//        list.printList();
//        list.insertFirst("This");
//        list.printList();
//        list.insertAt("a",2);
//        list.insertLast("LinkedList");
//        list.printList();
//        list.insertAt("new",2);
//        list.printList();
//        list.insertAt("q",0);
//        list.printList();
//        list.deleteFirst("This");
//        list.printList();
//        list.deleteNode("linkedlist");
//        list.printList();
//
//    }
//}
