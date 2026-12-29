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
    public ListNode oddEvenList(ListNode head) {
        ListNode dummy1 = new ListNode(0);
        ListNode dummy2 = new ListNode(0);
        ListNode one = dummy1;
        ListNode two = dummy2;
        if (head == null || head.next == null) {
            return head;
        }
        ListNode odd = head;

        while (odd != null) {
            one.next = odd;
            one = one.next;

            if (odd.next != null ) {
                ListNode three = odd.next;
                two.next = three;
                two = two.next;
                odd = odd.next.next;
            } else {
                odd = null;
            }
        }
        two.next = null;
        two = dummy2.next;
        while(two != null){
            one.next = two;
            one = one.next;
            two = two.next;
        }
        one.next = null;
        return dummy1.next;
    }
}