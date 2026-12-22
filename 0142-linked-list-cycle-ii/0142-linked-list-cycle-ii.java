/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        HashSet<ListNode> set = new HashSet();

        while(fast != null && fast.next != null){
            set.add(slow);
            slow = slow.next;
            fast = fast.next.next;
            if(set.contains(slow)){
                return slow;
            }
        }
        return null;
    }
}