package Stack;

public class StackImplimentationUsingLinkedList {
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    
    static class Stackll extends StackABSLinkedList{
        private static Node head = null;
        private int size = 0;
        @Override
        void push(int data){
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
            size++;
        }
        int pop() throws Exception{
            if(head == null) throw new Exception("Stack is Empty");
            int element = head.data;
            head = head.next;
            size--;
            return element;
        }
        int peek() throws Exception{
            if(head == null) throw new Exception("Stack is Empty");
            return head.data;
        }
        
    }
    public static void main(String[] args) throws Exception{
        Stackll s = new Stackll();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        System.out.println(s.size);
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.peek());
        System.out.println(s.size);

    }
}
