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
        ListNode slow = head, quick = head;
        while (quick != null && quick.next != null) {
            slow = slow.next;
            quick = quick.next.next;
        }
        ListNode newHead = reverse(slow);
        ListNode cur = head;
        ListNode newCur = newHead;
        while (cur != slow) {
            ListNode next = cur.next;
            ListNode newNext = newCur.next;
            cur.next = newCur;
            newCur.next = next;
            cur = next;
            newCur = newNext;
        }
        slow.next = null;
    }

    private ListNode reverse(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode headNext = head.next;
        ListNode newHead = reverse(head.next);
        headNext.next = head;
        head.next = null;
        return newHead;
    }
}
