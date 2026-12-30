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
    public boolean hasCycle(ListNode head) {
        HashSet<ListNode> set = new HashSet<>();
        ListNode currNode = head;
        while(currNode != null){
            if(set.contains(currNode)){
                return true;
            }else{
                set.add(currNode);
                currNode = currNode.next;
            }
        }
        return false;
    }
}