package LinkedList;

public class DeleteMiddleNodeOfTheList {
    public class ListNode{
        int data;
        ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    public ListNode deleteMiddle(ListNode head) {

        if(head.next == null){
            head = null;
            return head;
        }
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = slow ;
        while(fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = slow.next;
        return head;
    }
    public static void main(String[] args) {
        
    }
}
