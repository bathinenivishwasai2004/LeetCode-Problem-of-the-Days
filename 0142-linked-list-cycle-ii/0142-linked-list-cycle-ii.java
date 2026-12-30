/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        // Brute Force code
        // HashSet<ListNode> set = new HashSet<>();
        // int index = 0;
        // ListNode currNode = head;
        // while(currNode != null){
        //     if(set.contains(currNode)){
        //         return currNode;
        //     }
        //     set.add(currNode);
        //     index++;
        //     currNode = currNode.next;
        // }
        // return null;

        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(fast == slow){
                slow = head;
                while(fast != slow){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }
}