// Jai Ganesh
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
        if(head == null) {
            return null;
        }
        
        HashMap<Node, Node> lookup = new HashMap<>();

        Node newHead = new Node(head.val);

        lookup.put(head, newHead);

        Node current = head;

        while(current != null) {
           
            Node newCurrent = lookup.get(current);

            if(!lookup.containsKey(current.random) && current.random != null) {
                Node newRandomNode = new Node(current.random.val);
                lookup.put(current.random, newRandomNode);
            }


            newCurrent.random = lookup.get(current.random);
            
            if(!lookup.containsKey(current.next) && current.next != null) {
                Node newNext = new Node(current.next.val);
                lookup.put(current.next, newNext);
            }

            Node newNext = lookup.get(current.next);
            newCurrent.next = newNext;

            current = current.next;
        }

        newHead.random = lookup.get(head.random);

        return newHead;
    }
}