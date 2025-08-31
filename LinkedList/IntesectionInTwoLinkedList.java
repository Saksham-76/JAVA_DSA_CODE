package LinkedList;

import java.util.HashMap;

public class IntesectionInTwoLinkedList {
    public class ListNode{
        int data;
        ListNode next;

        public ListNode(int data){
            this.data = data;
            this.next = null;
        }
    }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA == headB){
            return headB;
        }
        HashMap<ListNode, Integer> map = new HashMap<>();

        ListNode tempA = headA;

        while(tempA != null){
            map.put(tempA, 1);
            tempA = tempA.next;
        }

        ListNode tempB = headB;

        while(tempB != null){
            if(map.containsKey(tempB)) return tempB;
            tempB = tempB.next;
        }

        return null;
    }
}
