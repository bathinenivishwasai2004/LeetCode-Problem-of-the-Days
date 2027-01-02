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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        ListNode currNode = head;

        while (currNode.next != null) {
            currNode = currNode.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        // Create a circular linked list
        currNode.next = head;

        ListNode newCurr = head;
        int count = length - k;

        // Find the new tail
        for (int i = 0; i < count - 1; i++) {
            newCurr = newCurr.next;
        }

        ListNode newHead = newCurr.next;
        newCurr.next = null;

        return newHead;
    }
}