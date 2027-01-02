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
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        reorder(head, tail);
    }

    private ListNode reorder(ListNode head, ListNode tail) {
        if (head == tail || head.next == tail) {
            tail.next = null;
            return head;
        }
        ListNode headNext = head.next;
        ListNode tailPre = head;
        while (tailPre.next != tail) {
            tailPre = tailPre.next;
        }
        ListNode newHead = reorder(headNext, tailPre);
        head.next = tail;
        tail.next = newHead;
        return head;
    }
}
