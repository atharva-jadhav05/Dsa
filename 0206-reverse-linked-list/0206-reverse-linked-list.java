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
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;      // already-reversed part (starts empty)
        ListNode current = head;   // node we're reversing right now

        while (current != null) {
            ListNode next = current.next;  // save next before breaking link
            current.next = prev;           // flip arrow backwards
            prev = current;                // advance prev
            current = next;                // advance current
        }
        return prev;               // prev is the new head
    }
}

/*
===============================================================================
FULL LOGIC — simple language
===============================================================================

Chain:  1 -> 2 -> 3 -> null
Goal:   3 -> 2 -> 1 -> null

We go one node at a time. Need 3 pointers at all times:
  prev    = box on the LEFT (already reversed)
  current = box we're handling NOW
  next    = box on the RIGHT (not handled yet, must not lose)

WHY 3 POINTERS:
When you set current.next = prev, you destroy the forward link. So you save
the next box's address in `next` BEFORE flipping. prev remembers the
reversed part. current walks forward.

STEP BY STEP on 1 -> 2 -> 3 -> null:

Start:  prev=null, current=1

Iter 1 (current=1):
  next    = 1.next = 2       (save node 2)
  current.next = prev = null (1 now points to null — 1 becomes the tail)
  prev    = 1
  current = 2
  State: 1 -> null

Iter 2 (current=2):
  next    = 2.next = 3
  current.next = prev = 1    (2 now points BACK to 1)
  prev    = 2
  current = 3
  State: 2 -> 1 -> null

Iter 3 (current=3):
  next    = 3.next = null
  current.next = prev = 2    (3 now points BACK to 2)
  prev    = 3
  current = null             (loop exits)
  State: 3 -> 2 -> 1 -> null

After loop:
  prev    = node 3  ← new head
  current = null

Return prev.

WHY ORDER MATTERS INSIDE LOOP:
  1. save next     (before we destroy the link)
  2. flip current.next = prev
  3. advance prev, current
If you flip first, you lose the rest of the list.

WHY RETURN prev NOT current:
  Loop exits when current == null. So current is null at return time —
  returning it gives nothing. prev is standing on the last node we reversed,
  which is the new head. That's what the caller wants.

WHY TYPE IS ListNode FOR EVERY VARIABLE:
  In Java, a ListNode variable does NOT store a node — it stores an ADDRESS
  (reference) of a node. So `current = next` copies the address, not the node.
  And `current.next = prev` modifies the shared node's link — everyone who
  points to that node sees the change.
  If it were `int`, the variable would hold the actual value (primitives store
  values directly; objects/references store addresses).
===============================================================================
*/