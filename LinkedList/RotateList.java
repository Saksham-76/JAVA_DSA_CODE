package LinkedList;
public class RotateList {
    public class ListNode{
        int data;
        ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    public ListNode rotateRight(ListNode head, int k) {
        // First Rotate till the kth place
        if(k == 0){
            return head;
        }
        if(head == null || head.next == null){
            return head;
        }
        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;;
        int i=0;
        ListNode size = head;
        while(size != null){
            size = size.next;
            i++;
        }
        k = k % i;
        k = i - k;
        i=1;
        while(i < k+1){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr= next;
            i++;
        }
        ListNode temp = prev;
        prev = null;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head.next = prev;
        head = temp;

        curr = head;
        prev = null;
        next = null;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
