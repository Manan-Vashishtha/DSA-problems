/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy= new ListNode(0);
        dummy.next = head;

        ListNode lNodes = dummy;
        ListNode curr = head;
        if(head.next == null){
            return head;
        }

        for(int i=0; i<left-1; i++){
            lNodes= lNodes.next;
            curr = curr.next;
        }

        ListNode startRevNode = curr;

        //ab vhi reverse lenked list wala krna h
        ListNode prev = null;
        for(int i=0; i<=right-left; i++){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        lNodes.next = prev;
        startRevNode.next = curr;

        return dummy.next;
    }
}