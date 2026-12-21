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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode headnode = new ListNode(Integer.MIN_VALUE);
        ListNode tail = headnode;

        ListNode L1 = list1;

        ListNode L2 = list2;

        while(L1 !=null && L2 != null){

            if(L1.val <= L2.val){
                tail.next = L1;
                tail = L1;
                L1 = L1.next;
            }
            else{
                tail.next=L2;
                tail=L2;
                L2 = L2.next;
            }
        }
        if(L1!=null){
            tail.next = L1;
        }else{
            tail.next = L2;
        }
        return headnode.next;
    }
}