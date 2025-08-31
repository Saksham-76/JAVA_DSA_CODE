package LinkedList;

public class LinkedListCycleDetection {
    public class ListNode{
        int data;
        ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    
    public boolean hasCycle(ListNode head) {
        ListNode i = head;
        ListNode j = head;

        while(i != null && j != null && j.next != null){
            
            i = i.next;
            j = j.next.next;
            if(i == j) return true;
        }

        return false;
    }
}
