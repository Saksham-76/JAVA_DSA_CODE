package LinkedList;

public class RemoveNthNodeFromTheEndOfTheList {
    public class ListNode{
        int data;
        ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head.next == null){
            head = null;
            return head;
        }
        ListNode temp = head;
        int size = 0;

        while(temp != null){
            size++;
            temp = temp.next;
        }
        temp = head;
        if(size == n){
            head = temp.next;
            temp.next = null;
            return head;
        }
        int m = 1;
        
        while(m < size-n){
            m++;
            temp = temp.next;
        }
        temp.next = temp.next.next;

        return head;
    }
    public static void main(String[] args) {
        
    }
}
