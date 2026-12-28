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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode prev = dummy;
        if(head == null || head.next==null){
            return head;
        }
        ListNode one = head;
        ListNode two = head.next;
        while(two != null && one != null ){
            ListNode three = two.next;
            two.next = one;
            one.next = three;
            if(prev !=null){
                prev.next = two;
            }else{
                head = two;
            }
            
            prev = one;
            one = three;
            if(three != null){
            two= three.next;
            }
        }
        return dummy.next;
    }
}