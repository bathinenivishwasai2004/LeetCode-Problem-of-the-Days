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
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null ){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        while(slow != null){
            ListNode NextNode = slow.next;
            slow.next = prev;
            prev = slow;
            slow = NextNode;
        }

        int maxSum = 0;
        ListNode currNode = head;
        while(prev != null){
            maxSum = Math.max(maxSum,(currNode.val + prev.val));
            currNode = currNode.next;
            prev = prev.next;
        }
        return maxSum;
    }
}