package Queue;

public class QueueImplimentationUsingLinkedList extends Node implements QueueInteface{
    Node next;
    Node head = null;
    Node temp = null;
    QueueImplimentationUsingLinkedList(){
        
    }
    QueueImplimentationUsingLinkedList(int data){
        super(data);
    }
    @Override
    public void add(int val){
        Node newNode = new QueueImplimentationUsingLinkedList(val);
        if(head == null){
            head = temp = newNode;
        }
        temp.next = newNode;
        temp = newNode;

    }
    @Override
    public int remove() throws Exception{
        if(head == null) throw new Exception("Queue is empty");
        int element = head.data;
        head = head.next;
        return element;
    }
    @Override
    public int peek() throws Exception{
        if(head == null) throw new Exception("Queue is empty");
        return head.data;
    }
    public static void main(String[] args) throws Exception{
        QueueImplimentationUsingLinkedList q = new QueueImplimentationUsingLinkedList();

        q.add(5);
        q.add(7);
        q.add(9);
        q.add(3);
        System.out.println(q.peek());
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.peek());
    }
}
