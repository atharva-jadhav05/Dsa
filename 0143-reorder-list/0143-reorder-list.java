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
        
        ListNode check  = head ; 
        ArrayList<ListNode> arr = new ArrayList<>();

       while(check!=null){
        arr.add(check);
        check = check.next;

       }
        
        int start = 0 ; 
        int end = arr.size()-1;
        ListNode dummy = new ListNode(Integer.MIN_VALUE);
        ListNode tail = dummy;

        while(start<end){

            tail.next = arr.get(start);
            tail = tail.next;
            start++;

            tail.next = arr.get(end);
            tail=tail.next;
            end--;

        }

        if (start == end) {
         tail.next = arr.get(start);
         tail = tail.next;
        }
        
        tail.next = null;
        

        
    }
}