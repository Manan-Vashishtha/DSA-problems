/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node, Node> map = new HashMap();
        Node dummy = new Node(0);
        Node curr = dummy;
        Node temp = head;

        while(temp != null){
            Node copy = new Node(temp.val);
            curr.next = copy;
            map.put(temp, copy);
            curr = curr.next;
            temp = temp.next;
        }
        temp = head;
        while(temp != null){
            curr = map.get(temp);
            curr.random = map.get(temp.random);
            temp = temp.next;

        }
        return dummy.next;
    }
}