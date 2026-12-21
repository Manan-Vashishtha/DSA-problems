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
    public void reorderList(ListNode head) {
        ListNode curr = head;
        ListNode temp = curr.next;
        Stack<ListNode> stack = new Stack();
        int n=0;
        while(curr!=null){
            stack.add(curr);
            curr = curr.next;
            n++;
        }
        curr = head;
        int c = 0;
        while(c < n/2){
            curr.next = stack.pop();
            curr.next.next = temp;
            curr = temp;
            temp = temp.next;
            c++;
        }
        curr.next = null;
    }
}