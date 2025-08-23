package LinkedList;

public class LinkedList {

    class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    Node head;
    Node tail;

    public void addFirst(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;

    }

    public void addLast(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void printLL(){
        if(head == null){
            System.out.println("null");
            return;
        }

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+ "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void add(int idx, int data){
        Node newNode = new Node(data);
        int i=0;
        Node temp = head;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        // Here idx will be on prev node.
        newNode.next = temp.next;
        temp.next = newNode;
        
    }

    //Delete the node
    public void delete(int data){
        if(data == head.data && data == tail.data){
            head = tail = null;
            return;
        }
        if(data == head.data){
            head = head.next;
            return;
        }
        
        Node temp = head;
        while(temp.next.data != data){
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }
    public int size(){
        int i =0;
        Node temp = head;

        while(temp != null){
            i++;
            temp = temp.next;
        }

        return i;
    }

    public int search(int data){
        if(head == null){
            System.out.println("The Linked List is Empty");
            return -1;
        }
        int i=0;
        Node temp = head;
        while(temp != null){
            if(temp.data == data) return i;
            temp = temp.next;
            i++;
        }

        return -1;
    }
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
        ll.add(2, 9);
        ll.printLL();
        System.out.println(ll.size());
        ll.delete(4);
        ll.printLL();
        System.out.println(ll.size());
        System.out.println(ll.search(3));
    }
}
