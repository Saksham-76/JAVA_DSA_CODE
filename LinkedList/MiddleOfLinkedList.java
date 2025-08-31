package LinkedList;

public class MiddleOfLinkedList {

    public class ListNode{
        int data;
        ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    public ListNode middleNode(ListNode head) {
        ListNode temp1 = head;
        ListNode temp2 = head;

        while(temp2.next != null && temp2.next.next != null){
            temp1 = temp1.next;
            temp2 = temp2.next.next;
        }
        if(temp2.next != null){
            temp1 = temp1.next;
        }
        
        return temp1;
    }
}
