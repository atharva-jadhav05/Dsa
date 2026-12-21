class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        // Create a fake starter (dummy) node.
        // Its value (Integer.MIN_VALUE) is never compared; it just exists so
        // we always have a node to attach things after, even at the very start.
        ListNode headnode = new ListNode(Integer.MIN_VALUE);
        
        // 'tail' is a bookmark that always points to the LAST node of the
        // merged list we are building. It starts on the fake node.
        ListNode tail = headnode;

        // Pointers to walk through list1 and list2 without losing their heads
        ListNode L1 = list1;
        ListNode L2 = list2;

        // Loop while BOTH lists still have nodes to give.
        // Stops as soon as either list reaches the end (null).
        while (L1 != null && L2 != null) {

            // Compare the front values of both lists.
            // <= keeps equal values stable (L1 first), giving non-decreasing order.
            if (L1.val <= L2.val) {
                tail.next = L1;   // attach L1 right after the current tail
                tail = L1;        // move bookmark to the newly attached node (new last node)
                L1 = L1.next;     // advance L1 forward so we don't process it again
            } 
            else {
                tail.next = L2;   // L2 is smaller, attach L2 after tail
                tail = L2;        // move bookmark to L2
                L2 = L2.next;     // advance L2 forward
            }
        }

        // At this point, one list is null and the other may still have nodes.
        // Because the leftover list is already sorted and >= everything attached,
        // we can glue the ENTIRE remaining chain in O(1) — no loop needed.
        if (L1 != null) {
            tail.next = L1;       // L2 ended first; attach remaining L1 chain
        } else {
            tail.next = L2;       // L1 ended first (or both ended -> attaches null); attach L2 chain
        }

        // headnode is the fake MIN_VALUE box. Skip it and return the real first node.
        return headnode.next;
    }
}