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
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode head1 = head;
        ListNode prevNode = null;
        while(slow != null){
            ListNode NextNode = slow.next;
            slow.next = prevNode;
            prevNode = slow;
            slow = NextNode;
        }

        while(prevNode != null){
            if(prevNode.val != head1.val){
                return false;
            }
            head1 = head1.next;
            prevNode = prevNode.next;
        }
        return true;
    }
}