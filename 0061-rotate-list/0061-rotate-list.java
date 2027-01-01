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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode curr = head;
        ListNode lastN = null;
        int tNodes = 0;
        if(head == null || head.next == null){
            return head;
        }
        while(curr != null){
            lastN = curr;
            curr = curr.next;
            tNodes++;
        }
        if(k==0 || k%tNodes==0){
            return head;
        }
        curr = head;
        ListNode prev = null;
        for(int i=1; i<=tNodes-(k%tNodes); i++){
            prev = curr;
            curr = curr.next;
        }
        lastN.next = head;
        prev.next = null;
        head = curr;

        return head;
    }
}