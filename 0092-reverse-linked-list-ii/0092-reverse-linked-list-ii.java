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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode preLeft = dummy;
        ListNode currNode = head;
        for(int i = 0; i < left - 1; i++){
            preLeft = currNode;
            currNode = currNode.next;
        }

        ListNode subHead = currNode;
        ListNode preNode = null;
        for(int i = 0; i < right - left + 1;i++){
            ListNode NextNode = currNode.next;
            currNode.next = preNode;
            preNode = currNode;
            currNode = NextNode;
        }
        preLeft.next = preNode;
        subHead.next = currNode;

        return dummy.next;
    }
}